package com.example.actapiprestamos.controller;

import com.example.actapiprestamos.model.Prestamo;
import com.example.actapiprestamos.service.PrestamoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/prestamos")
public class PrestamoController {

    @Autowired
    private PrestamoService service;

    @PostMapping
    public ResponseEntity<?> guardar(@RequestBody Prestamo p) {
        Object res = service.registrar(p);
        
        if (res instanceof String) {
            //400 Bad Request + error
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(res);
        }
        
        //201 Created + objeto guardado
        return ResponseEntity.status(HttpStatus.CREATED).body(res);
    }

    @GetMapping
    public ResponseEntity<List<Prestamo>> obtenerTodos() {
        return ResponseEntity.ok(service.listarTodo());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerPorId(@PathVariable Long id) {
        Optional<Prestamo> prestamoOpt = service.buscar(id);
        
        if (prestamoOpt.isPresent()) {
            //200 OK
            return ResponseEntity.ok(prestamoOpt.get());
        } else {
            //404 Not Found 
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                                 .body("El préstamo solicitado no existe.");
        }
    }
}