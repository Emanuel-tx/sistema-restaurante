package model;

import observer.Observer;

public class Cliente implements Observer {
    private String nome;
    private String email;
    private String cpf;

    public void atualizar(Pedido pedido, StatusPedido statusAntigo, StatusPedido statusNovo) {
        System.out.println("\n NOTIFICAÇÃO para " + nome + ":");
        System.out.println("   Pedido #" + pedido.getId() + " mudou de " +
                statusAntigo + " para " + statusNovo);
    }

    public Cliente() {
    }

    public Cliente(String nome, String email, String cpf) {
        this.nome = nome;
        this.email = email;
        this.cpf = cpf;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    @Override
    public String toString() {
        return "model.Cliente{" +
                "nome='" + nome + '\'' +
                ", email='" + email + '\'' +
                ", cpf='" + cpf + '\'' +
                '}';
    }
}
