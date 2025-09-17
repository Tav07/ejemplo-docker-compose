package co.edu.udem.ejemplodockercompose.service;

import co.edu.udem.ejemplodockercompose.model.Estudiante;

import co.edu.udem.ejemplodockercompose.repository.EstudianteRepository;

import org.springframework.stereotype.Service;

import java.util.NoSuchElementException;

@Service
public class EstudianteService {
    private final EstudianteRepository repo;

    public EstudianteService(EstudianteRepository repo) {
        this.repo = repo;
    }

    public Estudiante update(Long id, Estudiante datos) {
        Estudiante actual = repo.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Estudiante no encontrado: " + id));

        if (datos.getNombre() != null) actual.setNombre(datos.getNombre());
        if (datos.getEmail() != null) actual.setEmail(datos.getEmail());
        if (datos.getSemestre() != null) actual.setSemestre(datos.getSemestre());

        return repo.save(actual);
    }
}