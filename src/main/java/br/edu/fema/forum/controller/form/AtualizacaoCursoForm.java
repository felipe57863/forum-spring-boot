package br.edu.fema.forum.controller.form;

import br.edu.fema.forum.model.Curso;
import br.edu.fema.forum.repository.CursoRepository;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import org.hibernate.validator.constraints.Length;

/**
 * Form usado para atualizar um curso.
 *
 * A atividade da apostila informa que, pela regra de negócio,
 * somente o nome do curso pode ser alterado.
 *
 * Por isso, este Form possui apenas o campo nome.
 */
public class AtualizacaoCursoForm {

    /**
     * Novo nome do curso.
     *
     * Mantemos validação para não aceitar nome vazio
     * e exigir no mínimo 5 caracteres, seguindo a validação
     * já trabalhada na apostila anterior.
     */
    @NotNull
    @NotEmpty
    @Length(min = 5)
    private String nome;

    /**
     * Construtor padrão necessário para o Spring/Jackson.
     */
    public AtualizacaoCursoForm() {
    }

    /**
     * Atualiza apenas o nome do curso.
     *
     * A categoria não é alterada, porque a regra de negócio
     * da apostila diz que somente o nome pode ser modificado.
     */
    public Curso atualizar(Long id, CursoRepository cursoRepository) {
        Curso curso = cursoRepository.getReferenceById(id);

        curso.setNome(this.nome);

        return curso;
    }

    /**
     * Setter usado pelo Spring/Jackson para preencher o nome
     * a partir do JSON recebido.
     */
    public void setNome(String nome) {
        this.nome = nome;
    }
}