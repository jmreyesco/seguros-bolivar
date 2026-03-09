package com.bolsadeideas.springboot.backend.apirest.models.services;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bolsadeideas.springboot.backend.apirest.models.dao.IPolizaDao;
import com.bolsadeideas.springboot.backend.apirest.models.dao.IRiesgoDao;
import com.bolsadeideas.springboot.backend.apirest.models.entity.EstadoPoliza;
import com.bolsadeideas.springboot.backend.apirest.models.entity.Poliza;
import com.bolsadeideas.springboot.backend.apirest.models.entity.Riesgo;
import com.bolsadeideas.springboot.backend.apirest.models.entity.TipoPoliza;

@Service
public class PolizaServiceImpl implements IPolizaService {

	@Autowired
	private IPolizaDao polizaDao;

	@Autowired
	private IRiesgoDao riesgoDao;

	@Override
	@Transactional(readOnly = true)
	public List<Poliza> findByTipoAndEstado(TipoPoliza tipo, EstadoPoliza estado) {
		return polizaDao.findByTipoAndEstado(tipo, estado);
	}

	@Override
	@Transactional(readOnly = true)
	public List<Poliza> findAll() {
		return (List<Poliza>) polizaDao.findAll();
	}

	@Override
	@Transactional(readOnly = true)
	public Poliza findById(Long id) {
		return polizaDao.findById(id).orElse(null);
	}

	@Override
	@Transactional
	public Poliza save(Poliza poliza) {
		return polizaDao.save(poliza);
	}

	@Override
	@Transactional
	public Poliza renovar(Long polizaId, Double ipc) {
		Optional<Poliza> polizaOpt = polizaDao.findById(polizaId);

		if (!polizaOpt.isPresent()) {
			throw new IllegalArgumentException("Póliza no encontrada");
		}

		Poliza poliza = polizaOpt.get();

		// Validación: No se puede renovar una póliza cancelada
		if (poliza.getEstado() == EstadoPoliza.CANCELADA) {
			throw new IllegalStateException("No se puede renovar una póliza cancelada");
		}

		// Incrementar canon y prima en +IPC
		BigDecimal incremento = BigDecimal.valueOf(ipc / 100.0);
		BigDecimal nuevoCanon = poliza.getCanon().multiply(BigDecimal.ONE.add(incremento));
		BigDecimal nuevaPrima = poliza.getPrima().multiply(BigDecimal.ONE.add(incremento));

		poliza.setCanon(nuevoCanon);
		poliza.setPrima(nuevaPrima);
		poliza.setPorcentajeIpc(BigDecimal.valueOf(ipc));
		poliza.setEstado(EstadoPoliza.RENOVADA);
		poliza.setRenovacionAt(new Date());

		return polizaDao.save(poliza);
	}

	@Override
	@Transactional
	public Poliza cancelar(Long polizaId) {
		Optional<Poliza> polizaOpt = polizaDao.findById(polizaId);

		if (!polizaOpt.isPresent()) {
			throw new IllegalArgumentException("Póliza no encontrada");
		}

		Poliza poliza = polizaOpt.get();

		// Cambiar estado a CANCELADA
		poliza.setEstado(EstadoPoliza.CANCELADA);

		// La cancelación de una póliza cancela todos sus riesgos
		for (Riesgo riesgo : poliza.getRiesgos()) {
			riesgo.setEstado(EstadoPoliza.CANCELADA);
			riesgo.setCancelacionAt(new Date());
			riesgoDao.save(riesgo);
		}

		return polizaDao.save(poliza);
	}

	@Override
	@Transactional
	public Riesgo agregarRiesgo(Long polizaId, Riesgo riesgo) {
		Optional<Poliza> polizaOpt = polizaDao.findById(polizaId);

		if (!polizaOpt.isPresent()) {
			throw new IllegalArgumentException("Póliza no encontrada");
		}

		Poliza poliza = polizaOpt.get();

		// Validación: Agregar riesgo exige validación del tipo de póliza
		// Solo se puede agregar riesgo si es COLECTIVA
		if (poliza.getTipo() == TipoPoliza.INDIVIDUAL) {
			throw new IllegalStateException(
					"No se puede agregar riesgos a una póliza individual. Una póliza individual solo puede tener 1 riesgo.");
		}

		riesgo.setPoliza(poliza);
		riesgo.setCreateAt(new Date());
		riesgo.setEstado(EstadoPoliza.ACTIVA);

		poliza.getRiesgos().add(riesgo);

		Riesgo riesgoGuardado = riesgoDao.save(riesgo);
		polizaDao.save(poliza);

		return riesgoGuardado;
	}

	@Override
	@Transactional(readOnly = true)
	public List<Riesgo> obtenerRiesgos(Long polizaId) {
		Optional<Poliza> polizaOpt = polizaDao.findById(polizaId);

		if (!polizaOpt.isPresent()) {
			throw new IllegalArgumentException("Póliza no encontrada");
		}

		return polizaOpt.get().getRiesgos();
	}

	@Override
	@Transactional
	public Riesgo cancelarRiesgo(Long riesgoId) {
		Optional<Riesgo> riesgoOpt = riesgoDao.findById(riesgoId);

		if (!riesgoOpt.isPresent()) {
			throw new IllegalArgumentException("Riesgo no encontrado");
		}

		Riesgo riesgo = riesgoOpt.get();
		riesgo.setEstado(EstadoPoliza.CANCELADA);
		riesgo.setCancelacionAt(new Date());

		return riesgoDao.save(riesgo);
	}
}
