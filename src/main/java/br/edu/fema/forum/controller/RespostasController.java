package br.edu.fema.forum.controller;

import br.edu.fema.forum.controller.dto.RespostaDto;
import br.edu.fema.forum.controller.form.RespostaForm;
import br.edu.fema.forum.model.Resposta;
import br.edu.fema.forum.repository.RespostasRepository;
import br.edu.fema.forum.repository.TopicosRepository;
import br.edu.fema.forum.repository.UsuariosRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;

/**
 * Controller responsável pelos endpoints relacionados às respostas.
 */
@RestController
@RequestMapping("/respostas")
public class RespostasController {

    @Autowired
    private RespostasRepository respostasRepository;

    @Autowired
    private TopicosRepository topicosRepository;

    @Autowired
    private UsuariosRepository usuariosRepository;

    /**
     * Lista todas as respostas cadastradas.
     *
     * Endpoint:
     * GET /respostas
     */
    @GetMapping
    public List<RespostaDto> lista() {
        List<Resposta> respostas = respostasRepository.findAll();

        return RespostaDto.converter(respostas);
    }

    /**
     * Cadastra uma nova resposta.
     *
     * Endpoint:
     * POST /respostas
     */
    @PostMapping
    @Transactional
    public ResponseEntity<RespostaDto> cadastrar(
            @RequestBody @Valid RespostaForm form,
            UriComponentsBuilder uriBuilder) {

        Resposta resposta = form.converter(topicosRepository, usuariosRepository);

        respostasRepository.save(resposta);

        URI uri = uriBuilder
                .path("/respostas/{id}")
                .buildAndExpand(resposta.getId())
                .toUri();

        return ResponseEntity
                .created(uri)
                .body(new RespostaDto(resposta));
    }
}