import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        double saldoAtual = 1500.00;
        double poupancaAtual = 800.0;
        boolean sistemaRodando = true;
        int totalTransacoes = 0;

        while (sistemaRodando) {
            System.out.println("\n=== GERENCIADOR FINANCEIRO ===");
            System.out.println("[1] Registrar Entrada | [2] Registrar Saída | [3] Aporte em Poupança | [4] Ver saldo atual | [0] Sair");
            System.out.print("Escolha uma opção: ");
            int opcao = leitor.nextInt();
            leitor.nextLine(); // Limpar o buffer do scanner

            if (opcao >= 5) {
                System.out.println("Opção inválida. Por favor, escolha uma opção válida.");
                continue;
            }
            if (opcao == 0) {
                sistemaRodando = false;
                System.out.println("Encerrando o sistema. Até a próxima...");
                break;
            }
            if (opcao >= 1 && opcao <= 3) {
                System.out.println("Descrição da transação: ");
                String descricao = leitor.nextLine();
                System.out.println("Valor da transação: R$ ");
                double valor = leitor.nextDouble();

                if (opcao == 1) {
                    saldoAtual += valor;
                    System.out.println("Entrada registrada com sucesso!");
                } else if (opcao == 2) {
                    if (valor > saldoAtual) {
                        System.out.println("Saldo insuficiente para registrar a saída.");
                    } else {
                        saldoAtual -= valor;
                        System.out.println("Saída registrada: " + descricao + " no valor de R$ " + valor);
                    }
                } else if (opcao == 3) {
                    if (valor > saldoAtual) {
                        System.out.println("Erro: Saldo insuficiente para realizar o aporte em poupança.");
                    } else {
                        saldoAtual -= valor;
                        poupancaAtual += valor;
                        System.out.println("Aporte em poupança realizado com sucesso no valor de R$ " + valor);
                    }
                }
                ++totalTransacoes;
                continue;
            }
            if (opcao == 4) {
                System.out.println("Saldo Livre: R$ " + saldoAtual);
                System.out.println("Saldo Poupança: R$ " + poupancaAtual);
                System.out.println("Total de transações realizadas: " + totalTransacoes);
            }
        }
        leitor.close();
    }
}
