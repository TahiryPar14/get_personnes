package com.personnes.Gestion_Personnel.controller;

import com.personnes.Gestion_Personnel.Service.PersonneService;
import com.personnes.Gestion_Personnel.entity.Personne;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/personnes")
public class PersonneController {
	@Autowired

	private final PersonneService personneService;

	public PersonneController(PersonneService personneService) {
		this.personneService = personneService;
	}

	/**
	 *
	 * Rest API
	 *
	 */

	@GetMapping
	public ResponseEntity<List<Personne>> respEntity(){

		List<Personne> persEntity = personneService.listPersonne();
		return ResponseEntity.ok(persEntity);
	}

	@GetMapping("/{id_pers}")
	public ResponseEntity<Optional<Personne>> responseEntityById(@PathVariable Integer id_pers){
		Optional<Personne> onePers = personneService.getOnePers(id_pers);
		return ResponseEntity.ok(onePers);
	}

//Del méthode or Edit
	@DeleteMapping("/{id_pers}")
	public ResponseEntity<String> deletePers(@PathVariable Integer id_pers){
		personneService.deleteOnePers(id_pers);

		return ResponseEntity.ok("Personne supprimé avec succées ID :" +id_pers);
	}


}
