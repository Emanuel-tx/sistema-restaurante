package strategy;

public interface FormaPagamento {
    void pagar(double valorTotal);
    String getNome();
}
