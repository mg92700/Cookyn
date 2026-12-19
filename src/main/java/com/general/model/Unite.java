package com.general.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;

@Entity
@XmlRootElement
@XmlAccessorType(XmlAccessType.FIELD)
public class Unite{
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer idUnite;
	@Column
	private String libelleUnite;
	
	public Unite(Integer idUnite, String libelleUnite) {
		super();
		this.idUnite = idUnite;
		this.libelleUnite = libelleUnite;
	}
	public Unite() {
		super();
	}
	
	
	public Integer getIdUnite() {
		return idUnite;
	}
	public void setIdUnite(Integer idUnite) {
		this.idUnite = idUnite;
	}
	public String getLibelleUnite() {
		return libelleUnite;
	}
	public void setLibelleUnite(String libelleUnite) {
		this.libelleUnite = libelleUnite;
	}
	
}