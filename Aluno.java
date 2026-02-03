package com.ControleEscola.Entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Aluno {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	private String nome;
	private String email;
	private String dataNasc;
	private String cpf;
	
	public Aluno() {
		
	}
	
	public Aluno(long id, String nome, String email, String dataNasc, String cpf) {
		this.id = id;
		this.nome = nome;
		this.email = email;
		this.dataNasc = dataNasc;
		this.cpf = cpf;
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

	public String getDataNasc() {
		return dataNasc;
	}

	public String getCpf() {
		return cpf;
	}

}
