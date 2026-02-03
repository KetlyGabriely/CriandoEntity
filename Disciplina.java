package com.ControleEscola.Entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Disciplina {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	private String nome;
	private double cargahor;
	private String descricao;
	
	public Disciplina() {
		
	}
	
	public Disciplina(long id, String nome, double cargahor, String descricao) {
		this.id = id;
		this.nome = nome;
		this.cargahor = cargahor;
		this.descricao = descricao;
	}

	public long getId() {
		return id;
	}

	public String getNome() {
		return nome;
	}

	public double getCargahor() {
		return cargahor;
	}

	public String getDescricao() {
		return descricao;
	}
	
	
}
