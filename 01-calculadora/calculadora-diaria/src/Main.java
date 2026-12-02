public class Main {
    public static void main(String[] args) {

        final String TITULAR = "Angello";
        double saldoInicial = 200.00;
        double entradaSalario = 3000.00;
        double saidaCartao = 2000.00;
        double aporteCofre = 600.00;
        double saldoFinal = saldoInicial + entradaSalario - saidaCartao - aporteCofre;
        System.out.println("Relatório de: " + TITULAR);
        System.out.println("Saldo livre final: R$ " + saldoFinal);

        if (saldoFinal < 0) {
            System.out.println("Saldo negativo, cuidado!");
        } else if (saldoFinal < 200) {
            System.out.println("Saldo baixo, atenção!");
        } else {
            System.out.println("Saldo positivo, parabéns!");
        }

        double cofre = 0.00 + aporteCofre;
        System.out.println("Valor no cofre: R$ " + cofre);
        double metaFinanceira = 1000.00;

        if (cofre >= metaFinanceira) {
            System.out.println("Meta financeira atingida!");
        } else {
            System.out.println("Meta financeira não atingida.");
        }
    }
}
