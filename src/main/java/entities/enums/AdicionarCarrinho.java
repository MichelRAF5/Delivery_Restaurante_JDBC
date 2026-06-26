package entities.enums;

public enum AdicionarCarrinho {
    PRODUTO_ADICIONADO("Produto adicionado!"),
    PRODUTO_INVALIDO("Produto inválido!");

    private String  retorno;

    AdicionarCarrinho(String retorno) {
        this.retorno = retorno;
    }

    @Override
    public String toString() {
        return retorno;
    }
}
