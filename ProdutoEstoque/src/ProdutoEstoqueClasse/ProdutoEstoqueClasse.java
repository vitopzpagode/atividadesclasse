package ProdutoEstoqueClasse;

public class ProdutoEstoqueClasse {

    String nome;
    double preco;
    int quantidadeEstoque;
    int quantidade; 

    
    public void vender() {
        if (quantidade > quantidadeEstoque) {
            System.out.println("Não há estoque suficiente para vender " + quantidade + " unidades.");
        } else {
            quantidadeEstoque -= quantidade;
            System.out.println("Venda realizada: " + quantidade + " unidades de " + nome);
        }
    }

    
    public void repor() {
        quantidadeEstoque += quantidade;
        System.out.println("Reposto: " + quantidade + " unidades de " + nome);
    }

    
    public void mostrarEstoque() {
        System.out.println("Produto: " + nome);
        System.out.println("Preço: R$ " + preco);
        System.out.println("Quantidade em estoque: " + quantidadeEstoque);
    }
}