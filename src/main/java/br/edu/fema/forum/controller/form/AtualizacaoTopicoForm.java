package br.edu.fema.forum.controller.form;

import br.edu.fema.forum.model.Topico;
import br.edu.fema.forum.repository.TopicosRepository;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import org.hibernate.validator.constraints.Length;

/**
 * Form usado para receber os dados de atualização de um tópico.
 *
 * Não usamos o TopicosForm aqui porque o cadastro e a atualização
 * podem ter regras diferentes.
 *
 * Nesta etapa, vamos permitir atualizar apenas:
 * - título
 * - mensagem
 */
public class AtualizacaoTopicoForm {

    /**
     * Novo título do tópico.
     *
     * Não pode ser nulo, vazio e precisa ter no mínimo 5 caracteres.
     */
    @NotNull
    @NotEmpty
    @Length(min = 5)
    private String titulo;

    /**
     * Nova mensagem do tópico.
     *
     * Não pode ser nula, vazia e precisa ter no mínimo 10 caracteres.
     */
    @NotNull
    @NotEmpty
    @Length(min = 10)
    private String mensagem;

    /**
     * Construtor padrão necessário para o Spring/Jackson
     * converter o JSON recebido em objeto Java.
     */
    public AtualizacaoTopicoForm() {
    }

    /**
     * Atualiza o tópico no banco.
     *
     * Primeiro buscamos o tópico pelo id usando o repository.
     * Depois alteramos os campos permitidos.
     *
     * Como o método do controller estará com @Transactional,
     * a JPA/Hibernate detecta as alterações e executa o UPDATE
     * automaticamente ao final da transação.
     */
    public Topico atualizar(Long id, TopicosRepository topicosRepository) {
        Topico topico = topicosRepository.getReferenceById(id);

        topico.setTitulo(this.titulo);
        topico.setMensagem(this.mensagem);

        return topico;
    }

    /**
     * Setter usado pelo Spring/Jackson para preencher o título
     * a partir do JSON recebido.
     */
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    /**
     * Setter usado pelo Spring/Jackson para preencher a mensagem
     * a partir do JSON recebido.
     */
    public void setMensagem(String mensagem) {
        this.mensagem = mensagem;
    }
}