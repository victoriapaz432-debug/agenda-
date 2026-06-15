package dao;

import conexao.Conexao;
import model.Consulta;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ConsultaDAO {

    public void salvar(Consulta c) {
        String sql = "INSERT INTO consultas (cliente_id, data_consulta, horario, observacao) VALUES (?, ?, ?, ?)";
        try (Connection con = Conexao.conectar(); PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setInt(1, c.getClienteId());
            stmt.setString(2, c.getDataConsulta());
            stmt.setString(3, c.getHorario());
            stmt.setString(4, c.getObservacao());
            stmt.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }

    public List<Consulta> listar() {
        List<Consulta> lista = new ArrayList<>();
        String sql = "SELECT * FROM consultas";
        try (Connection con = Conexao.conectar(); Statement stmt = con.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new Consulta(rs.getInt("id"), rs.getInt("cliente_id"), rs.getString("data_consulta"), rs.getString("horario"), rs.getString("observacao")));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return lista;
    }
}
