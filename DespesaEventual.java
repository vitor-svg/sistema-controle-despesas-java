import java.time.LocalDate;

public class DespesaEventual extends Despesa {
    public DespesaEventual(String descricao, double valor, LocalDate vencimento) {
        super(descricao, valor, vencimento, "Eventual");
    }

    @Override
    public String getTipo() {
        return "Eventual";
    }
}
