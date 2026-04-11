package net.vproject.check.model;

import jakarta.persistence.*;

import java.io.Serializable;

/**
 *
 * @author vpfaff
 */
@Entity
@Table(name = "metrcomment")
@NamedQueries(
        { @NamedQuery(name = "MetrComment.findAll", query = "SELECT c FROM MetrComment c") }
)
public class MetrComment implements Serializable {
    @EmbeddedId
    protected MetrvaluesPK pk;
    private String mcomment;
}