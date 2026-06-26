package entities.enums;

public enum Pagamento {
    PAGAMENTO_NAO_AUTORIZADO("O pagamento não foi autorizado!"),
    PAGAMENTO_AUTORIZADO("O pagamento foi autorizado!"),
    PEDIDO_REALIZADO("O pedido foi realizado!");

    private String retorno;

    private Pagamento(String retorno) {
        this.retorno = retorno;
    }

    @Override
    public String toString() {
        return retorno;
    }
}
