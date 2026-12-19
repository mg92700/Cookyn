package com.general.model;

import java.io.Serializable;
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


@SuppressWarnings("serial")
@Entity
@XmlRootElement
@XmlAccessorType(XmlAccessType.FIELD)
public class Note implements Serializable {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int idNote;
	
	@ManyToOne	
	@JoinColumn(name="idUser")
	private User user;
	@ManyToOne
	@JoinColumn(name="idRecette")
	private Recette recette;
	@Column
	private int note;
	@Column
	private Date dateCreation;
	public Note(int idNote, User user, Recette recette, int note, Date dateCreation, Date dateModification) {
		super();
		this.idNote = idNote;
		this.user = user;
		this.recette = recette;
		this.note = note;
		this.dateCreation = dateCreation;
		this.dateModification = dateModification;
	}


	public Date getDateCreation() {
		return dateCreation;
	}


	public void setDateCreation(Date dateCreation) {
		this.dateCreation = dateCreation;
	}


	public Date getDateModification() {
		return dateModification;
	}


	public void setDateModification(Date dateModification) {
		this.dateModification = dateModification;
	}


	@Column
	private Date dateModification;
	
	public Note(int idNote, User user, Recette recette, int note) {
		super();
		this.idNote = idNote;
		this.user = user;
		this.recette = recette;
		this.note = note;
	}


	public Note() {
		super();
	}


	public int getIdNote() {
		return idNote;
	}


	public void setIdNote(int idNote) {
		this.idNote = idNote;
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


	public int getNote() {
		return note;
	}


	public void setNote(int note) {
		this.note = note;
	}
	
	

	
	
}



/*


idUser int,
    idRecette int,
    note int check (note between 1 and 5),
    FOREIGN KEY (idUser) REFERENCES User(idUser),
    FOREIGN KEY (idRecette) REFERENCES Recette(idRecet


*/