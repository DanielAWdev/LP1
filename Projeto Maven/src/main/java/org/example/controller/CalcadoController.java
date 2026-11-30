
package org.example.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import org.example.App;
import org.example.dao.CalcadoDAO;
import org.example.entity.Calcado;

import java.io.IOException;
import java.sql.SQLException;

public class CalcadoController {

    @FXML private TextField txtModelo;
    @FXML private TextField txtNumeracao;
    @FXML private TextField txtPreco;
    @FXML private TextField txtCor;
    @FXML private Label lblResultado;

    private final CalcadoDAO dao = new CalcadoDAO();

    @FXML
    private void cadastrarCalcado() {
        try {
            Calcado calcado = new Calcado(
                    txtModelo.getText(),
                    Integer.parseInt(txtNumeracao.getText()),
                    Double.parseDouble(txtPreco.getText()),
                    txtCor.getText()
            );

            dao.inserir(calcado);

            lblResultado.setText("Calçado cadastrado com sucesso!");

            txtModelo.clear();
            txtNumeracao.clear();
            txtPreco.clear();
            txtCor.clear();

        } catch (NumberFormatException e) {
            lblResultado.setText("Verifique numeração e preço.");
        } catch (SQLException e) {
            e.printStackTrace();
            lblResultado.setText("Erro ao salvar calçado.");
        }
    }

    @FXML
    private void voltar() throws IOException {
        App.setRoot("primary");
    }
}
