
package org.example.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import org.example.App;
import org.example.dao.AcessorioDAO;
import org.example.entity.Acessorio;

import java.io.IOException;
import java.sql.SQLException;

public class AcessorioController {

    @FXML private TextField txtNome;
    @FXML private TextField txtMaterial;
    @FXML private TextField txtPreco;
    @FXML private Label lblResultado;

    private final AcessorioDAO dao = new AcessorioDAO();

    @FXML
    public void cadastrarAcessorio() {
        try {
            Acessorio acc = new Acessorio(
                    txtNome.getText(),
                    txtMaterial.getText(),
                    Double.parseDouble(txtPreco.getText())
            );

            dao.inserir(acc);

            lblResultado.setText("Acessório cadastrado com sucesso!");

            txtNome.clear();
            txtMaterial.clear();
            txtPreco.clear();

        } catch (NumberFormatException e) {
            lblResultado.setText("Informe um preço válido.");
        } catch (SQLException e) {
            e.printStackTrace();
            lblResultado.setText("Erro ao salvar acessório.");
        }
    }

    @FXML
    public void voltar() throws IOException {
        App.setRoot("primary");
    }
}
