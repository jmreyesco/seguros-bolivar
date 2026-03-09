package com.bolsadeideas.springboot.backend.apirest.controllers;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.bolsadeideas.springboot.backend.apirest.models.entity.EstadoPoliza;
import com.bolsadeideas.springboot.backend.apirest.models.entity.Poliza;
import com.bolsadeideas.springboot.backend.apirest.models.entity.Riesgo;
import com.bolsadeideas.springboot.backend.apirest.models.entity.TipoPoliza;
import com.bolsadeideas.springboot.backend.apirest.models.services.IPolizaService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@CrossOrigin(origins = { "http://localhost:4200" })
@RestController
@RequestMapping("/api/polizas")
public class PolizaRestController {

	@Autowired
	private IPolizaService polizaService;

	private final Logger log = LoggerFactory.getLogger(PolizaRestController.class);

	/**
	 * GET /polizas - Listar pólizas por "tipo" y "estado"
	 *
	 * @param tipo   - Tipo de póliza: INDIVIDUAL o COLECTIVA (opcional)
	 * @param estado - Estado de póliza: ACTIVA, RENOVADA o CANCELADA (opcional)
	 */
	@GetMapping
	public ResponseEntity<List<Poliza>> listarPolizas(
			@RequestParam(required = false) TipoPoliza tipo,
			@RequestParam(required = false) EstadoPoliza estado) {

		try {
			List<Poliza> polizas;

			if (tipo != null && estado != null) {
				// Listar por tipo Y estado
				polizas = polizaService.findByTipoAndEstado(tipo, estado);
			} else if (tipo != null) {
				// Listar por tipo
				polizas = polizaService.findAll().stream()
						.filter(p -> p.getTipo() == tipo)
						.collect(Collectors.toList());
			} else if (estado != null) {
				// Listar por estado
				polizas = polizaService.findAll().stream()
						.filter(p -> p.getEstado() == estado)
						.collect(Collectors.toList());
			} else {
				// Listar todas
				polizas = polizaService.findAll();
			}

			return ResponseEntity.ok(polizas);
		} catch (Exception e) {
			log.error("Error al listar pólizas", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
	}

	/**
	 * GET /polizas/{id}/riesgos - Obtener riesgos de una póliza
	 */
	@GetMapping("/{id}/riesgos")
	public ResponseEntity<List<Riesgo>> obtenerRiesgos(@PathVariable Long id) {
		try {
			List<Riesgo> riesgos = polizaService.obtenerRiesgos(id);
			return ResponseEntity.ok(riesgos);
		} catch (IllegalArgumentException e) {
			log.warn("Póliza no encontrada: {}", id);
			return ResponseEntity.notFound().build();
		} catch (Exception e) {
			log.error("Error al obtener riesgos", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
	}

	/**
	 * POST /polizas/{id}/renovar - Renovar una póliza
	 * Incrementa canon y prima en +IPC
	 * Estado pasa a "RENOVADA"
	 *
	 * Request body: { "ipc": 3.5 }
	 */
	@PostMapping("/{id}/renovar")
	public ResponseEntity<?> renovarPoliza(@PathVariable Long id, @RequestBody Map<String, Double> requestBody) {
		try {
			Double ipc = requestBody.get("ipc");

			if (ipc == null) {
				Map<String, String> error = new HashMap<>();
				error.put("mensaje", "El campo 'ipc' es obligatorio");
				return ResponseEntity.badRequest().body(error);
			}

			Poliza polizaRenovada = polizaService.renovar(id, ipc);
			return ResponseEntity.ok(polizaRenovada);
		} catch (IllegalArgumentException e) {
			log.warn("Póliza no encontrada: {}", id);
			return ResponseEntity.notFound().build();
		} catch (IllegalStateException e) {
			log.warn("Error al renovar póliza: {}", e.getMessage());
			Map<String, String> error = new HashMap<>();
			error.put("mensaje", e.getMessage());
			return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
		} catch (Exception e) {
			log.error("Error al renovar póliza", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
	}

	/**
	 * POST /polizas/{id}/cancelar - Cancelar una póliza
	 * La cancelación de una póliza cancela todos sus riesgos
	 */
	@PostMapping("/{id}/cancelar")
	public ResponseEntity<?> cancelarPoliza(@PathVariable Long id) {
		try {
			Poliza polizaCancelada = polizaService.cancelar(id);
			return ResponseEntity.ok(polizaCancelada);
		} catch (IllegalArgumentException e) {
			log.warn("Póliza no encontrada: {}", id);
			return ResponseEntity.notFound().build();
		} catch (Exception e) {
			log.error("Error al cancelar póliza", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
	}

	/**
	 * POST /polizas/{id}/riesgos - Agregar riesgo a una póliza
	 * Solo si tipo = COLECTIVA
	 */
	@PostMapping("/{id}/riesgos")
	public ResponseEntity<?> agregarRiesgo(@PathVariable Long id, @RequestBody Riesgo riesgo) {
		try {
			Riesgo riesgoGuardado = polizaService.agregarRiesgo(id, riesgo);
			return ResponseEntity.status(HttpStatus.CREATED).body(riesgoGuardado);
		} catch (IllegalArgumentException e) {
			log.warn("Póliza no encontrada: {}", id);
			return ResponseEntity.notFound().build();
		} catch (IllegalStateException e) {
			log.warn("Error al agregar riesgo: {}", e.getMessage());
			Map<String, String> error = new HashMap<>();
			error.put("mensaje", e.getMessage());
			return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
		} catch (Exception e) {
			log.error("Error al agregar riesgo", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
	}

	/**
	 * POST /riesgos/{id}/cancelar - Cancelar un riesgo
	 */
	@PostMapping("/riesgos/{id}/cancelar")
	public ResponseEntity<?> cancelarRiesgo(@PathVariable Long id) {
		try {
			Riesgo riesgoCancelado = polizaService.cancelarRiesgo(id);
			return ResponseEntity.ok(riesgoCancelado);
		} catch (IllegalArgumentException e) {
			log.warn("Riesgo no encontrado: {}", id);
			return ResponseEntity.notFound().build();
		} catch (Exception e) {
			log.error("Error al cancelar riesgo", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
	}
}
