package entities.classes;

import java.util.Random;

public final class Pedido {
    private String numCartao;

    public Pedido(String numCartao) {
        this.numCartao= numCartao;
    }

    // Verifica se o número do cartão tem 16 caracteres
    public boolean verificarCartao() {
        if (numCartao.length() == 16) {
            return true;
        }
        else
            return false;
    }

    // Gera um número aleatório para o pedido
    public int gerarNumeroPedido() {
        Random rand = new Random();
        return rand.nextInt(1000000);
    }
}