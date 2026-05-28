package br.edu.fema.forum.model;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Entidade que representa um tópico do fórum.
 */
@Entity
public class Topico {

    /**
     * Identificador único do tópico.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Título do tópico.
     */
    private String titulo;

    /**
     * Mensagem principal do tópico.
     */
    private String mensagem;

    /**
     * Data de criação do tópico.
     */
    private LocalDateTime dataCriacao = LocalDateTime.now();

    /**
     * Status atual do tópico.
     */
    @Enumerated(EnumType.STRING)
    private StatusTopico status = StatusTopico.NAO_RESPONDIDO;

    /**
     * Autor do tópico.
     */
    @ManyToOne
    private Usuario autor;

    /**
     * Curso relacionado ao tópico.
     */
    @ManyToOne
    private Curso curso;

    /**
     * Respostas relacionadas ao tópico.
     */
    @OneToMany(mappedBy = "topico")
    private List<Resposta> respostas = new ArrayList<>();

    /**
     * Construtor padrão exigido pelo JPA/Hibernate.
     */
    public Topico() {
    }

    /**
     * Construtor usado no cadastro de tópico via TopicosForm.
     */
    public Topico(String titulo, String mensagem, Curso curso) {
        this.titulo = titulo;
        this.mensagem = mensagem;
        this.curso = curso;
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

    public StatusTopico getStatus() {
        return status;
    }

    public Usuario getAutor() {
        return autor;
    }

    public List<Resposta> getRespostas() {
        return respostas;
    }

    /**
     * Altera o título do tópico.
     *
     * Usado na atualização via PUT /topicos/{id}.
     */
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    /**
     * Altera a mensagem do tópico.
     *
     * Usado na atualização via PUT /topicos/{id}.
     */
    public void setMensagem(String mensagem) {
        this.mensagem = mensagem;
    }

    /**
     * Método hashCode usando o id como base.
     */
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;

        result = prime * result + ((id == null) ? 0 : id.hashCode());

        return result;
    }
}