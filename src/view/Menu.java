package view;

import factory.Relatorio;
import factory.RelatorioFactory;
import model.*;
import strategy.*;
import singleton.SistemaRestaurante;
import java.util.ArrayList;
public class Menu {
    private SistemaRestaurante sistema = SistemaRestaurante.getInstance();

    public Menu() {
    }

    public void exibirMenu(){
        int opcao = 0;

        do{
            System.out.println("SISTEMA DE RESTAURANTE");
            System.out.println("1. Cadastrar produto");
            System.out.println("2. Cadastrar cliente");
            System.out.println("3. Fazer pedido");
            System.out.println("4. Atualizar status");
            System.out.println("5. Ver cardápio");
            System.out.println("6. Ver relatório");
            System.out.println("7. Processar pagamento");
            System.out.println("8. Status do sistema");
            System.out.println("0. Sair");
            opcao = Integer.parseInt(IO.readln("Digite a opção desejada: "));

            switch (opcao) {
                case 1:
                    cadastrarProduto();
                    break;
                case 2:
                    cadastrarCliente();
                    break;
                case 3:
                    fazerPedido();
                    break;
                case 4:
                    atualizarStatus();
                    break;
                case 5:
                    verCardapio();
                    break;
                case 6:
                    verRelatorio();
                    break;
                case 7:
                    processarPagamento();
                    break;
                case 8:
                    sistema.mostrarResumo();
                    break;
                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("ERRO: Opção inválida");
            }
        }while(opcao != 0);

    }

    private void cadastrarProduto(){
         String nome = IO.readln("Digite o nome do produto:");
         String descricao = IO.readln("Digite a descrição do produto:");
         Double preco = Double.parseDouble(IO.readln("Digite o preço do produto:"));
         Produto produto = new Produto(nome, descricao, preco);
         sistema.adicionarProduto(produto);
    }

    private void cadastrarCliente(){
        String nome = IO.readln("Digite o nome do cliente:");
        String email = IO.readln("Digite o email do cliente:");
        String cpf = IO.readln("Digite o CPF do cliente:");
        Cliente cliente = new Cliente(nome, email, cpf);
        sistema.adicionarCliente(cliente);
    }

    private void fazerPedido() {
        ArrayList<Cliente> clientes = sistema.getClientes();
        if (clientes.isEmpty()) {
            System.out.println("ERRO: Nenhum cliente cadastrado");
            return;
        }

        System.out.println("=== CLIENTES ===");
        for (int i = 0; i < clientes.size(); i++) {
            System.out.println((i) + ". " + clientes.get(i).toString());
        }

        int idxCliente = Integer.parseInt(IO.readln("Escolha o cliente: "));

        if (idxCliente < 0 || idxCliente >= clientes.size()) {
            System.out.println("ERRO: Cliente inválido");
            return;
        }
        Cliente cliente = clientes.get(idxCliente);

        Pedido.Builder builder = new Pedido.Builder(cliente);

        while (true) {
            ArrayList<Produto> cardapio = sistema.getCardapio();
            if (cardapio.isEmpty()) {
                System.out.println("ERRO: Cardápio vazio");
                return;
            }

            System.out.println("=== CARDÁPIO ===");
            for (int i = 0; i < cardapio.size(); i++) {
                System.out.println((i) + ". " + cardapio.get(i));
            }

            int idxProduto = Integer.parseInt(IO.readln("Escolha o produto (-1 para finalizar): "));

            if (idxProduto < 0) break;
            if (idxProduto >= cardapio.size()) {
                System.out.println("ERRO: Produto inválido");
                continue;
            }

            int quantidade = Integer.parseInt(IO.readln("Quantidade: "));

            builder.adicionarItem(cardapio.get(idxProduto), quantidade);
            System.out.println("Item adicionado");
        }

        System.out.println("=== FORMAS DE PAGAMENTO ===");
        System.out.println("1. Cartão");
        System.out.println("2. PIX");
        int opcaoPagamento = Integer.parseInt(IO.readln("Escolha: "));

        FormaPagamento pagamento = switch (opcaoPagamento) {
            case 1 -> new PagamentoCartao();
            case 2 -> new PagamentoPix();
            default -> {
                System.out.println("ERRO: Opção inválida! Usando PIX");
                yield new PagamentoPix();
            }
        };
        builder.comFormaPagamento(pagamento);

        double desconto = Double.parseDouble(IO.readln("Aplicar desconto? (0-100): "));
        if (desconto >= 0 && desconto <= 100) {
            builder.comDesconto(desconto);
        }

        Pedido pedido = builder.build();
        pedido.addObserver(cliente);
        sistema.adicionarPedido(pedido);

        System.out.println("Pedido #" + pedido.getId() + " criado com sucesso");
        System.out.println("Total: R$ " + String.format("%.2f", pedido.calcularTotal()));
    }

