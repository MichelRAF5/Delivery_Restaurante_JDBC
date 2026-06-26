package entities.classes;

import jdbc.ClassConnection;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public final class Cliente {
    private String email;
    private String senha;

    public Cliente(String email, String senha) {
        this.email = email;
        this.senha = senha;
    }

    public String getEmail() {
        return email;
    }

    public String getSenha() {
        return senha;
    }

    // Metodo de verificação da existencia de um email cadastrado no db
    public boolean verificarEmail() throws SQLException {
        Connection conexao= ClassConnection.getConnection();
        Statement stmt = conexao.createStatement();

        String sql = "select email from cliente where email = '" + email + "'";
        ResultSet rs = stmt.executeQuery(sql);

        boolean temEmail= false;
        if (rs.next()) {
            temEmail = true;
        }

        stmt.close();
        conexao.close();

        return temEmail;
    }

    // Metodo de cadastro de usuário no db
    public boolean cadastrarUsuario() throws SQLException {
        Connection conexao= ClassConnection.getConnection();
        Statement stmt= conexao.createStatement();

        String sql= "insert into usuarios (email, senha) values ('"+ email +"', '"+ senha +"')";
        ResultSet rs= stmt.executeQuery(sql);

        boolean sucesso= false;
        if (rs.next()) {
            sucesso= true;
        }

        stmt.close();
        conexao.close();

        return sucesso;
    }

    // Metodo de validação do login comparando email e senha no db
    public boolean validarLogin() throws SQLException {
        Connection conexao = ClassConnection.getConnection();
        Statement stmt = conexao.createStatement();

        String sql = "select * from clientes where email='" + email + "' and senha='" + senha + "'";
        ResultSet rs = stmt.executeQuery(sql);

        boolean temCadastro = false;
        if (rs.next()) {
            temCadastro = true;
        }

        stmt.close();
        conexao.close();

        return temCadastro;
    }
}
