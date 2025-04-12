package net.vproject.check.model;

import jakarta.persistence.*;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 *
 * @author vpfaff
 */
@Entity
@Table(name = "metrgoals")
@NamedQueries(
        { @NamedQuery(name = "MetrGoals.findAll", query = "SELECT g FROM MetrGoals g") }
)
public class MetrGoals implements Serializable {
    @Id
    @Basic(optional = false)
    private Integer metrikid;
    @Temporal(TemporalType.TIMESTAMP)
    private Date measuretime;
    private BigDecimal value;
}

