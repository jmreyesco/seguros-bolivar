package com.bolsadeideas.springboot.backend.apirest.models.services;

import java.util.List;

import com.bolsadeideas.springboot.backend.apirest.models.entity.EstadoPoliza;
import com.bolsadeideas.springboot.backend.apirest.models.entity.Poliza;
import com.bolsadeideas.springboot.backend.apirest.models.entity.Riesgo;
import com.bolsadeideas.springboot.backend.apirest.models.entity.TipoPoliza;

public interface IPolizaService {

	/**
	 * Listar pólizas por tipo y estado
	 */
	List<Poliza> findByTipoAndEstado(TipoPoliza tipo, EstadoPoliza estado);

	/**
	 * Listar todas las pólizas
	 */
	List<Poliza> findAll();

	/**
	 * Obtener póliza por ID
	 */
	Poliza findById(Long id);

	/**
	 * Crear una nueva póliza
	 */
	Poliza save(Poliza poliza);

	/**
	 * Renovar una póliza - incrementa canon y prima en +IPC
	 */
	Poliza renovar(Long polizaId, Double ipc);

	/**
	 * Cancelar una póliza
	 */
	Poliza cancelar(Long polizaId);

	/**
	 * Agregar riesgo a una póliza (solo si tipo = COLECTIVA)
	 */
	Riesgo agregarRiesgo(Long polizaId, Riesgo riesgo);

	/**
	 * Obtener riesgos de una póliza
	 */
	List<Riesgo> obtenerRiesgos(Long polizaId);

	/**
	 * Cancelar un riesgo
	 */
	Riesgo cancelarRiesgo(Long riesgoId);
}

