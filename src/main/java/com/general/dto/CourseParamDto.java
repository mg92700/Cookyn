package com.general.dto;

import java.util.Date;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;

import com.general.mapping.NotMapped;

import lombok.Data;

@Data
@XmlRootElement
@XmlAccessorType(XmlAccessType.FIELD)
public class CourseParamDto {

	
	
	@NotMapped 
	private Date dateDebut;
	
	
	@NotMapped 
	private Date dateFin;
	
	
	@NotMapped 
	private Integer idUser;


	public Date getDateDebut() {
		return dateDebut;
	}


	public void setDateDebut(Date dateDebut) {
		this.dateDebut = dateDebut;
	}


	public Date getDateFin() {
		return dateFin;
	}


	public void setDateFin(Date dateFin) {
		this.dateFin = dateFin;
	}


	public Integer getIdUser() {
		return idUser;
	}


	public void setIdUser(Integer idUser) {
		this.idUser = idUser;
	}


	public CourseParamDto(Date dateDebut, Date dateFin, Integer idUser) {
		super();
		this.dateDebut = dateDebut;
		this.dateFin = dateFin;
		this.idUser = idUser;
	}


	public CourseParamDto() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
	
}
