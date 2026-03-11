package com.foro.forohub.controller;

import com.foro.forohub.model.Topico;
import com.foro.forohub.repository.TopicoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    @Autowired
    private TopicoRepository repository;

    @GetMapping
    public List<Topico> listarTopicos() {
        return repository.findAll();
    }

    @PostMapping
    public Topico crearTopico(@RequestBody Topico topico) {
        return repository.save(topico);
    }

    @DeleteMapping("/{id}")
    public void eliminarTopico(@PathVariable Long id) {
        repository.deleteById(id);
    }
}