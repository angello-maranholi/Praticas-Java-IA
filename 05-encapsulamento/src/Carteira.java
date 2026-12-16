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
}
