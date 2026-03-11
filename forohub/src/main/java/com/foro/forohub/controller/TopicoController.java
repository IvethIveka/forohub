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

    // LISTAR TODOS LOS TOPICOS
    @GetMapping
    public List<Topico> listarTopicos() {
        return repository.findAll();
    }

    // OBTENER TOPICO POR ID
    @GetMapping("/{id}")
    public Topico obtenerTopicoPorId(@PathVariable Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Topico no encontrado"));
    }

    // CREAR NUEVO TOPICO
    @PostMapping
    public Topico crearTopico(@RequestBody Topico topico) {
        return repository.save(topico);
    }

    // ACTUALIZAR TOPICO
    @PutMapping("/{id}")
    public Topico actualizarTopico(@PathVariable Long id, @RequestBody Topico topicoActualizado) {

        Topico topico = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Topico no encontrado"));

        topico.setTitulo(topicoActualizado.getTitulo());
        topico.setMensaje(topicoActualizado.getMensaje());
        topico.setAutor(topicoActualizado.getAutor());
        topico.setCurso(topicoActualizado.getCurso());

        return repository.save(topico);
    }

    // ELIMINAR TOPICO
    @DeleteMapping("/{id}")
    public void eliminarTopico(@PathVariable Long id) {
        repository.deleteById(id);
    }
}