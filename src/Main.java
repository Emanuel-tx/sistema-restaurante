
import model.Cliente;
import model.Produto;
import view.Menu;
import singleton.SistemaRestaurante;

void main() {
    SistemaRestaurante sistema = SistemaRestaurante.getInstance();
    Produto p1 = new Produto("hamburger", "", 10.05);
    Produto p2 = new Produto("refrigerante cola", "", 4.50);
    Produto p3 = new Produto("batata frita média", "", 7.50);
    Produto p4 = new Produto("anéis de cebola médio", "", 3.50);
    Cliente c1 = new Cliente("João Silva", "teste@email.com", "03253123521");
    sistema.adicionarProduto(p1);
    sistema.adicionarProduto(p2);
    sistema.adicionarProduto(p3);
    sistema.adicionarProduto(p4);
    sistema.adicionarCliente(c1);



    Menu menu = new Menu();
    menu.exibirMenu();
}