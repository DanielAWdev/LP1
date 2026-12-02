
package org.example.dao;

import org.example.entity.Ciclista;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CiclistaDAO {

    //inserir
    public void inserir(Ciclista ciclista) throws SQLException {

        String sql = "INSERT INTO ciclista (nome, idade, quilometragemTotal) VALUES (?, ?, ?)";

        Connection con = ConexaoDAO.conectarCiclista();
        if (con == null) throw new SQLException("Erro de conexão.");

        try (con;
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, ciclista.getNome());
            stmt.setInt(2, ciclista.getIdade());
            stmt.setDouble(3, ciclista.getQuilometragemTotal());

            stmt.executeUpdate();
        }
    }

    //listar
    public List<Ciclista> listar() throws SQLException {

        List<Ciclista> lista = new ArrayList<>();
        String sql = "SELECT * FROM ciclista";

        Connection con = ConexaoDAO.conectarCiclista();
        if (con == null) throw new SQLException("Erro de conexão.");

        try (con;
             PreparedStatement stmt = con.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                lista.add(new Ciclista(
                        rs.getInt("id"),
                        rs.getString("nome"),
                        rs.getInt("idade"),
                        rs.getDouble("quilometragemTotal")
                ));
            }
        }

        return lista;
    }

    //atualizar
    public void atualizar(int id, Ciclista ciclista) throws SQLException {

        String sql = "UPDATE ciclista SET nome=?, idade=?, quilometragemTotal=? WHERE id=?";

        Connection con = ConexaoDAO.conectarCiclista();
        if (con == null) throw new SQLException("Erro de conexão.");

        try (con;
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, ciclista.getNome());
            stmt.setInt(2, ciclista.getIdade());
            stmt.setDouble(3, ciclista.getQuilometragemTotal());
            stmt.setInt(4, id);

            stmt.executeUpdate();
        }
    }

    //excluir
    public void excluir(int id) throws SQLException {

        String sql = "DELETE FROM ciclista WHERE id=?";

        Connection con = ConexaoDAO.conectarCiclista();
        if (con == null) throw new SQLException("Erro de conexão.");

        try (con;
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}
