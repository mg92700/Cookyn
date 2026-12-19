package com.general.model;

import java.util.Date;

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
public class Planning{
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int idPlanning;
	@ManyToOne
	@JoinColumn(name="idUser")
	private User user;
	@ManyToOne
	@JoinColumn(name="idRecette")
	private Recette recette;
	@Column
	private Date datePlanning;
	
	public Planning(int idPlanning, User user, Recette recette, Date datePlanning) {
		super();
		this.idPlanning = idPlanning;
		this.user = user;
		this.recette = recette;
		this.datePlanning = datePlanning;
	}
	public Planning() {
		super();
	}
	public int getIdPlanning() {
		return idPlanning;
	}
	public void setIdPlanning(int idPlanning) {
		this.idPlanning = idPlanning;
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
	public Date getDatePlanning() {
		return datePlanning;
	}
	public void setDatePlanning(Date datePlanning) {
		this.datePlanning = datePlanning;
	}
	
	
}



/*


	idPlanning int primary key auto_increment,
	idUser int,
	idRecette int,
    datePlanning datetime,
    FOREIGN KEY (idUser) REFERENCES User(idUser),
    FOREIGN KEY (idRecette) REFERENCES Recette(idRecette)


*/