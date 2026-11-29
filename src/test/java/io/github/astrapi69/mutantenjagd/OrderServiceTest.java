package io.github.astrapi69.mutantenjagd;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

/**
 * Lösung zu Kapitel 6: Der Test prüft neben dem Endbetrag auch den
 * Seiteneffekt. Die Argumente werden über compareTo verglichen, weil equals
 * bei BigDecimal auch die Zahl der Nachkommastellen vergleicht. Der
 * Ausgangszustand ohne verify steht im Tag kapitel-06-start.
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
