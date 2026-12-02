
package org.example.dao;

import org.example.entity.Calcado;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CalcadoDAO {

    //inserir
    public void inserir(Calcado calcado) throws SQLException {

        String sql = "INSERT INTO calcado (modelo, numeracao, preco, cor) VALUES (?, ?, ?, ?)";

        Connection con = ConexaoDAO.conectarCalcado();
        if (con == null) throw new SQLException("Erro de conexão.");

        try (con;
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, calcado.getModelo());
            stmt.setInt(2, calcado.getNumeracao());
            stmt.setDouble(3, calcado.getPreco());
            stmt.setString(4, calcado.getCor());

            stmt.executeUpdate();
        }
    }

    //listar
    public List<Calcado> listar() throws SQLException {

        List<Calcado> lista = new ArrayList<>();
        String sql = "SELECT * FROM calcado";

        Connection con = ConexaoDAO.conectarCalcado();
        if (con == null) throw new SQLException("Erro de conexão.");

        try (con;
             PreparedStatement stmt = con.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                lista.add(new Calcado(
                        rs.getInt("id"),
                        rs.getString("modelo"),
                        rs.getInt("numeracao"),
                        rs.getDouble("preco"),
                        rs.getString("cor")
                ));
            }
        }

        return lista;
    }

    //atualizar
    public void atualizar(int id, Calcado calcado) throws SQLException {

        String sql = "UPDATE calcado SET modelo=?, numeracao=?, preco=?, cor=? WHERE id=?";

        Connection con = ConexaoDAO.conectarCalcado();
        if (con == null) throw new SQLException("Erro de conexão.");

        try (con;
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, calcado.getModelo());
            stmt.setInt(2, calcado.getNumeracao());
            stmt.setDouble(3, calcado.getPreco());
            stmt.setString(4, calcado.getCor());
            stmt.setInt(5, id);

            stmt.executeUpdate();
        }
    }

    //exluir
    public void excluir(int id) throws SQLException {

        String sql = "DELETE FROM calcado WHERE id=?";

        Connection con = ConexaoDAO.conectarCalcado();
        if (con == null) throw new SQLException("Erro de conexão.");

        try (con;
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}
