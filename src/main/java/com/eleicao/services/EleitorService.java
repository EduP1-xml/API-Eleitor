package com.eleicao.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.eleicao.models.Eleitor;
import com.eleicao.repositories.EleitorRepository;

@Service
public class EleitorService {

	@Autowired
	private EleitorRepository eleitorRepository;
	
	public Eleitor getEleitor(long codigo) {
		
		Optional<Eleitor> eleitor = eleitorRepository.findById(codigo);
		
		if (!eleitor.isPresent()) {
			return null;
		}
		
		return eleitor.get();
	}
	
	public List<Eleitor> getByTitulo(int titulo) {
		
		List<Eleitor> eleitor = eleitorRepository.findByTitulo(titulo);
		
		if (eleitor.isEmpty()) {
			return null;
		}
		
		return eleitor;
	}
	
	public List<Eleitor> getALL(){
		return eleitorRepository.findAll();
	}
	
	public void saveEleitor(Eleitor eleitor) {
		eleitorRepository.save(eleitor);
	}
	
	public void removerEleitor(Eleitor eleitor) {
		eleitorRepository.delete(eleitor);
	}
	
	public void adicionaEleitorTeste() {
		
		if (getALL().isEmpty()) {
		
			Eleitor e = new Eleitor();
			e.setCpf("1111111111");
			e.setNome("Joao Aula Teste");
			e.setTitulo(1313);
			saveEleitor(e);
			
			e = new Eleitor();
			e.setCpf("3333333333");
			e.setNome("Pedro Aula Teste");
			e.setTitulo(1414);
			saveEleitor(e);
		}
		
	}
	
}	
