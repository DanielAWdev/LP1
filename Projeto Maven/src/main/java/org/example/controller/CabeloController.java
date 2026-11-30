
package org.example.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import org.example.App;
import org.example.dao.CabeloDAO;
import org.example.entity.Cabelo;

import java.io.IOException;
import java.sql.SQLException;

public class CabeloController {

    @FXML private TextField txtCor;
    @FXML private TextField txtComprimento;
    @FXML private TextField txtEstilo;
    @FXML private TextField txtTipo;
    @FXML private TextField txtTextura;
    @FXML private Label lblResultado;

    private final CabeloDAO dao = new CabeloDAO();

    @FXML
    private void cadastrarCabelo() {
        try {
            Cabelo c = new Cabelo(
                    txtCor.getText(),
                    Double.parseDouble(txtComprimento.getText()),
                    txtEstilo.getText(),
                    txtTipo.getText(),
                    txtTextura.getText()
            );

            dao.inserir(c);

            lblResultado.setText("Cabelo cadastrado com sucesso!");

            txtCor.clear();
            txtComprimento.clear();
            txtEstilo.clear();
            txtTipo.clear();
            txtTextura.clear();

        } catch (NumberFormatException e) {
            lblResultado.setText("Informe um comprimento válido.");
        } catch (SQLException e) {
            e.printStackTrace();
            lblResultado.setText("Erro ao salvar cabelo.");
        }
    }

    @FXML
    private void voltar() throws IOException {
        App.setRoot("primary");
    }
}