    private void processarPagamento() {
        System.out.println("PROCESSAR PAGAMENTO");
        System.out.println("=".repeat(40));

        ArrayList<Cliente> clientes = sistema.getClientes();
        if (clientes.isEmpty()) {
            System.out.println("ERRO: Nenhum cliente cadastrado");
            return;
        }

        System.out.println("CLIENTES:");
        for (int i = 0; i < clientes.size(); i++) {
            Cliente c = clientes.get(i);
            System.out.println((i + 1) + ". " + c.getNome() + " (" + c.getEmail() + ")");
        }

        System.out.print("Selecione o cliente (1-" + clientes.size() + "): ");
        int idxCliente;
        try {
            idxCliente = Integer.parseInt(IO.readln()) - 1;
        } catch (NumberFormatException e) {
            System.out.println("ERRO: Entrada inválida! Digite um número");
            return;
        }

        if (idxCliente < 0 || idxCliente >= clientes.size()) {
            System.out.println("ERRO: Cliente inválido");
            return;
        }

        Cliente clienteSelecionado = clientes.get(idxCliente);
        System.out.println("Cliente selecionado: " + clienteSelecionado.getNome());

        ArrayList<Pedido> pedidosCliente = sistema.getPedidosPorCliente(clienteSelecionado);

        if (pedidosCliente.isEmpty()) {
            System.out.println("ERRO: Este cliente não possui pedidos!");
            return;
        }

        System.out.println("PEDIDOS DE " + clienteSelecionado.getNome().toUpperCase() + ":");
        System.out.println("=".repeat(40));
        for (int i = 0; i < pedidosCliente.size(); i++) {
            Pedido p = pedidosCliente.get(i);
            System.out.println((i + 1) + ". Pedido #" + p.getId() +
                    " | Status: " + p.getStatus() +
                    " | Total: R$ " + String.format("%.2f", p.calcularTotal()));

            System.out.println("   Itens:");
            for (ItemPedido item : p.getItens()) {
                System.out.println("     - " + item);
            }
            System.out.println();
        }

        System.out.print("Selecione o pedido para processar pagamento (1-" + pedidosCliente.size() + "): ");
        int idxPedido;
        try {
            idxPedido = Integer.parseInt(IO.readln()) - 1;
        } catch (NumberFormatException e) {
            System.out.println("ERRO: Entrada inválida! Digite um número");
            return;
        }

        if (idxPedido < 0 || idxPedido >= pedidosCliente.size()) {
            System.out.println("ERRO: Pedido inválido");
            return;
        }

        Pedido pedidoSelecionado = pedidosCliente.get(idxPedido);

        if (pedidoSelecionado.getStatus() == StatusPedido.ENTREGUE ||
                pedidoSelecionado.getStatus() == StatusPedido.CANCELADO) {
            System.out.println("ERRO: Pedido #" + pedidoSelecionado.getId() +
                    " está " + pedidoSelecionado.getStatus() +
                    " e não pode ser pago!");
            return;
        }

        if (pedidoSelecionado.getFormaPagamento() == null) {
            System.out.println("ERRO: Pedido #" + pedidoSelecionado.getId() +
                    " não possui forma de pagamento definida!");
            System.out.println("Defina a forma de pagamento antes de processar.");
            return;
        }

        System.out.println("PROCESSANDO PAGAMENTO...");
        System.out.println("=".repeat(40));
        System.out.println("Cliente: " + clienteSelecionado.getNome());
        System.out.println("Pedido #" + pedidoSelecionado.getId());
        System.out.println("Forma de pagamento: " + pedidoSelecionado.getFormaPagamento().getNome());
        System.out.println("Valor total: R$ " + String.format("%.2f", pedidoSelecionado.calcularTotal()));
        System.out.println("Status atual: " + pedidoSelecionado.getStatus());
        System.out.println("-".repeat(40));

        pedidoSelecionado.processarPagamento();

        if (pedidoSelecionado.getStatus() != StatusPedido.CANCELADO) {
            pedidoSelecionado.setStatus(StatusPedido.CONFIRMADO);
            System.out.println("Pagamento processado com sucesso!");
            System.out.println("Notificação enviada para o cliente.");
        }

        System.out.println("=".repeat(40));
    }

    private void atualizarStatus() {
        ArrayList<Pedido> pedidos = sistema.getPedidos();
        if (pedidos.isEmpty()) {
            System.out.println("ERRO: Nenhum pedido encontrado");
            return;
        }

        System.out.println("=== PEDIDOS ===");
        for (Pedido p : pedidos) {
            System.out.println(p);
        }

        int id = Integer.parseInt(IO.readln("ID do pedido: "));

        Pedido pedido = sistema.buscarPedido(id);
        if (pedido == null) {
            System.out.println("ERRO: Pedido não encontrado!");
            return;
        }

        System.out.println("=== STATUS ===");
        StatusPedido[] statuses = StatusPedido.values();
        for (int i = 0; i < statuses.length; i++) {
            System.out.println((i) + ". " + statuses[i]);
        }

        int idxStatus = Integer.parseInt(IO.readln("Escolha o novo status: "));

        if (idxStatus < 0 || idxStatus >= statuses.length) {
            System.out.println("ERRO: Status inválido");
            return;
        }

        pedido.setStatus(statuses[idxStatus]);
        System.out.println("Status atualizado!");
    }

    private void verCardapio() {
        ArrayList<Produto> cardapio = sistema.getCardapio();
        if (cardapio.isEmpty()) {
            System.out.println("ERRO: Cardápio vazio");
            return;
        }

        System.out.println("CARDÁPIO");
        System.out.println("=".repeat(40));
        for (Produto p : cardapio) {
            System.out.println(p);
        }
        System.out.println("=".repeat(40));
    }

    private void verRelatorio() {
        System.out.println("GERAR RELATÓRIO");
        System.out.println("=".repeat(40));

        ArrayList<Pedido> pedidos = sistema.getPedidos();
        if (pedidos.isEmpty()) {
            System.out.println("ERRO: Nenhum pedido realizado para gerar relatório");
            return;
        }

        Relatorio relatorio = RelatorioFactory.criarRelatorio("simples");

        System.out.println("Gerando relatório...");
        relatorio.gerar(pedidos);
    }
}


