package com.example.actapiprestamos.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Data
public class Prestamo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String codigoLibro;
    private String rutUsuario;
    private Integer diasPrestamo;
    private LocalDate fechaInicio;
}