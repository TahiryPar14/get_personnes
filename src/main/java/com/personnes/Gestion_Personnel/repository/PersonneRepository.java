package com.personnes.Gestion_Personnel.repository;

import com.personnes.Gestion_Personnel.entity.Personne;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PersonneRepository extends JpaRepository<Personne, Integer>{

}
