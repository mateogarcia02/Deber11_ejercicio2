package com.veterinaria.veterinaria_api.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Mascota {

    private Long id;
    private String nombre;
    private String especie;
    private LocalDate fechaNacimiento;
    private String propietario;

}
