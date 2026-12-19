package com.general.model;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;

import com.general.mapping.DomainClass;

@Entity
@XmlRootElement
@DomainClass("com.general.dto.StastistiqueDto")
@XmlAccessorType(XmlAccessType.FIELD)
public class Statistique {
	
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int idStatistique;
	@Column
	private String libelleStatistique;
	@Column
	private String valeurStatistique;
	@Column
	private Date dateStatistique;
	public int getIdStatistique() {
		return idStatistique;
	}
	public void setIdStatistique(int idStatistique) {
		this.idStatistique = idStatistique;
	}
	public String getLibelleStatistique() {
		return libelleStatistique;
	}
	public void setLibelleStatistique(String libelleStatistique) {
		this.libelleStatistique = libelleStatistique;
	}
	public String getValeurStatistique() {
		return valeurStatistique;
	}
	public void setValeurStatistique(String valeurStatistique) {
		this.valeurStatistique = valeurStatistique;
	}
	public Date getDateStatistique() {
		return dateStatistique;
	}
	public void setDateStatistique(Date dateStatistique) {
		this.dateStatistique = dateStatistique;
	}
	public Statistique(int idStatistique, String libelleStatistique, String valeurStatistique, Date dateStatistique) {
		super();
		this.idStatistique = idStatistique;
		this.libelleStatistique = libelleStatistique;
		this.valeurStatistique = valeurStatistique;
		this.dateStatistique = dateStatistique;
	}
	public Statistique() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	

}
