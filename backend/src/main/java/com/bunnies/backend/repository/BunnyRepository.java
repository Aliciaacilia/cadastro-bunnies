package com.bunnies.backend.repository;

import com.bunnies.backend.model.Bunny;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;

@Repository
public class BunnyRepository {

    private final List<Bunny> bunnies = new ArrayList<>();
    private Long proximoId = 1L;

    public List<Bunny> listar() {
        return new ArrayList<>(bunnies);
    }

    public Bunny salvar(Bunny bunny) {
        bunny.setId(proximoId);
        proximoId++;
        bunnies.add(bunny);
        return bunny;
    }

    public boolean remover(Long id) {
        return bunnies.removeIf(b -> b.getId().equals(id));
    }
}