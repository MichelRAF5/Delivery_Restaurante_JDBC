package entities.classes;

import java.util.ArrayList;

public final class Carrinho {
    private ArrayList<Produto> produtosAdicionados = new ArrayList<>();
    private int indiceAtual;
    private Cardapio cardapio;

    public void setCardapio(Cardapio cardapio) {
        this.cardapio = cardapio;
    }

    public void setIndiceAtual(int indiceAtual) {
        this.indiceAtual = indiceAtual;
    }

    // Metodo que verifica se o indice do produto escolhido existe
    public boolean verificarIndice() {
        if (indiceAtual <= cardapio.getCardapioProdutos().size() && indiceAtual > 0) {
            return true;
        } else
            return false;
    }

    // Metodo de adição de indices ao carrinho
    public boolean adicionarProduto() {
        if (verificarIndice()) {
            produtosAdicionados.add(cardapio.getCardapioProdutos().get(indiceAtual - 1));
            return true;
        } else
            return false;

    }

    // Exibição dos produtos adicionados ao carrinho
    public String exibirCarrinho() {
        String carrinho = "";

        if (produtosAdicionados.isEmpty()) {
            carrinho += "Carrinho vazio!\n";
        } else {
            for (Produto comida : produtosAdicionados) {
                carrinho += "Nome: " + comida.getNomeProduto() + " Preço: " + String.format("Valor: R$ %.2f%n", comida.getPrecoProduto());
            }
        }

        return carrinho;
    }

    // Calculo de preço total do carrinho
    public double calcularPreco() {
        double preco = 0;

        for (Produto produto : produtosAdicionados) {
            preco += produto.getPrecoProduto();
        }

        if (preco > 0 && preco < 50) {
            preco += 8.0;
        }

        return preco;
    }
}
