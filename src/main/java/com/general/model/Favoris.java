package com.general.model;

import java.io.Serializable;
import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Id;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;

@SuppressWarnings("serial")
@Entity
@XmlRootElement
@XmlAccessorType(XmlAccessType.FIELD)
public class Favoris implements Serializable {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int idFavoris;
	
	@ManyToOne
	@JoinColumn(name="idUser")
	private User user;
	@ManyToOne
	@JoinColumn(name="idRecette")
	private Recette recette;
	@Column
	private Date dateCreation;
	
	public Favoris(int idFavoris, User user, Recette recette, Date dateCreation) {
		super();
		this.idFavoris = idFavoris;
		this.user = user;
		this.recette = recette;
		this.dateCreation = dateCreation;
	}
	public Date getDateCreation() {
		return dateCreation;
	}
	public void setDateCreation(Date dateCreation) {
		this.dateCreation = dateCreation;
	}
	public Favoris() {
		super();
	}
	public Favoris(int idFavoris,User user, Recette recette) {
		super();
		this.idFavoris=idFavoris;
		this.user = user;
		this.recette = recette;
	}
	
	
	public int getIdFavoris() {
		return idFavoris;
	}
	public void setIdFavoris(int idFavoris) {
		this.idFavoris = idFavoris;
	}
	public User getUser() {
		return user;
	}
	public void setUser(User user) {
		this.user = user;
	}
	public Recette getRecette() {
		return recette;
	}
	public void setRecette(Recette recette) {
		this.recette = recette;
	}	
	
	
}