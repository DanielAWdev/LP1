
package org.example.dao;

import org.example.entity.Cabelo;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CabeloDAO {

    //inserir
    public void inserir(Cabelo cabelo) throws SQLException {

        String sql = "INSERT INTO cabelo (cor, comprimento, estilo, tipo, textura) VALUES (?, ?, ?, ?, ?)";

        Connection con = ConexaoDAO.conectarCabelo();
        if (con == null) throw new SQLException("Erro de conexão.");

        try (con;
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, cabelo.getCor());
            stmt.setDouble(2, cabelo.getComprimento());
            stmt.setString(3, cabelo.getEstilo());
            stmt.setString(4, cabelo.getTipo());
            stmt.setString(5, cabelo.getTextura());

            stmt.executeUpdate();
        }
    }

    //listar
    public List<Cabelo> listar() throws SQLException {

        List<Cabelo> lista = new ArrayList<>();
        String sql = "SELECT * FROM cabelo";

        Connection con = ConexaoDAO.conectarCabelo();
        if (con == null) throw new SQLException("Erro de conexão.");

        try (con;
             PreparedStatement stmt = con.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                lista.add(new Cabelo(
                        rs.getInt("id"),
                        rs.getString("cor"),
                        rs.getDouble("comprimento"),
                        rs.getString("estilo"),
                        rs.getString("tipo"),
                        rs.getString("textura")
                ));
            }
        }

        return lista;
    }

    //atualiza
    public void atualizar(int id, Cabelo cabelo) throws SQLException {

        String sql = "UPDATE cabelo SET cor=?, comprimento=?, estilo=?, tipo=?, textura=? WHERE id=?";

        Connection con = ConexaoDAO.conectarCabelo();
        if (con == null) throw new SQLException("Erro de conexão.");

        try (con;
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, cabelo.getCor());
            stmt.setDouble(2, cabelo.getComprimento());
            stmt.setString(3, cabelo.getEstilo());
            stmt.setString(4, cabelo.getTipo());
            stmt.setString(5, cabelo.getTextura());
            stmt.setInt(6, id);

            stmt.executeUpdate();
        }
    }

    //excluir
    public void excluir(int id) throws SQLException {

        String sql = "DELETE FROM cabelo WHERE id=?";

        Connection con = ConexaoDAO.conectarCabelo();
        if (con == null) throw new SQLException("Erro de conexão.");

        try (con;
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}
