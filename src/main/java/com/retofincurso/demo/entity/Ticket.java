package com.retofincurso.demo.entity;

import java.time.LocalDateTime;
import java.util.Objects;

import jakarta.persistence.*;

@Entity
@Table(name="ticket_atencion_cliente")
public class Ticket {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	private String ultimoEstado;
	private LocalDateTime fechaUltimaModificacion;
	private int idCliente;
	private int idUsuario;
	private int idTipoInicidencia;
	private int idPrioridad;
	private String UltimoComentario;
	
	public Ticket() {}

	public Ticket(String ultimoEstado, LocalDateTime fechaUltimaModificacion, int idCliente, int idUsuario,
			int idTipoInicidencia, int idPrioridad, String ultimoComentario) {
		super();
		this.ultimoEstado = ultimoEstado;
		this.fechaUltimaModificacion = fechaUltimaModificacion;
		this.idCliente = idCliente;
		this.idUsuario = idUsuario;
		this.idTipoInicidencia = idTipoInicidencia;
		this.idPrioridad = idPrioridad;
		UltimoComentario = ultimoComentario;
	}

	public int getId() {
		return id;
	}

	public String getUltimoEstado() {
		return ultimoEstado;
	}

	public void setUltimoEstado(String ultimoEstado) {
		this.ultimoEstado = ultimoEstado;
	}

	public LocalDateTime getFechaUltimaModificacion() {
		return fechaUltimaModificacion;
	}

	public void setFechaUltimaModificacion(LocalDateTime fechaUltimaModificacion) {
		this.fechaUltimaModificacion = fechaUltimaModificacion;
	}

	public int getIdCliente() {
		return idCliente;
	}

	public void setIdCliente(int idCliente) {
		this.idCliente = idCliente;
	}

	public int getIdUsuario() {
		return idUsuario;
	}

	public void setIdUsuario(int idUsuario) {
		this.idUsuario = idUsuario;
	}

	public int getIdTipoInicidencia() {
		return idTipoInicidencia;
	}

	public void setIdTipoInicidencia(int idTipoInicidencia) {
		this.idTipoInicidencia = idTipoInicidencia;
	}

	public int getIdPrioridad() {
		return idPrioridad;
	}

	public void setIdPrioridad(int idPrioridad) {
		this.idPrioridad = idPrioridad;
	}

	public String getUltimoComentario() {
		return UltimoComentario;
	}

	public void setUltimoComentario(String ultimoComentario) {
		UltimoComentario = ultimoComentario;
	}

	@Override
	public int hashCode() {
		return Objects.hash(UltimoComentario, fechaUltimaModificacion, id, idCliente, idPrioridad, idTipoInicidencia,
				idUsuario, ultimoEstado);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Ticket other = (Ticket) obj;
		return Objects.equals(UltimoComentario, other.UltimoComentario)
				&& Objects.equals(fechaUltimaModificacion, other.fechaUltimaModificacion) && id == other.id
				&& idCliente == other.idCliente && idPrioridad == other.idPrioridad
				&& idTipoInicidencia == other.idTipoInicidencia && idUsuario == other.idUsuario
				&& Objects.equals(ultimoEstado, other.ultimoEstado);
	}
	

}
