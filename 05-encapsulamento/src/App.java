import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        Carteira minhaCarteira = new Carteira(1500.00, 800.00);
        boolean sistemaAtivo = true;

        while (sistemaAtivo) {
            System.out.println("\n=== GERENCIADOR FINANCEIRO ===");
            System.out.println("Selecione a opçao desejada:");
            System.out.println("[1] Entradas | [2] Saídas | [3] Aporte Poupança | [4] Consultar Saldo | [5] Ver Extrato Completo | [0] Sair");

            int opcao = leitor.nextInt();
            leitor.nextLine();

            if (opcao == 0) {
                sistemaAtivo = false;
                System.out.println("Encerrando o sistema.");
                break;
            }
            if (opcao == 4) {
                System.out.println("Saldo Atual: R$" + minhaCarteira.getSaldoAtual());
                System.out.println("Total em Poupança: R$" + minhaCarteira.getPoupancaTotal());
                System.out.println("Total de registros: " + minhaCarteira.getHistorico().size());
                continue;
            }
            if (opcao == 5) {
                System.out.println("=== EXTRATO COMPLETO ===");
                if (minhaCarteira.getHistorico().isEmpty()) {
                    System.out.println("Nenhum lançamento registrado.");
                } else {
                    for (Lancamento lancamento : minhaCarteira.getHistorico()) {
                        System.out.println(lancamento.descricao() + " | " + lancamento.tipo() + " | R$" + lancamento.valor());
                    }
                }
                continue;
            }

        }
    }
}
