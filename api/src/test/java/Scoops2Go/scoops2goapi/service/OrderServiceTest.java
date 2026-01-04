package Scoops2Go.scoops2goapi.service;

import Scoops2Go.scoops2goapi.dto.ProductDTO;
import Scoops2Go.scoops2goapi.exception.InvalidPromotionException;
import Scoops2Go.scoops2goapi.exception.InvalidTreatException;
import Scoops2Go.scoops2goapi.infrastructure.OrderRepository;
import Scoops2Go.scoops2goapi.infrastructure.PaymentGateway;
import Scoops2Go.scoops2goapi.infrastructure.ProductRepository;
import Scoops2Go.scoops2goapi.model.Order;
import Scoops2Go.scoops2goapi.model.Product;
import Scoops2Go.scoops2goapi.model.ProductType;
import Scoops2Go.scoops2goapi.model.Treat;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Unit tests for OrderService business logic
 * Student: Hamza Kamaly (23679613)
 */
@DisplayName("OrderService Business Logic Tests")
class OrderServiceTest {

    @Mock
    private OrderRepository orderRepository;

    @Mock
    private ProductRepository productRepository;

    @Mock
    private PaymentGateway paymentGateway;

    private OrderService orderService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        orderService = new OrderService(orderRepository, productRepository, paymentGateway);
    }

    // ============================================================================
    // PRICING CALCULATION TESTS
    // ============================================================================

    @Test
    @DisplayName("Calculate subtotal with minimum treat")
    void calcSubtotal_WithMinimumTreat_ReturnsCorrectSum() {
        Product cone = createProduct(1L, "Standard", new BigDecimal("1.00"), ProductType.CONE);
        Product flavour = createProduct(2L, "Chocolate", new BigDecimal("2.00"), ProductType.FLAVOR);

        Treat treat = new Treat();
        treat.setProducts(List.of(cone, flavour));

        List<Treat> treats = List.of(treat);
        BigDecimal result = orderService.calcSubtotal(treats);

        assertBigDecimalEquals(new BigDecimal("3.00"), result);
    }

    // ============================================================================
    // DELIVERY DURATION TESTS with Parameterized Tests
    // ============================================================================

    @ParameterizedTest(name = "Treats: {0}, Items: {1}, Expected: {2} minutes")
    @CsvSource({
            "1, 2, 23",
            "3, 15, 32",
            "10, 90, 76",
            "2, 4, 26",
            "5, 10, 34"
    })
    @DisplayName("Calculate delivery duration with different order sizes")
    void calcEstDeliveryMinutes_WithVariousOrders_ReturnsCorrectDuration(
            int treatCount, int productCount, int expectedMinutes) {
        int result = orderService.calcEstDeliveryMinutes(treatCount, productCount);
        assertEquals(expectedMinutes, result);
    }

    // ============================================================================
    // SEASONAL SURCHARGE TESTS
    // ============================================================================

    @ParameterizedTest(name = "Date: {0}, Expected Surcharge: £{1}")
    @CsvSource({
            "2026-06-01T12:00:00, 3.00",
            "2026-09-07T12:00:00, 3.00",
            "2026-07-15T12:00:00, 3.00",
            "2026-05-31T12:00:00, 0.00",
            "2026-09-08T12:00:00, 0.00",
            "2026-01-15T12:00:00, 0.00"
    })
    @DisplayName("Calculate seasonal surcharge for various dates")
    void calcSurcharge_WithVariousDates_ReturnsCorrectSurcharge(String dateTimeStr, String expectedSurcharge) {
        LocalDateTime dateTime = LocalDateTime.parse(dateTimeStr);
        BigDecimal expected = new BigDecimal(expectedSurcharge);
        BigDecimal result = orderService.calcSurcharge(dateTime);
        assertBigDecimalEquals(expected, result);
    }

    // ============================================================================
    // BASKET VALIDATION TESTS
    // ============================================================================

    @ParameterizedTest(name = "Basket size: {0}, Expected valid: {1}")
    @CsvSource({
            "1, true",
            "9, true",
            "10, true",
            "11, false"
    })
    @DisplayName("Validate basket size constraints")
    void validateBasketSize_WithVariousSizes_ReturnsCorrectValidity(int basketSize, boolean expectedValid) {
        boolean result = orderService.validateBasketSize(basketSize);
        assertEquals(expectedValid, result);
    }

    // ============================================================================
    // TREAT VALIDATION TESTS
    // ============================================================================

    @Test
    @DisplayName("Treat with exactly 1 cone is valid")
    void validateTreatProducts_WithOneCone_DoesNotThrow() {
        List<ProductDTO> products = List.of(
                new ProductDTO(1L, "Standard", new BigDecimal("1.00"), null, null, "CONE"),
                new ProductDTO(2L, "Chocolate", new BigDecimal("2.00"), null, null, "FLAVOR"));

        assertDoesNotThrow(() -> orderService.validateTreatProducts(products));
    }

    @Test
    @DisplayName("Treat with 0 cones throws exception")
    void validateTreatProducts_WithZeroCones_ThrowsException() {
        List<ProductDTO> products = List.of(
                new ProductDTO(2L, "Chocolate", new BigDecimal("2.00"), null, null, "FLAVOR"));

        InvalidTreatException exception = assertThrows(InvalidTreatException.class,
                () -> orderService.validateTreatProducts(products));

        assertTrue(exception.getMessage().contains("exactly 1 cone"));
    }

    @Test
    @DisplayName("Treat with 0 flavours throws exception")
    void validateTreatProducts_WithZeroFlavours_ThrowsException() {
        List<ProductDTO> products = List.of(
                new ProductDTO(1L, "Standard", new BigDecimal("1.00"), null, null, "CONE"));

        InvalidTreatException exception = assertThrows(InvalidTreatException.class,
                () -> orderService.validateTreatProducts(products));

        assertTrue(exception.getMessage().contains("at least 1 flavour"));
    }

    // ============================================================================
    // PROMOTION CODE TESTS - LuckyForSome
    // ============================================================================

    @Test
    @DisplayName("LuckyForSome applies at exact threshold £13.00")
    void luckyForSome_WithExactThreshold_AppliesDiscount() {
        Order order = createOrder(new BigDecimal("13.00"));
        orderService.luckyForSome(order);
        assertBigDecimalEquals(new BigDecimal("11.31"), order.getOrderTotal());
    }

    @Test
    @DisplayName("LuckyForSome does not apply below threshold £12.99")
    void luckyForSome_BelowThreshold_ThrowsException() {
        Order order = createOrder(new BigDecimal("12.99"));

        InvalidPromotionException exception = assertThrows(InvalidPromotionException.class,
                () -> orderService.luckyForSome(order));

        assertTrue(exception.getMessage().contains("13.00"));
    }

    // ============================================================================
    // PROMOTION CODE TESTS - MegaMelt100
    // ============================================================================

    @Test
    @DisplayName("MegaMelt100 does not apply at £100.00")
    void megaMelt100_AtExactThreshold_ThrowsException() {
        Order order = createOrder(new BigDecimal("100.00"));

        InvalidPromotionException exception = assertThrows(InvalidPromotionException.class,
                () -> orderService.megaMelt100(order));

        assertTrue(exception.getMessage().contains("greater than 100.00"));
    }

    @Test
    @DisplayName("MegaMelt100 applies at £100.01")
    void megaMelt100_JustAboveThreshold_AppliesDiscount() {
        Order order = createOrder(new BigDecimal("100.01"));
        orderService.megaMelt100(order);
        assertBigDecimalEquals(new BigDecimal("80.01"), order.getOrderTotal());
    }

    // ============================================================================
    // PROMOTION CODE TESTS - Frozen40
    // ============================================================================

    @Test
    @DisplayName("Frozen40 applies with exactly 4 treats and £40.00")
    void frozen40_WithFourTreatsAnd40Pounds_AppliesDiscount() {
        Order order = createOrderWithTreats(new BigDecimal("40.00"), 4);
        orderService.frozen40(order);
        assertBigDecimalEquals(new BigDecimal("24.00"), order.getOrderTotal());
    }

    @Test
    @DisplayName("Frozen40 does not apply with 3 treats")
    void frozen40_WithThreeTreats_ThrowsException() {
        Order order = createOrderWithTreats(new BigDecimal("40.00"), 3);

        InvalidPromotionException exception = assertThrows(InvalidPromotionException.class,
                () -> orderService.frozen40(order));

        assertTrue(exception.getMessage().contains("4 or more treats"));
    }

    // ============================================================================
    // PROMOTION CODE TESTS - ScoopThereItIs!
    // ============================================================================

    @Test
    @DisplayName("ScoopThereItIs! applies £1 discount to any order")
    void scoopThereItIs_WithAnyOrder_AppliesDiscount() {
        Order order = createOrder(new BigDecimal("5.00"));
        orderService.scoopThereItIs(order);
        assertBigDecimalEquals(new BigDecimal("4.00"), order.getOrderTotal());
    }

    // ============================================================================
    // HELPER METHODS
    // ============================================================================

    private void assertBigDecimalEquals(BigDecimal expected, BigDecimal actual) {
        assertEquals(0, expected.compareTo(actual),
                String.format("Expected %s but got %s", expected, actual));
    }

    private Product createProduct(Long id, String name, BigDecimal price, ProductType type) {
        Product product = new Product(name, price, null, List.of(), type);
        try {
            var idField = Product.class.getDeclaredField("id");
            idField.setAccessible(true);
            idField.set(product, id);
        } catch (Exception e) {
            // Ignore for testing
        }
        return product;
    }

    private Order createOrder(BigDecimal total) {
        return new Order(LocalDateTime.now(), total, new BigDecimal("2.50"), 30, null);
    }

    private Order createOrderWithTreats(BigDecimal total, int treatCount) {
        Order order = createOrder(total);
        List<Treat> treats = new ArrayList<>();
        for (int i = 0; i < treatCount; i++) {
            Treat t = new Treat();
            t.setOrder(order);
            treats.add(t);
        }
        order.setTreats(treats);
        return order;
    }
}
