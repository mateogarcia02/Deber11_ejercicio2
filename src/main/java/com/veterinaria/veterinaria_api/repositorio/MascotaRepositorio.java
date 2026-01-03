package com.veterinaria.veterinaria_api.repositorio;

import com.veterinaria.veterinaria_api.model.Mascota;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class MascotaRepositorio {

    private List<Mascota> mascotas = new ArrayList<>();
    private Long contadorId = 1L;

    public List<Mascota> findAll() {
        return mascotas;
    }

    public Optional<Mascota> findById(Long id) {
        return mascotas.stream()
                .filter(m -> m.getId().equals(id))
                .findFirst();
    }

    public Mascota save(Mascota mascota) {
        mascota.setId(contadorId++);
        mascotas.add(mascota);
        return mascota;
    }

    public List<Mascota> findMenoresDe(int edad) {
        return mascotas.stream()
                .filter(m -> calcularEdad(m.getFechaNacimiento()) < edad)
                .collect(Collectors.toList());
    }

    private int calcularEdad(LocalDate fechaNacimiento) {
        return Period.between(fechaNacimiento, LocalDate.now()).getYears();
    }
}
