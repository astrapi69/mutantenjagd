package io.github.astrapi69.mutantenjagd;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

/**
 * Ausgangszustand zu Kapitel 6: prueft nur den Endbetrag.
 * Hypothese: Der Mutant, der auditLog.record(...) entfernt, ueberlebt.
 *
 * Staerkere Variante, nach dem ersten Lauf einkommentieren
 * (Imports: org.mockito.Mockito.verify, org.mockito.ArgumentMatchers.argThat):
 *
 *   verify(auditLog).record(
 *           argThat(value -> value.compareTo(new BigDecimal("200")) == 0),
 *           argThat(discount -> discount.compareTo(new BigDecimal("20")) == 0));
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
