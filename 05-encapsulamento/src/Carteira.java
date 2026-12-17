import java.util.ArrayList;
import java.util.List;

public class Carteira {

    // Atributos privados (ninguém de fora altera)
    private double saldoAtual;
    private double poupancaTotal;
    private List<Lancamento> historico;

    //Construtor para definir a carteira inicial
    public Carteira(double saldoInicial, double poupancaInicial) {
        this.saldoAtual = saldoInicial;
        this.poupancaTotal = poupancaInicial;
        this.historico = new ArrayList<>();
    }

    //Registrar Entrada
    public void registrarEntrada(String descricao, String tipo, double valor) {
        if (valor <= 0) {
            System.out.println("Valor de entrada inválido. Deve ser maior que zero.");
            return;
        }
        this.saldoAtual += valor;
        this.historico.add(new Lancamento(descricao, "Entrada", valor));
        System.out.println("Entrada de " + descricao + " no valor de R$" + valor + " registrada com sucesso.");
    }

    //Registrar Saída
    public void registrarSaida(String descricao, String tipo, double valor) {
        if (valor <= 0) {
            System.out.println("Valor de saída inválido. Deve ser maior que zero.");
            return;
        }
        if (valor > this.saldoAtual) {
            System.out.println("Saldo atual insuficiente para a operação.");
            return;
        }
        this.saldoAtual -= valor;
        this.historico.add(new Lancamento(descricao, "Saída", valor));
        System.out.println("Saída de " + descricao + " no valor de R$" + valor + " registrada com sucesso.");
    }

    //Registrar poupança
    public void registrarPoupanca(String descricao, String tipo, double valor) {
        if (valor <= 0) {
            System.out.println("Valor de poupança inválido. Deve ser maior que zero.");
            return;
        }
        if (valor > this.saldoAtual) {
            System.out.println("Saldo atual insuficiente para a operação.");
            return;
        }
        this.saldoAtual -= valor;
        this.poupancaTotal += valor;
        this.historico.add(new Lancamento(descricao, "Poupança", valor));
        System.out.println(descricao + " no valor de R$" + valor + " registrada na Poupança com sucesso.");
    }

    //Consulta de saldo
    public double consultarSaldo() {
        return this.saldoAtual;
    }

    public double consultarPoupanca() {
        return this.poupancaTotal;
    }

    public List<Lancamento> consultarHistorico() {
        return this.historico;
    }
} 
