package com.cibertec.daw1_t1.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
public class Docente {
@Id @GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;

@NotBlank private String nombres;
@NotBlank private String apellidos;
@NotBlank private String carrera;
@NotBlank private String facultad;
private String especializacion;

// getters/setters
public Long getId(){return id;}
public void setId(Long id){this.id=id;}
public String getNombres(){return nombres;}
public void setNombres(String n){this.nombres=n;}
public String getApellidos(){return apellidos;}
public void setApellidos(String a){this.apellidos=a;}
public String getCarrera(){return carrera;}
public void setCarrera(String c){this.carrera=c;}
public String getFacultad(){return facultad;}
public void setFacultad(String f){this.facultad=f;}
public String getEspecializacion(){return especializacion;}
public void setEspecializacion(String e){this.especializacion=e;}
}
