package io.github.astrapi69.mutantenjagd;

import java.math.BigDecimal;

public class OrderService {

    private final DiscountCalculator calculator;
    private final AuditLog auditLog;

    public OrderService(DiscountCalculator calculator, AuditLog auditLog) {
        this.calculator = calculator;
        this.auditLog = auditLog;
    }

    public BigDecimal checkout(BigDecimal orderValue) {
        BigDecimal discount = calculator.discountFor(orderValue);
        auditLog.record(orderValue, discount);
        return orderValue.subtract(discount);
    }
}
