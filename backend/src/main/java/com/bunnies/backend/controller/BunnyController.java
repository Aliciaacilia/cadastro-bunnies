package com.bunnies.backend.controller;

import com.bunnies.backend.model.Bunny;
import com.bunnies.backend.service.BunnyService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

@RestController
@RequestMapping("/bunnies")
@CrossOrigin
public class BunnyController {

    private final BunnyService service;

    public BunnyController(BunnyService service) {
        this.service = service;
    }

    @GetMapping
    public List<Bunny> listar() {
        return service.listar();
    }

        @PostMapping
    public ResponseEntity<?> cadastrar(@RequestBody Bunny bunny) {
        try {
            Bunny salva = service.cadastrar(bunny);
            return ResponseEntity.status(HttpStatus.CREATED).body(salva);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

        @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable Long id) {
        boolean removida = service.remover(id);

        if (removida) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}