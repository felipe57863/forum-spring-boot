package br.edu.fema.forum.exercicio;

/**
 * Classe que representa uma conta poupança.
 *
 * O exercício pede uma classe ContaPoupanca com:
 * - dono;
 * - número da conta;
 * - saldo;
 * - método saca;
 * - método deposita;
 * - método calcula rendimento mensal.
 */
public class ContaPoupanca {

    /**
     * Número da conta poupança.
     */
    private int numero;

    /**
     * Dono da conta poupança.
     */
    private Cliente dono;

    /**
     * Saldo da conta poupança.
     */
    private double saldo;

    /**
     * Taxa de rendimento mensal.
     *
     * A apostila pede rendimento de 0,07.
     * Isso representa 7% do saldo.
     */
    private double taxaRendimentoMensal = 0.07;

    /**
     * Construtor padrão.
     */
    public ContaPoupanca() {
    }

    /**
     * Construtor com parâmetros.
     *
     * Permite criar uma conta poupança já com:
     * - número;
     * - dono;
     * - saldo inicial.
     */
    public ContaPoupanca(int numero, Cliente dono, double saldo) {
        this.numero = numero;
        this.dono = dono;
        this.saldo = saldo;
    }

    /**
     * Deposita dinheiro na poupança.
     *
     * O depósito só é feito se o valor for maior que zero.
     */
    public void deposita(double valor) {
        if (valor > 0) {
            this.saldo = this.saldo + valor;
        }
    }

    /**
     * Saca dinheiro da poupança.
     *
     * Retorna true quando o saque dá certo.
     * Retorna false quando o saldo é insuficiente ou o valor é inválido.
     */
    public boolean saca(double valor) {
        if (valor > 0 && valor <= this.saldo) {
            this.saldo = this.saldo - valor;
            return true;
        }

        return false;
    }

    /**
     * Calcula o rendimento mensal da poupança.
     *
     * Exemplo:
     * saldo = 1000
     * taxa = 0.07
     * rendimento = 70
     *
     * Depois do rendimento:
     * saldo = 1070
     *
     * O método retorna o valor que rendeu no mês.
     */
    public double calculaRendimentoMensal() {
        double rendimento = this.saldo * this.taxaRendimentoMensal;
        this.saldo = this.saldo + rendimento;

        return rendimento;
    }

    /**
     * Retorna o número da conta poupança.
     */
    public int getNumero() {
        return numero;
    }

    /**
     * Retorna o dono da conta poupança.
     */
    public Cliente getDono() {
        return dono;
    }

    /**
     * Retorna o saldo atual da conta poupança.
     */
    public double getSaldo() {
        return saldo;
    }
}