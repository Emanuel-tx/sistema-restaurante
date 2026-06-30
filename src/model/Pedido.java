package model;

import observer.Observer;
import strategy.FormaPagamento;

import java.util.ArrayList;

public class Pedido {
    private static int contador = 0;
    private int id;
    private Cliente cliente;
    private ArrayList<ItemPedido> itens;
    private StatusPedido status;
    private double desconto;
    private FormaPagamento formaPagamento;
    private ArrayList<Observer> observers = new ArrayList<>();

    public void addObserver(Observer observer) {
        if (!observers.contains(observer)) {
            observers.add(observer);
        }
    }


    public void setFormaPagamento(FormaPagamento forma) {
        this.formaPagamento = forma;
    }

    public FormaPagamento getFormaPagamento() {
        return formaPagamento;
    }

    public void processarPagamento() {
        if (formaPagamento == null) {
            throw new IllegalStateException("ERRO: Forma de pagamento não definida.");
        }
        formaPagamento.pagar(calcularTotal());
    }

    private Pedido() {
        this.itens = new ArrayList<>();
        this.status = StatusPedido.RECEBIDO;
        this.desconto = 0;
    }

    public static class Builder {
        private Pedido pedido;

        public Builder(Cliente cliente) {
            this.pedido = new Pedido();
            this.pedido.cliente = cliente;
            this.pedido.id = ++contador;
        }

        public Builder adicionarItem(Produto produto, int quantidade) {
            pedido.itens.add(new ItemPedido(produto, quantidade));
            return this;  // Retorna o próprio Builder para encadeamento
        }

        public Builder comDesconto(double percentual) {
            pedido.desconto = percentual;
            return this;
        }

        public Builder comFormaPagamento(FormaPagamento forma) {
            pedido.formaPagamento = forma;
            return this;
        }

        public Pedido build() {
            if (pedido.itens.isEmpty()) {
                throw new IllegalStateException("ERRO: pedido não pode estar vazio.");
            }
            return pedido;
        }
    }

    public void adicionarItem(Produto produto, int quantidade) {
        itens.add(new ItemPedido(produto, quantidade));
    }

    public void removerItem(int indice) {
        if (indice >= 0 && indice < itens.size()) {
            itens.remove(indice);
        }
    }

    public double calcularTotal() {
        double total = 0;
        for (int i = 0; i < itens.size(); i++) {
            total += itens.get(i).calcularSubtotal();
        }

        total = total * (1 - desconto/100);
        return total;
    }

    public void setStatus(StatusPedido novoStatus) {
        StatusPedido antigo = this.status;
        this.status = novoStatus;
        notificarObservers(antigo, novoStatus);
    }

    private void notificarObservers(StatusPedido antigo, StatusPedido novo) {
        for (Observer obs : observers) {
            obs.atualizar(this, antigo, novo);
        }
    }

    public void setDesconto(double desconto) {
        this.desconto = desconto;
    }

    public static int getContador() {
        return contador;
    }

    public int getId() {
        return id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public ArrayList<ItemPedido> getItens() {
        return itens;
    }

    public StatusPedido getStatus() {
        return status;
    }

    public double getDesconto() {
        return desconto;
    }

    @Override
    public String toString() {
        return "model.Pedido{" +
                "id=" + id +
                ", cliente=" + cliente +
                ", itens=" + itens +
                ", status=" + status +
                ", desconto=" + desconto +
                ", formaPagamento=" + (formaPagamento != null ? formaPagamento.getNome() : "Não definida") +
                ", total=R$ " + String.format("%.2f", calcularTotal()) +
                '}';
    }
}
