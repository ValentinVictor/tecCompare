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
        { @NamedQuery(name = "MGoals.findAll", query = "SELECT p FROM Metriken p") }
)
public class MGoals implements Serializable {
    @Id
    @Basic(optional = false)
    private Integer metrikid;
    @Temporal(TemporalType.TIMESTAMP)
    private Date measuretime;
    private BigDecimal value;
}

