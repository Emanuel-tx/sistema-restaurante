package factory;
import model.Pedido;
import java.util.ArrayList;

public class RelatorioSimples implements Relatorio {
    @Override
    public void gerar(ArrayList<Pedido> pedidos) {
        System.out.println("\n RELATÓRIO DE PEDIDOS");
        System.out.println("=".repeat(40));
        for (Pedido p : pedidos) {
            System.out.println(p);
        }
        System.out.println("=".repeat(40));
    }
}
