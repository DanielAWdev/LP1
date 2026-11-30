
package org.example.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import org.example.App;
import org.example.dao.BicicletaDAO;
import org.example.entity.Bicicleta;

import java.io.IOException;
import java.sql.SQLException;

public class BicicletaController {

    @FXML private TextField txtMarca;
    @FXML private TextField txtMarcha;
    @FXML private TextField txtVelocidade;
    @FXML private TextField txtTipo;
    @FXML private TextField txtPeso;
    @FXML private Label lblResultado;

    private final BicicletaDAO dao = new BicicletaDAO();

    @FXML
    private void cadastrarBicicleta() {

        try {
            Bicicleta b = new Bicicleta(
                    txtMarca.getText(),
                    Integer.parseInt(txtMarcha.getText()),
                    Double.parseDouble(txtVelocidade.getText()),
                    txtTipo.getText(),
                    Double.parseDouble(txtPeso.getText())
            );

            dao.inserir(b);

            lblResultado.setText(
                    "Bicicleta cadastrada com sucesso!"
            );

        } catch (NumberFormatException e) {

            lblResultado.setText("Verifique os valores numéricos.");

        } catch (SQLException e) {

            e.printStackTrace();
            lblResultado.setText("Erro ao salvar no banco.");
        }
    }

    @FXML
    private void voltar() throws IOException {
        App.setRoot("primary");
    }
}
