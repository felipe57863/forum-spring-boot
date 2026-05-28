package br.edu.fema.forum.controller;

import br.edu.fema.forum.controller.dto.DetalhesDoTopicoDto;
import br.edu.fema.forum.controller.dto.TopicoDto;
import br.edu.fema.forum.controller.form.AtualizacaoTopicoForm;
import br.edu.fema.forum.controller.form.TopicosForm;
import br.edu.fema.forum.model.StatusTopico;
import br.edu.fema.forum.model.Topico;
import br.edu.fema.forum.repository.CursoRepository;
import br.edu.fema.forum.repository.TopicosRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Optional;

/**
 * Controller responsável pelos endpoints relacionados aos tópicos.
 */
@RestController
@RequestMapping("/topicos")
public class TopicosController {

    @Autowired
    private TopicosRepository topicosRepository;

    @Autowired
    private CursoRepository cursoRepository;

    /**
     * Lista tópicos.
     *
     * Exemplos:
     * GET /topicos
     * GET /topicos?nomeCurso=Spring Boot
     * GET /topicos?status=NAO_RESPONDIDO
     */
    @GetMapping
    public List<TopicoDto> lista(
            @RequestParam(required = false) String nomeCurso,
            @RequestParam(required = false) StatusTopico status) {

        List<Topico> topicos;

        if (nomeCurso != null) {
            topicos = topicosRepository.findByCursoNome(nomeCurso);
        } else if (status != null) {
            topicos = topicosRepository.findByStatus(status);
        } else {
            topicos = topicosRepository.findAll();
        }

        return TopicoDto.converter(topicos);
    }

    /**
     * Cadastra um novo tópico.
     *
     * Endpoint:
     * POST /topicos
     */
    @PostMapping
    @Transactional
    public ResponseEntity<TopicoDto> cadastrar(
            @RequestBody @Valid TopicosForm form,
            UriComponentsBuilder uriBuilder) {

        Topico topico = form.converter(cursoRepository);

        topicosRepository.save(topico);

        URI uri = uriBuilder
                .path("/topicos/{id}")
                .buildAndExpand(topico.getId())
                .toUri();

        return ResponseEntity
                .created(uri)
                .body(new TopicoDto(topico));
    }

    /**
     * Detalha um tópico específico.
     *
     * Endpoint:
     * GET /topicos/{id}
     *
     * Agora utiliza findById para tratar o caso de id inexistente.
     */
    @GetMapping("/{id}")
    public ResponseEntity<DetalhesDoTopicoDto> detalhar(@PathVariable Long id) {

        Optional<Topico> optional = topicosRepository.findById(id);

        if (optional.isPresent()) {
            Topico topico = optional.get();
            return ResponseEntity.ok(new DetalhesDoTopicoDto(topico));
        }

        return ResponseEntity.notFound().build();
    }

    /**
     * Atualiza um tópico existente.
     *
     * Endpoint:
     * PUT /topicos/{id}
     *
     * Antes de atualizar, verifica se o id existe.
     */
    @PutMapping("/{id}")
    @Transactional
    public ResponseEntity<TopicoDto> atualizar(
            @PathVariable Long id,
            @RequestBody @Valid AtualizacaoTopicoForm form) {

        Optional<Topico> optional = topicosRepository.findById(id);

        if (optional.isPresent()) {
            Topico topico = form.atualizar(id, topicosRepository);
            return ResponseEntity.ok(new TopicoDto(topico));
        }

        return ResponseEntity.notFound().build();
    }

    /**
     * Remove um tópico existente.
     *
     * Endpoint:
     * DELETE /topicos/{id}
     *
     * Antes de remover, verifica se o id existe.
     */
    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity<?> remover(@PathVariable Long id) {

        Optional<Topico> optional = topicosRepository.findById(id);

        if (optional.isPresent()) {
            topicosRepository.deleteById(id);
            return ResponseEntity.ok().build();
        }

        return ResponseEntity.notFound().build();
    }
}