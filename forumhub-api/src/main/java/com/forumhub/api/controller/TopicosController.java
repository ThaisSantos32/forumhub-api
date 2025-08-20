package com.forumhub.api.controller;
import com.forumhub.api.topico.Topico;
import com.forumhub.api.topico.TopicoRepository;
import com.forumhub.api.topico.TopicoRequestDTO;
import com.forumhub.api.topico.TopicoResponseDTO;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/topicos")
public class TopicosController {


    // https://chatgpt.com/share/68a64a30-0d10-800c-b76f-ded20472a9ab
    // Usar injeção de dependência via Construtor/Setter assim como AutenticacaoController, evitar usar @AutoWired direto
    @Autowired
    private TopicoRepository repository;

    @PostMapping
    public ResponseEntity<TopicoResponseDTO> cadastrar(
            @RequestBody @Valid TopicoRequestDTO dados,
            UriComponentsBuilder uriBuilder) {

        Topico topico = new Topico(dados);
        repository.save(topico);

        URI uri = uriBuilder.path("/topicos/{id}").buildAndExpand(topico.getId()).toUri();
        return ResponseEntity.created(uri).body(new TopicoResponseDTO(topico));
    }

    @GetMapping
    public ResponseEntity<Page<TopicoResponseDTO>> listar(
            @PageableDefault(size = 10, sort = {"dataCriacao"}) Pageable paginacao) {

        var page = repository.findAll(paginacao).map(TopicoResponseDTO::new);
        return ResponseEntity.ok(page);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TopicoResponseDTO> detalhar(@PathVariable Long id) {
        var topico = repository.getReferenceById(id);
        return ResponseEntity.ok(new TopicoResponseDTO(topico));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TopicoResponseDTO> atualizar(
            @PathVariable Long id,
            @RequestBody @Valid TopicoRequestDTO dados) {

        var topico = repository.getReferenceById(id);
        topico.atualizarInformacoes(dados);

        return ResponseEntity.ok(new TopicoResponseDTO(topico));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}