package com.cristina.demo.Models;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.Transient;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "usuarios")
public class Usuario {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	 @Column(unique = true)
	 @NotBlank(message="El nombre de usuario es obligatorio")
	 @Size(min = 3, max = 15, message="Debe tener entre 3 y 15 caracteres")
	private String nombreUsuario;
	
	@Pattern(
			  regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d).{8,}$",
			  message = "Debe tener mínimo 8 caracteres, una mayúscula, una minúscula y un número"
			)
	private String password;
	
	@Transient
	private String confirmacionPassword;
	
	@NotBlank(message="Ingrese un correo")
    @Email(message="Correo inválido")
	private String correo;
	
    @NotBlank(message="Ingrese un nombre")
    @Size(min = 3, message="Debe tener mínimo 3 caracteres")
	private String nombre;
	
    @NotBlank(message="Ingrese un apellido")
    @Size(min = 3, message="Debe tener mínimo 3 caracteres")
	private String apellido;
	
    @Past(message="Debe ser una fecha pasada")
    @DateTimeFormat(pattern="yyyy-MM-dd")
	private LocalDate fechaDeNacimiento;
	
	@CreationTimestamp
	@DateTimeFormat(pattern="yyyy-MM-dd")
	@Column(name = "fecha_creacion", updatable = false)
	private LocalDateTime  fechaCreacion;
	
	@UpdateTimestamp
	@Column(name = "fecha_actualizacion")
	private LocalDateTime  fechaActualizacion;
	
	public Usuario() {
		
	}
	
	
	public Usuario(Long id, @Size(min = 3, max = 15) String nombreUsuario, String password, String confirmacionPassword,
			String correo, @Size(min = 3) String nombre, @Size(min = 3) String apellido,
			@Past LocalDate fechaDeNacimiento, LocalDateTime fechaCreacion, LocalDateTime fechaActualizacion) {
		this.id = id;
		this.nombreUsuario = nombreUsuario;
		this.password = password;
		this.confirmacionPassword = confirmacionPassword;
		this.correo = correo;
		this.nombre = nombre;
		this.apellido = apellido;
		this.fechaDeNacimiento = fechaDeNacimiento;
		this.fechaCreacion = fechaCreacion;
		this.fechaActualizacion = fechaActualizacion;
	}
	
	
	

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNombreUsuario() {
		return nombreUsuario;
	}

	public void setNombreUsuario(String nombreUsuario) {
		this.nombreUsuario = nombreUsuario;
	}


	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getConfirmacionPassword() {
		return confirmacionPassword;
	}

	public void setConfirmacionPassword(String confirmacionPassword) {
		this.confirmacionPassword = confirmacionPassword;
	}

	public String getCorreo() {
		return correo;
	}

	public void setCorreo(String correo) {
		this.correo = correo;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellido() {
		return apellido;
	}

	public void setApellido(String apellido) {
		this.apellido = apellido;
	}

	public LocalDate getFechaDeNacimiento() {
		return fechaDeNacimiento;
	}

	public void setFechaDeNacimiento(LocalDate fechaDeNacimiento) {
		this.fechaDeNacimiento = fechaDeNacimiento;
	}

	public LocalDateTime getFechaCreacion() {
		return fechaCreacion;
	}

	public void setFechaCreacion(LocalDateTime fechaCreacion) {
		this.fechaCreacion = fechaCreacion;
	}

	public LocalDateTime getFechaActualizacion() {
		return fechaActualizacion;
	}

	public void setFechaActualizacion(LocalDateTime fechaActualizacion) {
		this.fechaActualizacion = fechaActualizacion;
	}


	
	

}
