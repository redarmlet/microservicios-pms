package com.example.pms_react.models.entities;

import jakarta.persistence.Embeddable;
import lombok.Data;

@Embeddable
@Data
public class Direcciones {

    private String comuna;

    private String calle;

    private Integer numero;

}
