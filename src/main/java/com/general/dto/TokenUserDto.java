package com.general.dto;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;

import com.general.mapping.DomainClass;
import com.general.mapping.MappedBy;
import com.general.mapping.NotMapped;

import com.general.model.User;

import lombok.Data;

@Data
@DomainClass("com.general.model.TokenUser")
@XmlRootElement
@XmlAccessorType(XmlAccessType.FIELD)
public class TokenUserDto {
	@MappedBy
	private int idTokenUser;
	@MappedBy
	private User user;
	@MappedBy
	private String token;
	@MappedBy
	private Date dateCreation;
	@MappedBy
	private Date dateModification;
	@NotMapped 
	private String Errortxt;
	
	public TokenUserDto(int idTokenUser, User user, String token, Date dateCreation, Date dateModification) {
		super();
		this.idTokenUser = idTokenUser;
		this.user = user;
		this.token = token;
		this.dateCreation = dateCreation;
		this.dateModification = dateModification;
	}

	
	public TokenUserDto() {
		super();
		// TODO Auto-generated constructor stub
	}



	public int getIdTokenUser() {
		return idTokenUser;
	}

	public void setIdTokenUser(int idTokenUser) {
		this.idTokenUser = idTokenUser;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public String getToken() {
		return token;
	}

	public void setToken(String token) {
		this.token = token;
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


	public String getErrortxt() {
		return Errortxt;
	}


	public void setErrortxt(String errortxt) {
		Errortxt = errortxt;
	}
	
	
}
