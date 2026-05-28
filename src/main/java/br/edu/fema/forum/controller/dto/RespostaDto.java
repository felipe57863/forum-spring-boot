package br.edu.fema.forum.controller.dto;

import br.edu.fema.forum.model.Resposta;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * DTO usado para devolver os dados de uma resposta.
 *
 * Não devolvemos a entidade Resposta diretamente,
 * porque a entidade pode ter dados ou relacionamentos
 * que não queremos expor na API.
 */
public class RespostaDto {

    /**
     * Id da resposta.
     */
    private Long id;

    /**
     * Mensagem da resposta.
     */
    private String mensagem;

    /**
     * Data de criação da resposta.
     */
    private LocalDateTime dataCriacao;

    /**
     * Nome do autor da resposta.
     */
    private String nomeAutor;

    /**
     * Construtor que recebe uma entidade Resposta
     * e copia apenas os dados que queremos devolver no JSON.
     */
    public RespostaDto(Resposta resposta) {
        this.id = resposta.getId();
        this.mensagem = resposta.getMensagem();
        this.dataCriacao = resposta.getDataCriacao();

        /*
         * Na apostila, o código usa:
         * resposta.getAutor().getNome()
         *
         * Aqui deixamos com uma pequena proteção contra null,
         * porque no nosso projeto ainda pode existir resposta sem autor.
         */
        if (resposta.getAutor() != null) {
            this.nomeAutor = resposta.getAutor().getNome();
        }
    }

    public Long getId() {
        return id;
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

    /**
     * Converte uma lista de entidades Resposta
     * para uma lista de RespostaDto.
     *
     * Esse método será usado no endpoint GET /respostas.
     */
    public static List<RespostaDto> converter(List<Resposta> respostas) {
        return respostas.stream()
                .map(RespostaDto::new)
                .collect(Collectors.toList());
    }
}