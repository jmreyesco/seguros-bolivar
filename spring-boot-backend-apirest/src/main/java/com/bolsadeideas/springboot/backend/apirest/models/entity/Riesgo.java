package com.bolsadeideas.springboot.backend.apirest.models.entity;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "riesgos")
public class Riesgo implements Serializable {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false)
	private String descripcion;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private EstadoPoliza estado; // ACTIVA, RENOVADA, CANCELADA

	@Column(name = "create_at")
	@Temporal(TemporalType.DATE)
	private Date createAt;

	@Column(name = "cancelacion_at")
	@Temporal(TemporalType.DATE)
	private Date cancelacionAt;

	@ManyToOne
	@JoinColumn(name = "poliza_id", nullable = false)
	@JsonIgnore
	private Poliza poliza;

	public Riesgo() {
	}

	public Riesgo(String descripcion, Poliza poliza) {
		this.descripcion = descripcion;
		this.poliza = poliza;
		this.estado = EstadoPoliza.ACTIVA;
		this.createAt = new Date();
	}

	// Getters y Setters

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public EstadoPoliza getEstado() {
		return estado;
	}

	public void setEstado(EstadoPoliza estado) {
		this.estado = estado;
	}

	public Date getCreateAt() {
		return createAt;
	}

	public void setCreateAt(Date createAt) {
		this.createAt = createAt;
	}

	public Date getCancelacionAt() {
		return cancelacionAt;
	}

	public void setCancelacionAt(Date cancelacionAt) {
		this.cancelacionAt = cancelacionAt;
	}

	public Poliza getPoliza() {
		return poliza;
	}

	public void setPoliza(Poliza poliza) {
		this.poliza = poliza;
	}

	private static final long serialVersionUID = 1L;
}

