package com.general.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;

@Entity
@XmlRootElement
@XmlAccessorType(XmlAccessType.FIELD)
public class Etape{
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int idEtape;
	@Column
	private String descriptionEtape;
	@Column
	private int indexEtape;
	@ManyToOne
	@JoinColumn(name="idRecette")
	private Recette recette;
	
	public Etape() {
		super();
	}

	public Etape(int idEtape, String descriptionEtape, int indexEtape, Recette recette) {
		super();
		this.idEtape = idEtape;
		this.descriptionEtape = descriptionEtape;
		this.indexEtape = indexEtape;
		this.recette = recette;
	}

	public int getIndexEtape() {
		return indexEtape;
	}

	public void setIndexEtape(int indexEtape) {
		this.indexEtape = indexEtape;
	}

	public int getIdEtape() {
		return idEtape;
	}
	public void setIdEtape(int idEtape) {
		this.idEtape = idEtape;
	}
	public String getDescriptionEtape() {
		return descriptionEtape;
	}
	public void setDescriptionEtape(String descriptionEtape) {
		this.descriptionEtape = descriptionEtape;
	}
	public Recette getRecette() {
		return recette;
	}
	public void setRecette(Recette recette) {
		this.recette = recette;
	}	
}