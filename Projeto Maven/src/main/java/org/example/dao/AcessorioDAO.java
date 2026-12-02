
package org.example.dao;

import org.example.entity.Acessorio;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AcessorioDAO {

    //inserir
    public void inserir(Acessorio acessorio) throws SQLException {

        String sql = "INSERT INTO acessorio (nome, material, preco) VALUES (?, ?, ?)";

        Connection con = ConexaoDAO.conectarAcessorio();
        if (con == null) throw new SQLException("Erro de conexão.");

        try (con;
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, acessorio.getNome());
            stmt.setString(2, acessorio.getMaterial());
            stmt.setDouble(3, acessorio.getPreco());

            stmt.executeUpdate();
        }
    }

    //listar
    public List<Acessorio> listar() throws SQLException {

        List<Acessorio> lista = new ArrayList<>();
        String sql = "SELECT * FROM acessorio";

        Connection con = ConexaoDAO.conectarAcessorio();
        if (con == null) throw new SQLException("Erro de conexão.");

        try (con;
             PreparedStatement stmt = con.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                lista.add(new Acessorio(
                        rs.getInt("id"),
                       rs.getString("nome"),
                        rs.getString("material"),
                        rs.getDouble("preco")
                ));
            }
        }

        return lista;
    }

    //atualizar
    public void atualizar(int id, Acessorio acessorio) throws SQLException {

        String sql = "UPDATE acessorio SET nome=?, material=?, preco=? WHERE id=?";

        Connection con = ConexaoDAO.conectarAcessorio();
        if (con == null) throw new SQLException("Erro de conexão.");

        try (con;
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, acessorio.getNome());
            stmt.setString(2, acessorio.getMaterial());
            stmt.setDouble(3, acessorio.getPreco());
            stmt.setInt(4, id);

            stmt.executeUpdate();
        }
    }

    //excluir
    public void excluir(int id) throws SQLException {

        String sql = "DELETE FROM acessorio WHERE id=?";

        Connection con = ConexaoDAO.conectarAcessorio();
        if (con == null) throw new SQLException("Erro de conexão.");

        try (con;
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}
