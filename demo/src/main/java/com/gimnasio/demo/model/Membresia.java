package com.gimnasio.demo.model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "membresias")
@Data
@NoArgsConstructor
@AllArgsConstructor

public class Membresia {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idMembresia;

    @Column(name="tipo", length=50,nullable=false)
    private String tipo;

    @Column(name="fechaInicio", nullable=false)
    private LocalDate fechaInicio;

    @Column(name="fechaFin", nullable=false)
    private LocalDate fechaFin;

    @ManyToOne
    @JoinColumn(name = "cliente_cedula")
    private Cliente cliente;

    @Transient 
    public long getDiasRestantes(){
            if(fechaInicio==null)return 0;

            return ChronoUnit.DAYS.between(LocalDate.now(), fechaFin);

    }
}