package com.cibertec.daw1_t1.service;
import com.cibertec.daw1_t1.model.Docente;
import com.cibertec.daw1_t1.repository.DocenteRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DocenteService {
private final DocenteRepository repo;
public DocenteService(DocenteRepository repo){this.repo=repo;}

public List<Docente> listar(){return repo.findAll();}
public List<Docente> filtrar(String prefijo){return repo.findByApellidosStartingWith(prefijo);}
public Docente crear(Docente d){return repo.save(d);}
}
