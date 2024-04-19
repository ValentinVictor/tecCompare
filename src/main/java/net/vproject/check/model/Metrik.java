package net.vproject.check.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Metrik {

    private int id;
    private String mname;
    private LocalDateTime measuretime= LocalDateTime.MIN;

    private BigDecimal value;

    public Metrik(String name)
    {
        mname=name;
    }

    public int getId() {
        return id;
    }

    public Metrik(int mid , String name)
    {
        id = mid;
        mname=name;
    }

    public LocalDateTime getDate()
    {
        return measuretime;
    }

    public String getName()
    {
        return mname;
    }

    public void setLast(LocalDateTime mtime, BigDecimal mvalue)
    {
        measuretime = mtime;
        value = mvalue;
    }
    public BigDecimal getValue(){return value;}

    public String toString()
    {
        return mname + "\t" + measuretime + "\t" + value;
    }
}
