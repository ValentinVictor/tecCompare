/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package net.vproject.check.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;


import jakarta.json.bind.annotation.JsonbTransient;
import jakarta.persistence.*;


/**
 *
 * @author User
 */
@Entity
@Table(name = "metrvalues")
@NamedQueries({ @NamedQuery(name = "Metrvalues.getAll", query = "SELECT m FROM Metrvalues m where pk.metrikid=?1") })
public class Metrvalues implements Serializable {

	private static final long serialVersionUID = 1L;
	@EmbeddedId
	protected MetrvaluesPK pk;
 	@Basic(optional = false)
	private BigDecimal value;
	@JsonbTransient
	 @JoinColumn(name = "metrikid", referencedColumnName = "metrikid", insertable = false, updatable = false)
	@ManyToOne(optional = false)
	private Metriken metriken;
//	@OneToOne(cascade = CascadeType.ALL, mappedBy = "pmanMetrvalues")
//	private Metrcomment metrcomment;

	public Metrvalues() {
	}

	public Metrvalues(MetrvaluesPK metrvaluesPK) {
		 pk = metrvaluesPK;
	}

	public Metrvalues(MetrvaluesPK pmanMetrvaluesPK, BigDecimal mvalue) {
		 pk = pmanMetrvaluesPK;
		 value = mvalue;
	}

	public Metrvalues(int metrikid, Date measuretime) {
		 pk = new MetrvaluesPK(metrikid, measuretime);
	}

	public MetrvaluesPK getPk() {
		return pk;
	}

	public void setPk(MetrvaluesPK pmanMetrvaluesPK) {
		 pk = pmanMetrvaluesPK;
	}

	public BigDecimal getValue() {
		return value;
	}

	public void setValue(BigDecimal mvalue) {
		value = mvalue;
	}

	public Metriken getMetriken() {
		return metriken;
	}

	public void setMetriken(Metriken pmanMetriken) {
		 metriken = pmanMetriken;
	}

	@Override
	public int hashCode() {
		int hash = 0;
		hash += (pk != null ? pk.hashCode() : 0);
		return hash;
	}

	@Override
	public boolean equals(Object object) {
		// XXX: Warning - this method won't work in the case the id fields are not set
		if (!(object instanceof Metrvalues other)) {
			return false;
		}
		return (this.pk != null || other.pk == null)
				&& (this.pk == null || this.pk.equals(other.pk));
	}

	@Override
	public String toString() {
		return pk + " " + value ;
	}

}
