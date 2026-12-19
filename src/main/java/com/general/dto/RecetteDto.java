package com.general.dto;

import java.util.Date;
import java.util.List;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;

import com.general.mapping.DomainClass;
import com.general.mapping.MappedBy;
import com.general.mapping.NotMapped;

import com.general.model.Etape;
import com.general.model.Recette;
import com.general.model.RecetteIngredient;

import lombok.Data;

@Data
@DomainClass("com.general.model.Recette")
@XmlRootElement
@XmlAccessorType(XmlAccessType.FIELD)
public class RecetteDto {
	@MappedBy
	private Recette recette;
	@MappedBy
	private List<RecetteIngredient> ingredients;
	@MappedBy
	private List<Etape> etapes;
	
	@NotMapped 
	private String imageRecette;
	
	@MappedBy
	private Date dateCreation;
	




	public RecetteDto(Recette recette, List<RecetteIngredient> ingredients, List<Etape> etapes, String imageRecette,
			Date dateCreation) {
		super();
		this.recette = recette;
		this.ingredients = ingredients;
		this.etapes = etapes;
		this.imageRecette = imageRecette;
		this.dateCreation = dateCreation;
	}





	public Date getDateCreation() {
		return dateCreation;
	}


	public void setDateCreation(Date dateCreation) {
		this.dateCreation = dateCreation;
	}

	public RecetteDto() {
		super();
	}
	

	public String getImageRecette() {
		return imageRecette;
	}


	public void setImageRecette(String imageRecette) {
		this.imageRecette = imageRecette;
	}


	public Recette getRecette() {
		return recette;
	}


	public void setRecette(Recette recette) {
		this.recette = recette;
	}


	public List<RecetteIngredient> getIngredients() {
		return ingredients;
	}


	public void setIngredients(List<RecetteIngredient> ingredients) {
		this.ingredients = ingredients;
	}


	public List<Etape> getEtapes() {
		return etapes;
	}

	public void setEtapes(List<Etape> etapes) {
		this.etapes = etapes;
	}

}
