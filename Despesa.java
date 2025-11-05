// Classe abstrata base que representa uma despesa genérica
// Usa herança para ser estendida por classes específicas (Transporte, Eventual etc.)

import java.time.LocalDate;

public abstract class Despesa {
    protected String descricao;
    protected double valor;
    protected LocalDate vencimento;
    protected String categoria;
    protected boolean paga;

    // Atributo estático para contar total de despesas criadas
    private static int contador = 0;

    // Construtor padrão
    public Despesa() {
        contador++;
    }

    // Construtor sobrecarregado
    public Despesa(String descricao, double valor, LocalDate vencimento, String categoria) {
        this.descricao = descricao;
        this.valor = valor;
        this.vencimento = vencimento;
        this.categoria = categoria;
        this.paga = false;
        contador++;
    }

    // Método abstrato que será sobrescrito nas subclasses
    public abstract String getTipo();

    public static int getContador() {
        return contador;
    }

    public String toString() {
        return descricao + " | " + valor + " | " + vencimento + " | " + categoria + " | " + (paga ? "Paga" : "Em Aberto");
    }
}
