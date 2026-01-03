package com.veterinaria.veterinaria_api.controller;

import com.veterinaria.veterinaria_api.model.Mascota;
import com.veterinaria.veterinaria_api.repositorio.MascotaRepositorio;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/mascotas")
public class MascotaController {

    private final MascotaRepositorio repository;

    public MascotaController(MascotaRepositorio repository) {
        this.repository = repository;
    }

    // GET /mascotas
    @GetMapping
    public ResponseEntity<List<Mascota>> obtenerTodas() {
        return new ResponseEntity<>(repository.findAll(), HttpStatus.OK);
    }

    // GET /mascotas/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Mascota> obtenerPorId(@PathVariable Long id) {
        return repository.findById(id)
                .map(mascota -> new ResponseEntity<>(mascota, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    // GET /mascotas/menores?edad=...
    @GetMapping("/menores")
    public ResponseEntity<List<Mascota>> obtenerMenores(@RequestParam int edad) {
        List<Mascota> menores = repository.findMenoresDe(edad);
        return new ResponseEntity<>(menores, HttpStatus.OK);
    }

    // POST /mascotas
    @PostMapping
    public ResponseEntity<Mascota> crearMascota(@RequestBody Mascota mascota) {
        Mascota nueva = repository.save(mascota);
        return new ResponseEntity<>(nueva, HttpStatus.CREATED);
    }
}
