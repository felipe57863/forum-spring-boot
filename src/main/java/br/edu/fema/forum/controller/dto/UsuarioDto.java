package br.edu.fema.forum.controller.dto;

import br.edu.fema.forum.model.Usuario;

import java.util.List;
import java.util.stream.Collectors;

/**
 * DTO usado para devolver dados de usuários pela API.
 *
 * Para a atividade avaliativa, vamos devolver:
 * - id
 * - nome
 * - email
 *
 * A senha continua fora do DTO.
 */
public class UsuarioDto {

    private Long id;

    private String nome;

    private String email;

    public UsuarioDto(Usuario usuario) {
        this.id = usuario.getId();
        this.nome = usuario.getNome();
        this.email = usuario.getEmail();
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public static List<UsuarioDto> converter(List<Usuario> usuarios) {
        return usuarios.stream()
                .map(UsuarioDto::new)
                .collect(Collectors.toList());
    }
}