package com.ControleEscola.Entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Professor {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	private String nome;
	private String email;
	private String especialidade;
	
	public Professor() {
		
	}
	
	public Professor(long id, String nome, String email, String especialidade) {
		this.id = id;
		this.nome = nome;
		this.email = email;
		this.especialidade = especialidade;
	}

	public long getId() {
		return id;
	}

	public String getNome() {
		return nome;
	}

	public String getEmail() {
		return email;
	}

	public String getEspecialidade() {
		return especialidade;
	}
	
}
