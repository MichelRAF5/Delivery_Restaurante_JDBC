package entities.classes;

import jdbc.ClassConnection;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public final class Cardapio {
    private ArrayList<Produto> cardapioProdutos = new ArrayList<>();

    public ArrayList<Produto> getCardapioProdutos() {
        return cardapioProdutos;
    }

    // Metodo de exibição do cardapio
    public String exibirCardapio() throws SQLException {
        Connection conexao = ClassConnection.getConnection();
        Statement stmt = conexao.createStatement();

        String sql = "select * from cardapio";
        ResultSet rs = stmt.executeQuery(sql);

        cardapioProdutos.clear();
        while (rs.next()) {
            cardapioProdutos.add(new Produto(rs.getString("nome_produto"), rs.getDouble("preco")));
        }

        String cardapio = "";
        int numero = 1;
        for (Produto produto : cardapioProdutos) {
            cardapio += numero + "- Nome: " + produto.getNomeProduto() + " | Preço: " + produto.getPrecoProduto() + "\n";
            numero++;
        }


        return cardapio;
    }
}