package com.bolsadeideas.springboot.backend.apirest.models.dao;

import org.springframework.data.repository.CrudRepository;

import com.bolsadeideas.springboot.backend.apirest.models.entity.Riesgo;

public interface IRiesgoDao extends CrudRepository<Riesgo, Long> {

}

