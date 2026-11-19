package com.example.pms_react.models.entities;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Table;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
@Table(name="Cuentas")
public class Cuentas {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_cuenta;

    @Column(nullable = false)
    private String nombre_cuenta;

    @Column(nullable = false)
    private String apellido_cuenta;

    @Column(nullable = false)
    private String correo_cuenta;

    @Column(nullable = false)
    private String contraseña_cuenta;

    @Column(nullable = false)
    private LocalDate fecha_nac_cuenta;

    @Embedded
    public Direcciones direccion_cuenta;

    @Column(nullable = true)
    private String codigo_ref_cuenta;

    @Column(nullable = false)
    private LocalDate fecha_registro_cuenta;

}
