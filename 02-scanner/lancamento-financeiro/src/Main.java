import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        double saldoAtual = 1500.00;
        double poupancaAtual = 800.00;

        System.out.println("=== NOVO LANÇAMENTO FINANCEIRO ===");
        System.out.println("Descrição do lançamento: ");
        String descricao = leitor.nextLine();

        System.out.println("Tipo: [1] Entrada | [2] Saída | [3] Patrimônio");
        System.out.println("Escolha o número: ");
        int tipo = leitor.nextInt();

        System.out.println("Valor do lançamento: R$");
        double valor = leitor.nextDouble();

        if (tipo == 1) {
            saldoAtual += valor;
            System.out.println("Lançamento de entrada registrado com sucesso!");
        } else if (tipo == 2) {
            if (valor > saldoAtual) {
                System.out.println("Saldo insuficiente para registrar a saída.");

                System.out.println("Deseja utilizar a poupança? [1] Sim | [2] Não");
                System.out.println("Escolha o número: ");
                int opcao = leitor.nextInt();
                // if (opcao == 1) {
                //if (valor <= (saldoAtual + poupancaAtual)) {
                //    double valorPoupanca = valor - saldoAtual;
                //    saldoAtual = 0;
                //     poupancaAtual -= valorPoupanca;
                //     System.out.println("Lançamento de saída registrado com sucesso utilizando a poupança!");
                // } else {
                //     System.out.println("Saldo insuficiente na poupança também. Lançamento não registrado.");
                //  }
                // } else {
                //      System.out.println("Lançamento não registrado.");
                // }

            } else {
                saldoAtual -= valor;
                System.out.println("Lançamento de saída registrado com sucesso!");
            }
        } else if (tipo == 3) {
            poupancaAtual += valor;
            System.out.println("Lançamento de poupança registrado com sucesso!");
        } else {
            System.out.println("Tipo inválido. Lançamento não registrado.");
        }

        System.out.println("----------------------------------");
        System.out.println("Novo saldo livre: R$ " + saldoAtual);
        System.out.println("Total poupança: R$ " + poupancaAtual);

        leitor.close();
    }
}
