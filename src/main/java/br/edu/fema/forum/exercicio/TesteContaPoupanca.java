package br.edu.fema.forum.exercicio;

/**
 * Classe usada para testar o exercício da ContaPoupanca.
 *
 * Esta classe tem um método main próprio.
 * Ela não interfere no Spring Boot.
 */
public class TesteContaPoupanca {

    public static void main(String[] args) {

        /*
         * Criando o cliente.
         */
        Cliente cliente = new Cliente("Luis Felipe", "12345678900");

        /*
         * Criando uma conta corrente com saldo de R$ 1500,00.
         *
         * A ideia é tirar R$ 1000,00 da conta corrente
         * e colocar na conta poupança.
         */
        Conta contaCorrente = new Conta(1, cliente, 1500.00);

        /*
         * Criando a conta poupança inicialmente com saldo zero.
         */
        ContaPoupanca contaPoupanca = new ContaPoupanca(2, cliente, 0.00);

        /*
         * Valor que será transferido da conta corrente para a poupança.
         */
        double valorTransferencia = 1000.00;

        /*
         * Primeiro tentamos sacar da conta corrente.
         */
        boolean saqueRealizado = contaCorrente.saca(valorTransferencia);

        /*
         * Se o saque deu certo, depositamos o valor na poupança.
         */
        if (saqueRealizado) {
            contaPoupanca.deposita(valorTransferencia);
        }

        /*
         * Calculando o rendimento mensal da poupança.
         *
         * Como a poupança ficou com R$ 1000,00,
         * o rendimento de 0,07 será:
         *
         * 1000 * 0.07 = 70
         */
        double rendimento = contaPoupanca.calculaRendimentoMensal();

        /*
         * Exibindo os resultados.
         */
        System.out.println("Dono da conta: " + cliente.getNome());
        System.out.println("Saldo final da conta corrente: R$ " + contaCorrente.getSaldo());
        System.out.println("Saldo inicial depositado na poupança: R$ " + valorTransferencia);
        System.out.println("Rendimento do primeiro mês: R$ " + rendimento);
        System.out.println("Saldo final da poupança: R$ " + contaPoupanca.getSaldo());

        /*
         * Testando atributo static.
         *
         * Aqui chamamos o método pela classe Conta,
         * e não por um objeto específico.
         */
        System.out.println("Total de contas correntes criadas: " + Conta.getTotalDeContas());
    }
}