package br.chain.models;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.UUID;
import jakarta.persistence.*;
import org.springframework.hateoas.RepresentationModel;

@Entity
@Table(name = "traces")
public class Trace extends RepresentationModel<Trace> implements Serializable{
	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	private UUID id;
	private String codigo;
	private String tipo;
	private String descricao;
	private String localColeta;
	private LocalDateTime dataColeta;
	private String responsavelAtual;
	private String status;
	private String hashBlockchain;
	private LocalDateTime criadoEm;
	private LocalDateTime atualizadoEm;

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public String getCodigo() {
		return codigo;
	}

	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public String getLocalColeta() {
		return localColeta;
	}

	public void setLocalColeta(String localColeta) {
		this.localColeta = localColeta;
	}

	public LocalDateTime getDataColeta() {
		return dataColeta;
	}

	public void setDataColeta(LocalDateTime dataColeta) {
		this.dataColeta = dataColeta;
	}

	public String getResponsavelAtual() {
		return responsavelAtual;
	}

	public void setResponsavelAtual(String responsavelAtual) {
		this.responsavelAtual = responsavelAtual;
	}

	public String getHashBlockchain() {
		return hashBlockchain;
	}

	public void setHashBlockchain(String hashBlockchain) {
		this.hashBlockchain = hashBlockchain;
	}

	public LocalDateTime getCriadoEm() {
		return criadoEm;
	}

	public void setCriadoEm(LocalDateTime criadoEm) {
		this.criadoEm = criadoEm;
	}

	public LocalDateTime getAtualizadoEm() {
		return atualizadoEm;
	}

	public void setAtualizadoEm(LocalDateTime atualizadoEm) {
		this.atualizadoEm = atualizadoEm;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
}
