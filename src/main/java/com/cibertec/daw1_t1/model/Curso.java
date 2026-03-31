package com.cibertec.daw1_t1.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
public class Curso {
@Id @GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;

@NotBlank private String nombre;
@NotBlank private String carrera;
private String equivalencia;

// getters/setters
public Long getId(){return id;}
public void setId(Long id){this.id=id;}
public String getNombre(){return nombre;}
public void setNombre(String n){this.nombre=n;}
public String getCarrera(){return carrera;}
public void setCarrera(String c){this.carrera=c;}
public String getEquivalencia(){return equivalencia;}
public void setEquivalencia(String e){this.equivalencia=e;}
}
