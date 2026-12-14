import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner leitor = new Scanner(System.in);
        List<Lancamento> historico = new ArrayList<>();

        double saldoAtual = 1500.00;
        double poupancaTotal = 800.00;
        boolean sistemaRodando = true;

        while (sistemaRodando) {
            System.out.println("\n=== GERENCIADOR FINANCEIRO ===");
            System.out.println("[1] Registrtar Entrada | [2] Registrar Saída | [3] Aporte Poupança | [4] Ver Resumo Atual | [5] Consultar Extrato | [0] Sair");
            System.out.print("Escolha uma opção: ");

            int opcao = leitor.nextInt();
            leitor.nextLine();

            if (opcao == 0) {
                sistemaRodando = false;
                System.out.println("Encerrando o sistema!");
                break;
            }
            if (opcao == 4) {
                System.out.println("Saldo Atual: R$ " + saldoAtual);
                System.out.println("Total em Poupança: R$ " + poupancaTotal);
                System.out.println("Total de Registros: " + historico.size());
                continue;
            }
            if (opcao == 5) {
                System.out.println("\n--- EXTRATO FINANCEIRO ---");
                if (historico.isEmpty()) {
                    System.out.println("Nenhum registro encontrado.");
                } else {
                    for (Lancamento item : historico) {
                        System.out.println("[" + item.tipo() + "]" + item.descricao() + " - R$ " + item.valor());
                    }
                }
                continue;
            }
            if (opcao >= 1 && opcao <= 3) {
                System.out.println("Descrição: ");
                String descricao = leitor.nextLine();

                System.out.println("Valor (R$): ");
                double valor = leitor.nextDouble();
                leitor.nextLine();

                if (valor <= 0) {
                    System.out.println("Valor inválido! Por favor, tente novamente.");
                    continue;
                }
                if (opcao == 1) {
                    saldoAtual += valor;
                    Lancamento novo = new Lancamento(descricao, "ENTRADA", valor);
                    historico.add(novo);
                    System.out.println("Entrada registrada com sucesso!");
                } else if (opcao == 2) {
                    if (valor > saldoAtual) {
                        System.out.println("Saldo insuficiente! Operação não realizada.");
                    } else {
                        saldoAtual -= valor;
                        Lancamento novo = new Lancamento(descricao, "SAÍDA", valor);
                        historico.add(novo);
                        System.out.println("Saída registrada com sucesso!");
                    }
                } else if (opcao == 3) {
                    if (valor > saldoAtual) {
                        System.out.println("Saldo insuficiente para investir! Operação não realizada.");
                    } else {
                        saldoAtual -= valor;
                        poupancaTotal += valor;
                        Lancamento novo = new Lancamento(descricao, "APORTE POUPANÇA", valor);
                        historico.add(novo);
                        System.out.println("Aporte para poupança registrado com sucesso!");
                    }
                }
            } else {
                System.out.println("Opção inválida! Por favor, tente novamente.");
            }
        }
        leitor.close();
    }
}
