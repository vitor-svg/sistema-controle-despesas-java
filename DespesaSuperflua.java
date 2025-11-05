import java.time.LocalDate;

public class DespesaSuperflua extends Despesa {
    public DespesaSuperflua(String descricao, double valor, LocalDate vencimento) {
        super(descricao, valor, vencimento, "Supérfluo");
    }

    @Override
    public String getTipo() {
        return "Supérfluo";
    }
}
