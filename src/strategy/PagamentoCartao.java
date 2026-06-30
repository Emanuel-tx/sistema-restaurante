package strategy;

public class PagamentoCartao implements FormaPagamento{
    @Override
    public void pagar(double valorTotal) {
        System.out.println("Pagamento com Cartão: R$ " + String.format("%.2f", valorTotal));
        System.out.println("   Autorizando transação...");
    }

    @Override
    public String getNome() {
        return "Cartão de Crédito";
    }
}
