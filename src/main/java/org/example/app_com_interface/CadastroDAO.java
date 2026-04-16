package org.example.app_com_interface;

import org.mindrot.jbcrypt.BCrypt;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CadastroDAO {

    public void cadastraUsuario (String nome, String email, String senhaPura) {
        String sql = "INSERT INTO usuarios (nome, email, senha) VALUES (?, ?, ?)";
        String senhaCriptografada = BCrypt.hashpw(senhaPura, BCrypt.gensalt());
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, nome);
            stmt.setString(2, email);
            stmt.setString(3, senhaCriptografada);
            stmt.executeUpdate();
            IO.println("Cadastro realizado com sucesso!");
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao realizar o cadastro!", e);
        }
    }


}
