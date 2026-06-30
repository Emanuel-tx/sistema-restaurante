package strategy;

public class PagamentoPix implements FormaPagamento {
    @Override
    public void pagar(double valorTotal) {
        System.out.println("📱 Pagamento via PIX: R$ " + String.format("%.2f", valorTotal));
        System.out.println("   QR Code gerado: 00020126360014BR.GOV.BCB.PIX...");
    }

    @Override
    public String getNome() {
        return "PIX";
    }
}
