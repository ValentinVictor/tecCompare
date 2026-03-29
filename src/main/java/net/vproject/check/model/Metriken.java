
package net.vproject.check.model;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;

import jakarta.persistence.*;

/**
 *
 * @author vpfaff
 */
@Entity
@Table(name = "metriken")
@NamedQueries(
		{ @NamedQuery(name = "Metriken.findAll", query = "SELECT p FROM Metriken p")/**,
		  @NamedQuery(name = "Metriken.findAll", query = "SELECT metrikid,mname,mkey,descr FROM Metriken p")*/}
)

public class Metriken implements Serializable {

	private static final long serialVersionUID = 1L;
	@Id
	@Basic(optional = false)
	private Integer metrikid;
	@Basic(optional = false)
	private String mname;
	private String mkey;
	private String descr;
	private Integer dezimal;
	public Integer getDezimal() {
		return dezimal;
	}

	public void setDezimal(Integer dezimal) {
		this.dezimal = dezimal;
	}


	@OneToMany(cascade = CascadeType.ALL, mappedBy = "metriken")
	private List<Metrvalues> metrvaluesList;

	public Metriken() {
	}

	public Metriken(Integer id) {
		metrikid = id;
	}

	public Metriken(Integer id, String name) {
		metrikid = id;
		mname = name;
	}

	public Integer getMetrikid() {
		return metrikid;
	}

	public void setMetrikid(Integer id) {
		metrikid = id;
	}

	public String getMname() {
		return mname;
	}

	public void setMname(String mname) {
		this.mname = mname;
	}

	public String getMkey() {
		return mkey;
	}

	public void setMkey(String mkey) {
		this.mkey = mkey;
	}

	public String getDescr() {
		return descr;
	}

	public void setDescr(String descr) {
		this.descr = descr;
	}
 	public List<Metrvalues> getMetrvaluesList() {
		return metrvaluesList;
	}

	public void setMetrvaluesList(List<Metrvalues> pmanMetrvaluesList) {
		metrvaluesList = pmanMetrvaluesList;
	}

	@Override
	public int hashCode() {
		int hash = 0;
		hash += (metrikid != null ? metrikid.hashCode() : 0);
		return hash;
	}

	@Override
	public boolean equals(Object object) {
		// XXX: Warning - this method won't work in the case the id fields are not set
		if (!(object instanceof Metriken other)) {
			return false;
		}
		return (this.metrikid != null || other.metrikid == null)
				&& (this.metrikid == null || this.metrikid.equals(other.metrikid));
	}

	@Override
	public String toString() {
		return "metrikid=" + metrikid ;
	}


	public Metrik getMetrik() {
		Metrik result = new Metrik(metrikid,mname);
		for (Metrvalues oneValue : getMetrvaluesList())
		{
			LocalDateTime act= oneValue.getPk().getMeasuretime().toInstant()
					.atZone(ZoneId.systemDefault())
					.toLocalDateTime();
			if (act.isAfter(result.getDate()))
			{
				result.setLast(act,oneValue.getValue());
			}
		}
		return result;
	}

}
