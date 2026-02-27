package ProdutoEstoque;

public class ProdutoEstoque {

    public static void main(String[] args) {

        Produto p1 = new Produto();

        p1.nome = "Caneta";
        p1.preco = 2.50;
        p1.quantidadeEstoque = 10;

        
        p1.quantidade = 3;
        p1.vender();

        
        p1.quantidade = 20;
        p1.vender();

        
        p1.quantidade = 5;
        p1.repor();

        
        p1.mostrarEstoque();
    }
}