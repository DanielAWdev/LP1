
package org.example.dao;

import org.example.entity.Bicicleta;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BicicletaDAO {

    //inserir
    public void inserir(Bicicleta bicicleta) throws SQLException {

        String sql = "INSERT INTO bicicleta (marca, marcha, velocidade, tipo, peso) VALUES (?, ?, ?, ?, ?)";

        Connection con = ConexaoDAO.conectarBicicleta();
        if (con == null) throw new SQLException("Erro de conexão.");

        try (con;
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, bicicleta.getMarca());
            stmt.setInt(2, bicicleta.getMarcha());
            stmt.setDouble(3, bicicleta.getVelocidade());
            stmt.setString(4, bicicleta.getTipo());
            stmt.setDouble(5, bicicleta.getPeso());

            stmt.executeUpdate();
        }
    }

    //listar
    public List<Bicicleta> listar() throws SQLException {

        List<Bicicleta> lista = new ArrayList<>();
        String sql = "SELECT * FROM bicicleta";

        Connection con = ConexaoDAO.conectarBicicleta();
        if (con == null) throw new SQLException("Erro de conexão.");

        try (con;
             PreparedStatement stmt = con.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                lista.add(new Bicicleta(
                        rs.getInt("id"),
                        rs.getString("marca"),
                        rs.getInt("marcha"),
                        rs.getDouble("velocidade"),
                        rs.getString("tipo"),
                        rs.getDouble("peso")
                ));
            }
        }

        return lista;
    }

    //atualizar
    public void atualizar(int id, Bicicleta bicicleta) throws SQLException {

        String sql = "UPDATE bicicleta SET marca=?, marcha=?, velocidade=?, tipo=?, peso=? WHERE id=?";

        Connection con = ConexaoDAO.conectarBicicleta();
        if (con == null) throw new SQLException("Erro de conexão.");

        try (con;
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, bicicleta.getMarca());
            stmt.setInt(2, bicicleta.getMarcha());
            stmt.setDouble(3, bicicleta.getVelocidade());
            stmt.setString(4, bicicleta.getTipo());
            stmt.setDouble(5, bicicleta.getPeso());
            stmt.setInt(6, id);

            stmt.executeUpdate();
        }
    }

    //excluir
    public void excluir(int id) throws SQLException {

        String sql = "DELETE FROM bicicleta WHERE id=?";

        Connection con = ConexaoDAO.conectarBicicleta();
        if (con == null) throw new SQLException("Erro de conexão.");

        try (con;
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}
