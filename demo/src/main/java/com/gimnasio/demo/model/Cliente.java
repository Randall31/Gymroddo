package com.gimnasio.demo.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "clientes")
@Data
@NoArgsConstructor
@AllArgsConstructor

public class Cliente{
    @Id
    @Column(name = "cedula",length =50, nullable=false)
    private String cedula;
     
    @Column(name="nombre", length=100,nullable=false)
    private String nombre;

    @Column(name="telefono", length=50,nullable=false)
    private String telefono;

    @OneToMany(mappedBy = "cliente", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Membresia> membresia= new ArrayList<>();
}