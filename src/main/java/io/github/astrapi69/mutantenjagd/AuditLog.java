package io.github.astrapi69.mutantenjagd;

import java.math.BigDecimal;

public interface AuditLog {

    void record(BigDecimal orderValue, BigDecimal discount);
}
