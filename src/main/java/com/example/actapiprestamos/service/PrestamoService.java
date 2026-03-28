package com.example.actapiprestamos.service;

import com.example.actapiprestamos.model.Prestamo;
import com.example.actapiprestamos.repository.PrestamoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class PrestamoService {

    @Autowired
    private PrestamoRepository repo;

    public Object registrar(Prestamo p) {
        if (p.getCodigoLibro() == null || p.getCodigoLibro().isEmpty()) {
            return "Error: Codigo libro no puede estar vacío.";
        }
        
        if (p.getDiasPrestamo() == null || p.getDiasPrestamo() > 30) {
            return "Error: Plazo prestamo excede el límite 30 días.";
        }

        if (p.getRutUsuario() == null || p.getRutUsuario().length() < 8) {
            return "Error: RUT ingresado inválido.";
        }

        p.setFechaInicio(LocalDate.now());
        return repo.save(p);
    }

    public List<Prestamo> listarTodo() {
        return repo.findAll();
    }

    public Optional<Prestamo> buscar(Long id) {
        return repo.findById(id);
    }
}