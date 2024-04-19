package net.vproject.check.model;

import java.io.Serializable;
import java.util.Date;


import jakarta.json.bind.annotation.JsonbTransient;
import jakarta.persistence.*;


/**
 *
 * @author User
 */
@Embeddable
public class MetrvaluesPK implements Serializable {

	@Basic(optional = false)
	@JsonbTransient
	private int metrikid;
	@Basic(optional = false)
	@Temporal(TemporalType.TIMESTAMP)
	private Date measuretime;

	public MetrvaluesPK() {
	}

	public MetrvaluesPK(int metrikid, Date measuretime) {
		this.metrikid = metrikid;
		this.measuretime = measuretime;
	}

	public int getMetrikid() {
		return metrikid;
	}

	public void setMetrikid(int metrikid) {
		this.metrikid = metrikid;
	}

	public Date getMeasuretime() {
		return measuretime;
	}

	public void setMeasuretime(Date measuretime) {
		this.measuretime = measuretime;
	}

	@Override
	public int hashCode() {
		int hash = 0;
		hash += metrikid;
		hash += (measuretime != null ? measuretime.hashCode() : 0);
		return hash;
	}

	@Override
	public boolean equals(Object object) {
		// XXX: Warning - this method won't work in the case the id fields are not set
		if (!(object instanceof MetrvaluesPK other)) {
			return false;
		}
		if (this.metrikid != other.metrikid) {
			return false;
		}
		return (this.measuretime != null || other.measuretime == null)
				&& (this.measuretime == null || this.measuretime.equals(other.measuretime));
	}

	@Override
	public String toString() {
		return "MetrvaluesPK[ metrikid=" + metrikid + ", measuretime=" + measuretime + " ]";
	}

}
