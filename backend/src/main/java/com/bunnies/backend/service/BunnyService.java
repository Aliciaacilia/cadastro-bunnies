package com.bunnies.backend.service;

import com.bunnies.backend.model.Bunny;
import com.bunnies.backend.repository.BunnyRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BunnyService {

    private final BunnyRepository repository;

    public BunnyService(BunnyRepository repository) {
        this.repository = repository;
    }

    public List<Bunny> listar() {
        return repository.findAll();
    }

    public Bunny cadastrar(Bunny bunny) {
        if (estaVazio(bunny.getNome())) {
            throw new IllegalArgumentException("Nome e obrigatorio.");
        }
        if (estaVazio(bunny.getApelido())) {
            throw new IllegalArgumentException("Apelido e obrigatorio.");
        }
        if (estaVazio(bunny.getEmail())
                || !bunny.getEmail().contains("@")
                || !bunny.getEmail().contains(".")) {
            throw new IllegalArgumentException("E-mail invalido.");
        }
        if (bunny.getBio() != null && bunny.getBio().length() > 100) {
            throw new IllegalArgumentException("A bio pode ter no maximo 100 caracteres.");
        }
        if (estaVazio(bunny.getCor()) || estaVazio(bunny.getBias())
                || estaVazio(bunny.getAlbum()) || estaVazio(bunny.getMusica())) {
            throw new IllegalArgumentException("Escolha uma opcao em todas as listas.");
        }
        bunny.setId(null);
        return repository.save(bunny);
    }

    public boolean remover(Long id) {
        if (!repository.existsById(id)) {
            return false;
        }
        repository.deleteById(id);
        return true;
    }
    private boolean estaVazio(String texto) {
        return texto == null || texto.isBlank();
    }
}