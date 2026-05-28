package br.edu.fema.forum.config.validacao;

/**
 * DTO usado para devolver erros de validação de formulário.
 *
 * Em vez de retornar um erro gigante com stack trace,
 * vamos retornar uma lista simples com:
 * - campo que deu erro;
 * - mensagem do erro.
 */
public class ErroFormularioDto {

    /**
     * Nome do campo que falhou na validação.
     *
     * Exemplo:
     * titulo
     * mensagem
     * nome
     * categoria
     */
    private String campo;

    /**
     * Mensagem explicando o erro.
     *
     * Exemplo:
     * não deve estar vazio
     * o comprimento deve ser entre 5 e 2147483647
     */
    private String erro;

    /**
     * Construtor usado para montar o erro.
     */
    public ErroFormularioDto(String campo, String erro) {
        this.campo = campo;
        this.erro = erro;
    }

    /**
     * Retorna o campo que deu erro.
     */
    public String getCampo() {
        return campo;
    }

    /**
     * Retorna a mensagem de erro.
     */
    public String getErro() {
        return erro;
    }
}