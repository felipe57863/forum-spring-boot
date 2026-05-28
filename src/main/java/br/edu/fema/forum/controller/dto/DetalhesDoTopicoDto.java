package br.edu.fema.forum.controller.dto;

import br.edu.fema.forum.model.StatusTopico;
import br.edu.fema.forum.model.Topico;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * DTO usado para devolver os detalhes de um tópico específico.
 *
 * Diferente do TopicoDto, que é usado na listagem simples,
 * este DTO traz mais informações:
 * - autor;
 * - status;
 * - respostas.
 */
public class DetalhesDoTopicoDto {

    /**
     * Id do tópico.
     */
    private Long id;

    /**
     * Título do tópico.
     */
    private String titulo;

    /**
     * Mensagem do tópico.
     */
    private String mensagem;

    /**
     * Data de criação do tópico.
     */
    private LocalDateTime dataCriacao;

    /**
     * Nome do autor do tópico.
     */
    private String nomeAutor;

    /**
     * Status atual do tópico.
     */
    private StatusTopico status;

    /**
     * Lista de respostas do tópico.
     */
    private List<RespostaDto> respostas;

    /**
     * Construtor que recebe uma entidade Topico
     * e copia os dados necessários para a resposta detalhada.
     */
    public DetalhesDoTopicoDto(Topico topico) {
        this.id = topico.getId();
        this.titulo = topico.getTitulo();
        this.mensagem = topico.getMensagem();
        this.dataCriacao = topico.getDataCriacao();

        /*
         * A apostila usa:
         * topico.getAutor().getNome()
         *
         * Porém, no nosso projeto, tópicos cadastrados via POST
         * ainda podem ficar sem autor. Por isso, protegemos contra null.
         */
        if (topico.getAutor() != null) {
            this.nomeAutor = topico.getAutor().getNome();
        }

        this.status = topico.getStatus();

        /*
         * Converte a lista de entidades Resposta
         * para uma lista de RespostaDto.
         */
        this.respostas = new ArrayList<>();
        this.respostas.addAll(
                topico.getRespostas()
                        .stream()
                        .map(RespostaDto::new)
                        .collect(Collectors.toList())
        );
    }

    public Long getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getMensagem() {
        return mensagem;
    }

    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    public String getNomeAutor() {
        return nomeAutor;
    }

    public StatusTopico getStatus() {
        return status;
    }

    public List<RespostaDto> getRespostas() {
        return respostas;
    }
}