package com.miguel.agenda.controller;

import com.miguel.agenda.dto.ContatoDTO;
import com.miguel.agenda.service.ContatoService;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/contatos")
public class ContatoController {

    private final ContatoService contatoService;

    public ContatoController(ContatoService contatoService) {
        this.contatoService = contatoService;
    }

    @GetMapping
    public ResponseEntity<List<ContatoDTO>> listar(
            @RequestParam(required = false) String nome,
            @RequestParam(required = false) String grupo) {
        return ResponseEntity.ok(contatoService.listar(nome, grupo));
    }

    @GetMapping("/favoritos")
    public ResponseEntity<List<ContatoDTO>> favoritos() {
        return ResponseEntity.ok(contatoService.favoritos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ContatoDTO> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(contatoService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<ContatoDTO> criar(@Valid @RequestBody ContatoDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(contatoService.criar(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ContatoDTO> atualizar(@PathVariable Long id, @Valid @RequestBody ContatoDTO dto) {
        return ResponseEntity.ok(contatoService.atualizar(id, dto));
    }

    @PatchMapping("/{id}/favorito")
    public ResponseEntity<ContatoDTO> toggleFavorito(@PathVariable Long id) {
        return ResponseEntity.ok(contatoService.toggleFavorito(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        contatoService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
