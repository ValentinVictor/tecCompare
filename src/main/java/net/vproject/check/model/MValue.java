package net.vproject.check.model;

import java.math.BigDecimal;
import java.util.Date;

public class MValue {private Date mtime;
    private BigDecimal value;

    public BigDecimal getValue() {
        return value;
    }

    public Date getTime() {
        return mtime;
    }

    public MValue(Date d, BigDecimal v){mtime = d;value = v;}
}
