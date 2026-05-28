package br.edu.fema.forum.exercicio;

/**
 * Classe que representa uma conta corrente simples.
 *
 * Ela possui:
 * - número da conta;
 * - dono;
 * - saldo;
 * - métodos para sacar e depositar.
 */
public class Conta {

    /**
     * Atributo de classe.
     *
     * O static faz com que esse atributo pertença à classe Conta,
     * e não a cada objeto individualmente.
     *
     * Assim, todas as contas compartilham o mesmo contador.
     */
    private static int totalDeContas;

    /**
     * Número da conta.
     */
    private int numero;

    /**
     * Dono da conta.
     */
    private Cliente dono;

    /**
     * Saldo da conta.
     */
    private double saldo;

    /**
     * Construtor padrão.
     *
     * Sempre que criamos uma nova Conta com new Conta(),
     * este construtor é executado.
     */
    public Conta() {
        Conta.totalDeContas++;
    }

    /**
     * Construtor com parâmetros.
     *
     * Este construtor chama o construtor padrão usando this().
     * Isso evita repetir o código de incremento de totalDeContas.
     */
    public Conta(int numero, Cliente dono, double saldo) {
        this();
        this.numero = numero;
        this.dono = dono;
        this.saldo = saldo;
    }

    /**
     * Deposita dinheiro na conta.
     *
     * O valor precisa ser maior que zero.
     */
    public void deposita(double valor) {
        if (valor > 0) {
            this.saldo = this.saldo + valor;
        }
    }

    /**
     * Saca dinheiro da conta.
     *
     * O saque só acontece se:
     * - o valor for maior que zero;
     * - houver saldo suficiente.
     *
     * Retorna true se conseguiu sacar.
     * Retorna false se não conseguiu.
     */
    public boolean saca(double valor) {
        if (valor > 0 && valor <= this.saldo) {
            this.saldo = this.saldo - valor;
            return true;
        }

        return false;
    }

    /**
     * Retorna o total de contas criadas.
     *
     * Como o atributo totalDeContas é static,
     * o método também foi criado como static.
     *
     * Assim podemos chamar:
     * Conta.getTotalDeContas()
     */
    public static int getTotalDeContas() {
        return Conta.totalDeContas;
    }

    /**
     * Retorna o número da conta.
     */
    public int getNumero() {
        return numero;
    }

    /**
     * Retorna o dono da conta.
     */
    public Cliente getDono() {
        return dono;
    }

    /**
     * Retorna o saldo atual da conta.
     */
    public double getSaldo() {
        return saldo;
    }
}