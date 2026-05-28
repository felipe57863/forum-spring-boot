package br.edu.fema.forum.controller;

import br.edu.fema.forum.controller.dto.CursoDto;
import br.edu.fema.forum.controller.form.AtualizacaoCursoForm;
import br.edu.fema.forum.controller.form.CursoForm;
import br.edu.fema.forum.model.Curso;
import br.edu.fema.forum.repository.CursoRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

/**
 * Controller responsável pelos endpoints relacionados a cursos.
 */
@RestController
@RequestMapping("/cursos")
public class CursosController {

    @Autowired
    private CursoRepository cursoRepository;

    /**
     * Lista os cursos cadastrados com paginação e ordenação.
     *
     * Endpoint:
     * GET /cursos
     *
     * Exemplos:
     * GET /cursos
     * GET /cursos?page=0&size=2
     * GET /cursos?page=0&size=2&sort=nome,asc
     * GET /cursos?page=0&size=2&sort=id,desc
     *
     * Por padrão:
     * página 0, tamanho 10, ordenado por id em ordem decrescente.
     */
    @GetMapping
    public Page<CursoDto> lista(
            @PageableDefault(sort = "id", direction = Direction.DESC, page = 0, size = 10)
            Pageable paginacao) {

        Page<Curso> cursos = cursoRepository.findAll(paginacao);

        return CursoDto.converter(cursos);
    }

    /**
     * Cadastra um novo curso.
     *
     * Endpoint:
     * POST /cursos
     */
    @PostMapping
    @Transactional
    public ResponseEntity<CursoDto> cadastrar(
            @RequestBody @Valid CursoForm form,
            UriComponentsBuilder uriBuilder) {

        Curso curso = form.converter();

        cursoRepository.save(curso);

        URI uri = uriBuilder
                .path("/cursos/{id}")
                .buildAndExpand(curso.getId())
                .toUri();

        return ResponseEntity
                .created(uri)
                .body(new CursoDto(curso));
    }

    /**
     * Atualiza um curso existente.
     *
     * Endpoint:
     * PUT /cursos/{id}
     *
     * Regra de negócio:
     * somente o nome do curso pode ser alterado.
     */
    @PutMapping("/{id}")
    @Transactional
    public ResponseEntity<CursoDto> atualizar(
            @PathVariable Long id,
            @RequestBody @Valid AtualizacaoCursoForm form) {

        Curso curso = form.atualizar(id, cursoRepository);

        return ResponseEntity.ok(new CursoDto(curso));
    }

    /**
     * Remove um curso existente.
     *
     * Endpoint:
     * DELETE /cursos/{id}
     */
    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity<?> remover(@PathVariable Long id) {

        /*
         * Remove o curso pelo id.
         *
         * Atenção:
         * se o curso estiver vinculado a algum tópico,
         * o banco pode bloquear a exclusão por causa da chave estrangeira.
         */
        cursoRepository.deleteById(id);

        /*
         * Retorna HTTP 200 OK sem corpo na resposta.
         */
        return ResponseEntity.ok().build();
    }
}