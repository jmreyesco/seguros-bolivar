package com.bolsadeideas.springboot.backend.apirest.models.dao;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import com.bolsadeideas.springboot.backend.apirest.models.entity.EstadoPoliza;
import com.bolsadeideas.springboot.backend.apirest.models.entity.Poliza;
import com.bolsadeideas.springboot.backend.apirest.models.entity.TipoPoliza;

public interface IPolizaDao extends CrudRepository<Poliza, Long> {

	@Query("SELECT p FROM Poliza p WHERE p.tipo = :tipo AND p.estado = :estado")
	List<Poliza> findByTipoAndEstado(@Param("tipo") TipoPoliza tipo, @Param("estado") EstadoPoliza estado);

	@Query("SELECT p FROM Poliza p WHERE p.tipo = :tipo")
	List<Poliza> findByTipo(@Param("tipo") TipoPoliza tipo);

	@Query("SELECT p FROM Poliza p WHERE p.estado = :estado")
	List<Poliza> findByEstado(@Param("estado") EstadoPoliza estado);
}

