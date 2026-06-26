package entities.enums;

public enum Cadastro {
    LOGIN_INVALIDO("Login inválido!"),
    ENTRANDO_NO_SISTEMA("Entrando no sistema..."),
    REALIZADO("Cadastro realizado com sucesso!"),
    NAO_REALIZADO("Erro ao realizar cadastro!"),
    EXISTENTE("Este cliente ja está cadastrado no sistema");

    private String retorno;

    Cadastro(String descricao) {
        this.retorno = descricao;
    }

    @Override
    public String toString() {
        return retorno;
    }
}
