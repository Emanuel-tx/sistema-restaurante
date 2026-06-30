package singleton;

import model.Cliente;
import model.Produto;
import model.Pedido;
import java.util.ArrayList;

public class SistemaRestaurante {
    private static SistemaRestaurante instance;
    private ArrayList<Cliente> clientes;
    private ArrayList<Produto> cardapio;
    private ArrayList<Pedido> pedidos;

    private SistemaRestaurante() {
        this.clientes = new ArrayList<>();
        this.cardapio = new ArrayList<>();
        this.pedidos = new ArrayList<>();
    }

    public static SistemaRestaurante getInstance() {
        if (instance == null) {
            instance = new SistemaRestaurante();
        }
        return instance;
    }



    public ArrayList<Produto> getCardapio() {
        return new ArrayList<>(cardapio);  // Retorna uma cópia para proteger
    }

    public ArrayList<Cliente> getClientes() {
        return new ArrayList<>(clientes);
    }

    public ArrayList<Pedido> getPedidos() {
        return new ArrayList<>(pedidos);
    }

    public ArrayList<Pedido> getPedidosPorCliente(Cliente cliente){
        ArrayList<Pedido> resultado = new ArrayList<>();
        for (Pedido p : pedidos){
            if(p.getCliente().equals(cliente)){
                resultado.add(p);
            }
        }
        return resultado;
    }

    public Produto buscarProduto(String nome) {
        for (Produto p : cardapio) {
            if (p.getNome().equalsIgnoreCase(nome)) {
                return p;
            }
        }
        return null;
    }

    public Cliente buscarCliente(String email) {
        for (Cliente c : clientes) {
            if (c.getEmail().equalsIgnoreCase(email)) {
                return c;
            }
        }
        return null;
    }

    public Pedido buscarPedido(int id) {
        for (Pedido p : pedidos) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    public void adicionarProduto(Produto produto) {
        cardapio.add(produto);
        System.out.println("Produto adicionado: " + produto.getNome());
    }

    public void adicionarCliente(Cliente cliente) {
        clientes.add(cliente);
        System.out.println("Cliente cadastrado: " + cliente.getNome());
    }

    public void adicionarPedido(Pedido pedido) {
        pedidos.add(pedido);
        System.out.println("Pedido #" + pedido.getId() + "cadastrado");
    }

    public void mostrarResumo() {
        System.out.println("RESUMO DO SISTEMA");
        System.out.println("=".repeat(40));
        System.out.println("Clientes cadastrados: " + clientes.size());
        System.out.println("Produtos no cardápio: " + cardapio.size());
        System.out.println("Pedidos realizados: " + pedidos.size());
    }






}
