import controller.EstoqueController;
import service.EstoqueService;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        EstoqueController service = new EstoqueController();

        String id1 = service.cadastrarProduto("Iphone", 2000);
        String id2 = service.cadastrarProduto("Mouse", 20);
        String id3 = service.cadastrarProduto("Teclado", 500);
        String id4 = service.cadastrarProduto("Monitor 4K", 2400);
        String id5 = service.cadastrarProduto("Notebook", 2000);

        service.registrarEntrada(id1, 1000);
        service.registrarEntrada(id2, 200);
        service.registrarEntrada(id3, 350);
        service.registrarEntrada(id4, 10);
        service.registrarEntrada(id5, 1);

        System.out.println("[Listar] Produtos com estoque abaixo de 20: " + service.listarProdutosComEstoqueBaixo(20));
        System.out.println("[Listar] Produtos com estoque abaixo de 2: " + service.listarProdutosComEstoqueBaixo(2));
        System.out.println("[Listar] Produtos com estoque abaixo de 200: " + service.listarProdutosComEstoqueBaixo(200));
        System.out.println("[Estoque] Total em estoque: R$" + service.calcularValorTotalEmEstoque());
    }
}