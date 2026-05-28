package br.edu.fema.forum.controller.dto;

import br.edu.fema.forum.model.Topico;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * DTO usado para devolver dados de tópicos pela API.
 *
 * DTO significa Data Transfer Object.
 * Ele serve para controlar quais informações serão enviadas
 * na resposta da API.
 *
 * Nesta classe, seguimos a orientação da apostila:
 * em DTOs, gerar somente métodos GET.
 */
public class TopicoDto {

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
     * Construtor do DTO.
     *
     * Ele recebe um objeto Topico e copia apenas os dados
     * que queremos devolver na API.
     */
    public TopicoDto(Topico topico) {
        this.id = topico.getId();
        this.titulo = topico.getTitulo();
        this.mensagem = topico.getMensagem();
        this.dataCriacao = topico.getDataCriacao();
    }

    /**
     * Retorna o id do tópico.
     *
     * O Spring/Jackson usa os getters para montar o JSON.
     */
    public Long getId() {
        return id;
    }

    /**
     * Retorna o título do tópico.
     */
    public String getTitulo() {
        return titulo;
    }

    /**
     * Retorna a mensagem do tópico.
     */
    public String getMensagem() {
        return mensagem;
    }

    /**
     * Retorna a data de criação do tópico.
     */
    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    /**
     * Método responsável por converter uma lista de Topico
     * em uma lista de TopicoDto.
     *
     * A apostila chama atenção para essa conversão porque a API
     * não deve necessariamente devolver o objeto de domínio completo.
     */
    public static List<TopicoDto> converter(List<Topico> topicos) {
        return topicos.stream()
                .map(TopicoDto::new)
                .collect(Collectors.toList());
    }
}
