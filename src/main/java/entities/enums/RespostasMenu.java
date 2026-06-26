package entities.enums;

public enum RespostasMenu {
    ABRINDO_CARDAPIO("Abrindo o cardapio..."),
    ABRINDO_CARRINHO("Abrindo o carrinho..."),
    SAINDO("Saindo..."),
    RESPOSTA_INVALIDA("Resposta inválida!");

    private String retorno;

    RespostasMenu(String retorno) {
        this.retorno = retorno;
    }

    @Override
    public String toString() {
        return retorno;
    }
}
