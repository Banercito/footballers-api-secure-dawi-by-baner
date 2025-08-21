package com.cibertec.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cibertec.model.Futbolista;

@Repository
public interface FutbolistaRepository extends JpaRepository<Futbolista, Long>{
	//BANER MURGA GUIMARAY
}
