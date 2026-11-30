
package org.example.controller;

import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import org.example.App;
import org.example.dao.CapaceteDAO;
import org.example.entity.Capacete;

import java.io.IOException;
import java.sql.SQLException;

public class CapaceteController {

    @FXML private TextField txtMarca;
    @FXML private TextField txtTamanho;
    @FXML private CheckBox chkVisor;
    @FXML private Label lblResultado;

    private final CapaceteDAO dao = new CapaceteDAO();

    @FXML
    private void cadastrarCapacete() {
        try {
            Capacete c = new Capacete(
                    txtMarca.getText(),
                    txtTamanho.getText(),
                    chkVisor.isSelected()
            );

            dao.inserir(c);

            lblResultado.setText("Capacete cadastrado com sucesso!");

            txtMarca.clear();
            txtTamanho.clear();
            chkVisor.setSelected(false);

        } catch (SQLException e) {
            e.printStackTrace();
            lblResultado.setText("Erro ao salvar capacete.");
        }
    }

    @FXML
    private void voltar() throws IOException {
        App.setRoot("primary");
    }
}
