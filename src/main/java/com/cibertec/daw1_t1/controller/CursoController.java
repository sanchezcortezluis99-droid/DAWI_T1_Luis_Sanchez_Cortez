package com.cibertec.daw1_t1.controller;
import com.cibertec.daw1_t1.model.Curso;
import com.cibertec.daw1_t1.service.CursoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/curso")
public class CursoController {

private final CursoService service;
public CursoController(CursoService service){this.service=service;}

@GetMapping("/listar")
public Object listarCursos(){
return ResponseEntity.ok(service.listar());
}

@PutMapping("/actualizar/{id}")
public Object filtrarDocentes(@PathVariable Long id, @RequestBody Curso c){
Curso actualizado = service.actualizar(id,c);
if(actualizado==null) return ResponseEntity.badRequest().build();
return ResponseEntity.ok(actualizado);
}

@PostMapping("/crear")
public Object crearDocente(@RequestBody Curso c){
if(c.getNombre()==null) return ResponseEntity.badRequest().build();
return ResponseEntity.ok(service.crear(c));
}
}
