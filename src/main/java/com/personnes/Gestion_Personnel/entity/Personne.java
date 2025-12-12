package com.personnes.Gestion_Personnel.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Personne {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int id_pers;
	private String nom;
	private String prenom;
	private Integer age;

	/**
	 *
	 *  Constructeur avec et sans paramètres
	 */

	public Personne(){}



	public Personne(int id_pers, String nom, String prenom, int age) {
		this.id_pers = id_pers;
		this.nom = nom;
		this.prenom = prenom;
		this.age = age;
	}

	/**=============================================================*/


	public int getId_pers() {
		return id_pers;
	}
	public void setId_pers(int id_pers) {
		this.id_pers = id_pers;
	}
	public String getNom() {
		return nom;
	}
	public void setNom(String nom) {
		this.nom = nom;
	}
	public String getPrenom() {
		return prenom;
	}

	public void setPrenom(String prenom) {
		this.prenom = prenom;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

}
