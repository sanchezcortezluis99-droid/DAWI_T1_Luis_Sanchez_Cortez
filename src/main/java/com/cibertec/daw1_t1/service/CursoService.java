package com.cibertec.daw1_t1.service;
import com.cibertec.daw1_t1.model.Curso;
import com.cibertec.daw1_t1.repository.CursoRepository;
import org.springframework.stereotype.Service;
import java.util.Comparator;
import java.util.List;

@Service
public class CursoService {
private final CursoRepository repo;
public CursoService(CursoRepository repo){this.repo=repo;}

public List<Curso> listar(){
return repo.findAll().stream()
.sorted(Comparator.comparing(Curso::getNombre).reversed())
.toList();
}

public Curso actualizar(Long id, Curso c){
return repo.findById(id).map(x->{
x.setNombre(c.getNombre());
x.setCarrera(c.getCarrera());
x.setEquivalencia(c.getEquivalencia());
return repo.save(x);
}).orElse(null);
}

public Curso crear(Curso c){return repo.save(c);}
}
