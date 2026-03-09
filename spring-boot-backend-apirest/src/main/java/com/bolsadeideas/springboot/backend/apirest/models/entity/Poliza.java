package com.bolsadeideas.springboot.backend.apirest.models.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

@Entity
@Table(name = "polizas")
public class Poliza implements Serializable {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false)
	private String numero;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private TipoPoliza tipo; // INDIVIDUAL o COLECTIVA

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private EstadoPoliza estado; // ACTIVA, RENOVADA, CANCELADA

	@Column(nullable = false)
	private BigDecimal canon; // Valor del canon

	@Column(nullable = false)
	private BigDecimal prima; // Valor de la prima

	@Column(name = "porcentaje_ipc")
	private BigDecimal porcentajeIpc; // Incremento IPC para renovación

	@Column(name = "create_at")
	@Temporal(TemporalType.DATE)
	private Date createAt;

	@Column(name = "renovacion_at")
	@Temporal(TemporalType.DATE)
	private Date renovacionAt;

	@OneToMany(mappedBy = "poliza", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<Riesgo> riesgos = new ArrayList<>();

	public Poliza() {
	}

	public Poliza(String numero, TipoPoliza tipo, BigDecimal canon, BigDecimal prima) {
		this.numero = numero;
		this.tipo = tipo;
		this.canon = canon;
		this.prima = prima;
		this.estado = EstadoPoliza.ACTIVA;
		this.porcentajeIpc = BigDecimal.ZERO;
		this.createAt = new Date();
	}

	// Getters y Setters

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNumero() {
		return numero;
	}

	public void setNumero(String numero) {
		this.numero = numero;
	}

	public TipoPoliza getTipo() {
		return tipo;
	}

	public void setTipo(TipoPoliza tipo) {
		this.tipo = tipo;
	}

	public EstadoPoliza getEstado() {
		return estado;
	}

	public void setEstado(EstadoPoliza estado) {
		this.estado = estado;
	}

	public BigDecimal getCanon() {
		return canon;
	}

	public void setCanon(BigDecimal canon) {
		this.canon = canon;
	}

	public BigDecimal getPrima() {
		return prima;
	}

	public void setPrima(BigDecimal prima) {
		this.prima = prima;
	}

	public BigDecimal getPorcentajeIpc() {
		return porcentajeIpc;
	}

	public void setPorcentajeIpc(BigDecimal porcentajeIpc) {
		this.porcentajeIpc = porcentajeIpc;
	}

	public Date getCreateAt() {
		return createAt;
	}

	public void setCreateAt(Date createAt) {
		this.createAt = createAt;
	}

	public Date getRenovacionAt() {
		return renovacionAt;
	}

	public void setRenovacionAt(Date renovacionAt) {
		this.renovacionAt = renovacionAt;
	}

	public List<Riesgo> getRiesgos() {
		return riesgos;
	}

	public void setRiesgos(List<Riesgo> riesgos) {
		this.riesgos = riesgos;
	}

	private static final long serialVersionUID = 1L;
}

