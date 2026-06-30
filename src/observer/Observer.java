package observer;
import model.StatusPedido;
public interface Observer {
    void atualizar(model.Pedido pedido, StatusPedido statusAntigo, StatusPedido statusNovo);
}