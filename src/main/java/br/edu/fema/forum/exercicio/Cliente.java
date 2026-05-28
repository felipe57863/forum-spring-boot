package br.edu.fema.forum.exercicio;

/**
 * Classe que representa o dono de uma conta.
 *
 * Esta classe é simples porque o foco da apostila está em:
 * - construtores;
 * - atributos;
 * - métodos;
 * - uso de objetos.
 */
public class Cliente {

    /**
     * Nome do cliente.
     */
    private String nome;

    /**
     * CPF do cliente.
     */
    private String cpf;

    /**
     * Construtor padrão.
     *
     * Ele permite criar um Cliente sem informar dados no momento do new.
     *
     * Exemplo:
     * Cliente cliente = new Cliente();
     */
    public Cliente() {
    }

    /**
     * Construtor com parâmetros.
     *
     * Ele permite criar um Cliente já informando nome e CPF.
     *
     * Exemplo:
     * Cliente cliente = new Cliente("Luis Felipe", "12345678900");
     */
    public Cliente(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
    }

    /**
     * Retorna o nome do cliente.
     */
    public String getNome() {
        return nome;
    }

    /**
     * Altera o nome do cliente.
     */
    public void setNome(String nome) {
        this.nome = nome;
    }

    /**
     * Retorna o CPF do cliente.
     */
    public String getCpf() {
        return cpf;
    }

    /**
     * Altera o CPF do cliente.
     */
    public void setCpf(String cpf) {
        this.cpf = cpf;
    }
}