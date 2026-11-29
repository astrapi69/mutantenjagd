package io.github.astrapi69.mutantenjagd;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

/**
 * Start state of chapter 6: the test only checks the total, so the mutant
 * that removes auditLog.record(...) survives. The test with verify is kept in
 * the tag chapter-06-solution.
 */
class OrderServiceTest {

    @Test
    void checkoutSubtractsDiscount() {
        AuditLog auditLog = mock(AuditLog.class);
        OrderService service = new OrderService(new DiscountCalculator(), auditLog);

        BigDecimal total = service.checkout(new BigDecimal("200"));

        assertEquals(0, new BigDecimal("180.00").compareTo(total));
    }
}
