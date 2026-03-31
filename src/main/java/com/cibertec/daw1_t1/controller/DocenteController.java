package com.cibertec.daw1_t1.controller;
import com.cibertec.daw1_t1.model.Docente;
import com.cibertec.daw1_t1.service.DocenteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/docente")
public class DocenteController {

private final DocenteService service;
public DocenteController(DocenteService service){this.service=service;}

@GetMapping("/listar")
public Object listarDocente(){
return ResponseEntity.ok(service.listar());
}

@GetMapping("/filtrar")
public Object filtrarDocentes(@RequestParam String apellido){
List<Docente> lista = service.filtrar(apellido);
if(lista.isEmpty()) return ResponseEntity.status(404).build();
return ResponseEntity.ok(lista);
}

@PostMapping("/crear")
public Object crearDocente(@RequestBody Docente d){
if(d.getNombres()==null || d.getApellidos()==null) return ResponseEntity.badRequest().build();
return ResponseEntity.ok(service.crear(d));
}
}
