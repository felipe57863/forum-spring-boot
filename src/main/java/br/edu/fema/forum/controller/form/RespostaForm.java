package br.edu.fema.forum.controller.form;

import br.edu.fema.forum.model.Resposta;
import br.edu.fema.forum.model.Topico;
import br.edu.fema.forum.model.Usuario;
import br.edu.fema.forum.repository.TopicosRepository;
import br.edu.fema.forum.repository.UsuariosRepository;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import org.hibernate.validator.constraints.Length;

/**
 * Form usado para receber os dados de cadastro de uma resposta.
 */
public class RespostaForm {

    @NotNull
    @NotEmpty
    @Length(min = 10)
    private String mensagem;

    @NotNull
    private Long topicoId;

    @NotNull
    private Long autorId;

    public RespostaForm() {
    }

    /**
     * Converte o Form em uma entidade Resposta.
     */
    public Resposta converter(
            TopicosRepository topicosRepository,
            UsuariosRepository usuariosRepository) {

        Topico topico = topicosRepository.getReferenceById(this.topicoId);
        Usuario autor = usuariosRepository.getReferenceById(this.autorId);

        return new Resposta(this.mensagem, topico, autor);
    }

    public void setMensagem(String mensagem) {
        this.mensagem = mensagem;
    }

    public void setTopicoId(Long topicoId) {
        this.topicoId = topicoId;
    }

    public void setAutorId(Long autorId) {
        this.autorId = autorId;
    }
}