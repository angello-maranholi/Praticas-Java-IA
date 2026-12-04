import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        double saldoAtual = 1500.00;
        double patrimonioAtual = 800.00;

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
            saldoAtual -= valor;
            System.out.println("Lançamento de saída registrado com sucesso!");
        } else if (tipo == 3) {
            patrimonioAtual += valor;
            System.out.println("Lançamento de patrimônio registrado com sucesso!");
        } else {
            System.out.println("Tipo inválido. Lançamento não registrado.");
        }

        System.out.println("----------------------------------");
        System.out.println("Novo saldo livre: R$ " + saldoAtual);
        System.out.println("Total patrimônio: R$ " + patrimonioAtual);

        leitor.close();
    }
}
