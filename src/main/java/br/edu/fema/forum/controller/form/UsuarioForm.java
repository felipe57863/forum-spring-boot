package br.edu.fema.forum.controller.form;

import br.edu.fema.forum.model.Usuario;

/**
 * Form usado para receber dados de cadastro de usuário.
 *
 * Este arquivo atende à atividade final da apostila:
 * desenvolver um endpoint para cadastrar um novo usuário
 * utilizando boas práticas de APIs RESTful com Forms.
 */
public class UsuarioForm {

    /**
     * Nome do novo usuário.
     */
    private String nome;

    /**
     * E-mail do novo usuário.
     */
    private String email;

    /**
     * Senha do novo usuário.
     *
     * A senha entra no cadastro, mas não será enviada no UsuarioDto.
     */
    private String senha;

    /**
     * Construtor padrão necessário para o Spring/Jackson.
     */
    public UsuarioForm() {
    }

    /**
     * Converte o Form em uma entidade Usuario.
     */
    public Usuario converter() {
        return new Usuario(this.nome, this.email, this.senha);
    }

    /**
     * Setter usado pelo Spring/Jackson para preencher o nome.
     */
    public void setNome(String nome) {
        this.nome = nome;
    }

    /**
     * Setter usado pelo Spring/Jackson para preencher o e-mail.
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Setter usado pelo Spring/Jackson para preencher a senha.
     */
    public void setSenha(String senha) {
        this.senha = senha;
    }
}