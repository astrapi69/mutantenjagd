package io.github.astrapi69.mutantenjagd;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

/**
 * Solution of chapter 6: besides the total, the test checks the side effect.
 * The arguments are compared through compareTo, because equals on BigDecimal
 * also compares the scale. The start state without verify is kept in the tag
 * chapter-06-start.
 */
class OrderServiceTest {

    @Test
    void checkoutSubtractsDiscount() {
        AuditLog auditLog = mock(AuditLog.class);
        OrderService service = new OrderService(new DiscountCalculator(), auditLog);

        BigDecimal total = service.checkout(new BigDecimal("200"));

        assertEquals(0, new BigDecimal("180.00").compareTo(total));
        verify(auditLog).record(
                argThat(value -> value.compareTo(new BigDecimal("200")) == 0),
                argThat(discount -> discount.compareTo(new BigDecimal("20")) == 0));
    }
}
