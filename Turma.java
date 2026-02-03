package com.ControleEscola.Entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Turma {
	
	@Id
	
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	private long codigo;
	private int ano;
	private String periodo;
	
	public Turma() {
		
	}
	
	public Turma(long id, long codigo, int ano, String periodo) {
		this.id = id;
		this.codigo = codigo;
		this.ano = ano;
		this.periodo = periodo;
	}

	public long getId() {
		return id;
	}

	public long getCodigo() {
		return codigo;
	}

	public int getAno() {
		return ano;
	}

	public String getPeriodo() {
		return periodo;
	}
	
	
	
}
