package com.eleicao.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.eleicao.models.Eleitor;


public interface EleitorRepository extends JpaRepository<Eleitor, Long> {
	List<Eleitor> findByTitulo(int titulo);
}

