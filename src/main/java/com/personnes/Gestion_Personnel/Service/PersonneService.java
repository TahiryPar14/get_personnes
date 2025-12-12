package com.personnes.Gestion_Personnel.Service;

import com.personnes.Gestion_Personnel.entity.Personne;
import com.personnes.Gestion_Personnel.repository.PersonneRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PersonneService {

	@Autowired
	private final PersonneRepository personneRepository;

	public PersonneService(PersonneRepository personneRepository) {
		this.personneRepository = personneRepository;
	}

	/**
	 *
	 *
	 * Les méthodes
	 */

	// Liste des personnes
	public List<Personne> listPersonne() {
		List<Personne> listPers = personneRepository.findAll();
		return listPers;
	}

	public Optional<Personne> getOnePers(Integer id) {
		Optional<Personne> listOnePers = personneRepository.findById(id);
		return listOnePers;
	}

	// DEL or EDIT
	public String deleteOnePers(Integer id_pers) {
		Optional<Personne> personne = getOnePers(id_pers); // réutilisation de méth getOnePers

		if (personne.isEmpty()) {
			throw new RuntimeException("La personne avec id " + id_pers + "n'existe pas");
		}
		//String nom    = personne.get().getNom();
		//String prenom = personne.get().getPrenom();
		String fullname = personne.get().getNom() + " " + personne.get().getPrenom();

		personneRepository.deleteById(id_pers);
		return fullname;
	}

	// CREATE
	public Personne creerPers(Personne personne) {
		Personne pers = new Personne();
		pers.setNom(personne.getNom());
		pers.setPrenom(personne.getPrenom());
		pers.setAge(personne.getAge());

		return pers;
	}

	// EDIT
	public Personne editPers(Personne personne) {
		// vérifier que l’ID n’est pas nul
		if (personne.getId_pers()==0) {
			throw new IllegalArgumentException("L'ID est obligatoire pour modifier une personne");
		}

		// vérifier que la personne existe
		Personne persExistante = personneRepository.findById(personne.getId_pers())
										 .orElseThrow(() -> new RuntimeException("Personne avec ID " + personne.getId_pers() + " introuvable"));

		// mettre à jour les champs
		persExistante.setNom(personne.getNom());
		persExistante.setPrenom(personne.getPrenom());
		persExistante.setAge(personne.getAge());
		// ajouter ici tous les autres champs à modifier

		// sauvegarder (fait un UPDATE)
		return personneRepository.save(persExistante);
	}
}