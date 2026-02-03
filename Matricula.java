package com.ControleEscola.Entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Matricula {
	
	@Id
	
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	private String dataMatric;
	private String status;
	private long codigo;
	
	public Matricula() {
		
	}
	
	public Matricula(long id, String dataMatric, String status, long codigo) {
		this.id = id;
		this.dataMatric = dataMatric;
		this.status = status;
		this.codigo = codigo;
	}

	public long getId() {
		return id;
	}

	public String getDataMatric() {
		return dataMatric;
	}

	public String getStatus() {
		return status;
	}

	public long getCodigo() {
		return codigo;
	}
	

}
