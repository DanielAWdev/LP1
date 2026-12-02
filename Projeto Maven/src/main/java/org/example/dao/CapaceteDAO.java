
package org.example.dao;

import org.example.entity.Capacete;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CapaceteDAO {

    //inserir
    public void inserir(Capacete capacete) throws SQLException {
        String sql = "INSERT INTO capacete (marca, tamanho, comVisor) VALUES (?, ?, ?)";
        Connection con = ConexaoDAO.conectarCapacete();
        if (con == null) throw new SQLException("Erro de conexão.");
        try (con;
             PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setString(1, capacete.getMarca());
            stmt.setString(2, capacete.getTamanho());
            stmt.setBoolean(3, capacete.isComVisor());
            stmt.executeUpdate();
        }
    }

    //listar
    public List<Capacete> listar() throws SQLException {
        List<Capacete> lista = new ArrayList<>();
        String sql = "SELECT * FROM capacete";
        Connection con = ConexaoDAO.conectarCapacete();
        if (con == null) throw new SQLException("Erro de conexão.");
        try (con;
             PreparedStatement stmt = con.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                lista.add(new Capacete(
                        rs.getInt("id"),
                        rs.getString("marca"),
                        rs.getString("tamanho"),
                        rs.getBoolean("comVisor")
                ));
            }
        }

        return lista;
    }

    //atualizar
    public void atualizar(int id, Capacete capacete) throws SQLException {
        String sql = "UPDATE capacete SET marca=?, tamanho=?, comVisor=? WHERE id=?";
        Connection con = ConexaoDAO.conectarCapacete();
        if (con == null) throw new SQLException("Erro de conexão.");
        try (con;
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, capacete.getMarca());
            stmt.setString(2, capacete.getTamanho());
            stmt.setBoolean(3, capacete.isComVisor());
            stmt.setInt(4, id);

            stmt.executeUpdate();
        }
    }

    //excluir
    public void excluir(int id) throws SQLException {
        String sql = "DELETE FROM capacete WHERE id=?";
        Connection con = ConexaoDAO.conectarCapacete();
        if (con == null) throw new SQLException("Erro de conexão.");
        try (con;
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}
