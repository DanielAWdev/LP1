
package org.example.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import org.example.App;
import org.example.dao.CiclistaDAO;
import org.example.entity.Ciclista;

import java.io.IOException;
import java.sql.SQLException;

public class CiclistaController {

    @FXML private TextField txtNome;
    @FXML private TextField txtIdade;
    @FXML private TextField txtQuilometragem;
    @FXML private Label lblResultado;

    private final CiclistaDAO dao = new CiclistaDAO();

    @FXML
    private void cadastrarCiclista() {
        try {
            Ciclista c = new Ciclista(
                    txtNome.getText(),
                    Integer.parseInt(txtIdade.getText()),
                    Double.parseDouble(txtQuilometragem.getText())
            );

            dao.inserir(c);

            lblResultado.setText("Ciclista cadastrado com sucesso!");

            txtNome.clear();
            txtIdade.clear();
            txtQuilometragem.clear();

        } catch (NumberFormatException e) {
            lblResultado.setText("Informe idade e quilometragem válidas.");
        } catch (SQLException e) {
            e.printStackTrace();
            lblResultado.setText("Erro ao salvar ciclista.");
        }
    }

    @FXML
    private void voltar() throws IOException {
        App.setRoot("primary");
    }
}
