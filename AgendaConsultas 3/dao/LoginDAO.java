package dao;

import conexao.Conexao;
import java.sql.*;
import javax.swing.JOptionPane;

public class LoginDAO {

    public boolean autenticar(String usuario, String senha) {

        String sql = "SELECT * FROM usuarios WHERE usuario=? AND senha=?";

        try (Connection con = Conexao.conectar();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, usuario);
            stmt.setString(2, senha);

            ResultSet rs = stmt.executeQuery();

            return rs.next();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(null, e.getMessage());
            e.printStackTrace();
        }

        return false;
    }
}
