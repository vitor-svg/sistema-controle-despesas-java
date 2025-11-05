// Classe concreta que herda de Despesa

import java.time.LocalDate;

public class DespesaTransporte extends Despesa {
    public DespesaTransporte(String descricao, double valor, LocalDate vencimento) {
        super(descricao, valor, vencimento, "Transporte");
    }

    @Override
    public String getTipo() {
        return "Transporte";
    }
}
