package com.petShop.Service;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import com.petShop.entities.Tipo;
import com.petShop.repository.TipoRepository;

@Service
public class TipoService {

	private final TipoRepository tipoRepository;
	
	public TipoService (Long id, TipoRepository tipoRepository) {
		this.tipoRepository = tipoRepository;
	}
	public Tipo saveTipo (Tipo tipo) {
		return tipoRepository.save(tipo);
	}
	public Tipo getTipoById (Long id) {
		return tipoRepository.findById(id).orElse(null);
	}
	public List <Tipo> getAllTipo(){
		return tipoRepository.findAll();
	}
	public Tipo alteraTipo (Long id, Tipo alteraTipo) {
		Optional <Tipo> existeTipo = tipoRepository.findById(id);
		if (existeTipo.isPresent()) {
			alteraTipo.setId(id);
			return tipoRepository.save(alteraTipo);
		}else {
			return null;
		}
	}
	public boolean deleteUsuario (Long id) {
		Optional <Tipo> existeTipo = tipoRepository.findById(id);
		if (existeTipo.isPresent()) {
			tipoRepository.deleteById(id);
			return true;
		}else {
			return false;
		}
	}
}
