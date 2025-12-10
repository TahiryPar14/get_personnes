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
	private  final PersonneRepository personneRepository;

	public PersonneService(PersonneRepository personneRepository){
		this.personneRepository=personneRepository;
	}

	/**
	 *
	 *
	 *  Les méthodes
	 */

	// Liste des personnes
	public List<Personne> listPersonne(){
		List<Personne> listPers = personneRepository.findAll();
		return listPers;
	}
	public Optional<Personne> getOnePers(Integer id){
		Optional<Personne> listOnePers = personneRepository.findById(id);
		return listOnePers;
	}

	// DEL or EDIT
	public void deleteOnePers(Integer id_pers){
		Optional<Personne> personne = getOnePers(id_pers); // réutilisation de méth getOnePers

		if (personne.isEmpty()) {
				throw new RuntimeException("La personne avec id " +id_pers+ "n'existe pas");
		}
		personneRepository.deleteById(id_pers);
	}


}
