package factory;

import model.Pedido;

import java.util.ArrayList;

public interface Relatorio {
    void gerar(ArrayList<Pedido> pedidos);
}
