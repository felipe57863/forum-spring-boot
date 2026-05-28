package br.edu.fema.forum.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

import java.time.LocalDateTime;

/**
 * Entidade que representa uma resposta dentro de um tópico.
 */
@Entity
public class Resposta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String mensagem;

    @ManyToOne
    private Topico topico;

    private LocalDateTime dataCriacao = LocalDateTime.now();

    @ManyToOne
    private Usuario autor;

    private Boolean solucao = false;

    /**
     * Construtor padrão exigido pelo JPA/Hibernate.
     */
    public Resposta() {
    }

    /**
     * Construtor usado para cadastrar uma nova resposta.
     *
     * Ele será chamado pelo RespostaForm quando o usuário enviar
     * um POST /respostas.
     */
    public Resposta(String mensagem, Topico topico, Usuario autor) {
        this.mensagem = mensagem;
        this.topico = topico;
        this.autor = autor;
    }

    /**
     * Retorna o id da resposta.
     *
     * Usado pelo RespostaDto.
     */
    public Long getId() {
        return id;
    }

    /**
     * Retorna a mensagem da resposta.
     *
     * Usado pelo RespostaDto.
     */
    public String getMensagem() {
        return mensagem;
    }

    /**
     * Retorna a data de criação da resposta.
     *
     * Usado pelo RespostaDto.
     */
    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    /**
     * Retorna o autor da resposta.
     *
     * Usado pelo RespostaDto.
     */
    public Usuario getAutor() {
        return autor;
    }

    /**
     * Retorna o tópico ao qual esta resposta pertence.
     */
    public Topico getTopico() {
        return topico;
    }

    /**
     * Retorna se esta resposta solucionou o tópico.
     */
    public Boolean getSolucao() {
        return solucao;
    }

    /**
     * Altera a mensagem da resposta.
     *
     * Será útil caso você mantenha o PUT /respostas/{id}.
     */
    public void setMensagem(String mensagem) {
        this.mensagem = mensagem;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;

        result = prime * result + ((id == null) ? 0 : id.hashCode());

        return result;
    }
}