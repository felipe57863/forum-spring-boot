package br.edu.fema.forum.controller.form;

import br.edu.fema.forum.model.Curso;
import br.edu.fema.forum.model.Topico;
import br.edu.fema.forum.repository.CursoRepository;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import org.hibernate.validator.constraints.Length;

/**
 * Form usado para receber dados de cadastro de tópico.
 *
 * Form representa os dados que chegam do cliente para a API.
 */
public class TopicosForm {

    /**
     * Título do novo tópico.
     *
     * @NotNull impede valor null.
     * @NotEmpty impede texto vazio.
     * @Length(min = 5) exige no mínimo 5 caracteres.
     */
    @NotNull
    @NotEmpty
    @Length(min = 5)
    private String titulo;

    /**
     * Mensagem do novo tópico.
     *
     * A apostila usa mínimo de 10 caracteres para mensagem.
     */
    @NotNull
    @NotEmpty
    @Length(min = 10)
    private String mensagem;

    /**
     * Nome do curso relacionado ao tópico.
     */
    @NotNull
    @NotEmpty
    private String nomeCurso;

    /**
     * Construtor padrão necessário para o Spring/Jackson
     * converter o JSON em objeto Java.
     */
    public TopicosForm() {
    }

    /**
     * Converte o Form em entidade Topico.
     */
    public Topico converter(CursoRepository cursoRepository) {
        Curso curso = cursoRepository.findByNome(this.nomeCurso);

        return new Topico(this.titulo, this.mensagem, curso);
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setMensagem(String mensagem) {
        this.mensagem = mensagem;
    }

    public void setNomeCurso(String nomeCurso) {
        this.nomeCurso = nomeCurso;
    }
}