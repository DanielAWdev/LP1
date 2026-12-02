package org.example.controller;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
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
    @FXML private TableView<Bicicleta> tabela;
    @FXML private TableColumn<Bicicleta, Integer> colId;
    @FXML private TableColumn<Bicicleta, String> colMarca;
    @FXML private TableColumn<Bicicleta, Integer> colMarcha;
    @FXML private TableColumn<Bicicleta, Double> colVelocidade;
    @FXML private TableColumn<Bicicleta, String> colTipo;
    @FXML private TableColumn<Bicicleta, Double> colPeso;
    private final BicicletaDAO dao = new BicicletaDAO();
    private int idSelecionado = -1;

    @FXML
    private void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colMarca.setCellValueFactory(new PropertyValueFactory<>("marca"));
        colMarcha.setCellValueFactory(new PropertyValueFactory<>("marcha"));
        colVelocidade.setCellValueFactory(new PropertyValueFactory<>("velocidade"));
        colTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));
        colPeso.setCellValueFactory(new PropertyValueFactory<>("peso"));
        tabela.getSelectionModel().selectedItemProperty().addListener(
                (obs, antigo, selecionado) -> preencherFormulario(selecionado));
        atualizarTabela();
    }

    private void atualizarTabela() {
        try {
            tabela.setItems(FXCollections.observableArrayList(dao.listar()));
            lblResultado.setText("Registros carregados: " + tabela.getItems().size());
        } catch (SQLException e) {
            lblResultado.setText("Erro ao carregar: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void preencherFormulario(Bicicleta item) {
        if (item == null) return;
        idSelecionado = item.getId();
        txtMarca.setText(String.valueOf(item.getMarca()));
        txtMarcha.setText(String.valueOf(item.getMarcha()));
        txtVelocidade.setText(String.valueOf(item.getVelocidade()));
        txtTipo.setText(String.valueOf(item.getTipo()));
        txtPeso.setText(String.valueOf(item.getPeso()));
    }

    @FXML
    private void cadastrar() {
        try {
            Bicicleta item = new Bicicleta(txtMarca.getText().trim(), Integer.parseInt(txtMarcha.getText().trim()), Double.parseDouble(txtVelocidade.getText().trim().replace(",", ".")), txtTipo.getText().trim(), Double.parseDouble(txtPeso.getText().trim().replace(",", ".")));
            dao.inserir(item);
            limpar();
            atualizarTabela();
            lblResultado.setText("Cadastro realizado com sucesso!");
        } catch (NumberFormatException e) {
            lblResultado.setText("Confira os campos numéricos.");
        } catch (SQLException e) {
            lblResultado.setText("Erro ao cadastrar: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @FXML
    private void editar() {
        if (idSelecionado < 0) {
            lblResultado.setText("Selecione um registro na tabela.");
            return;
        }
        try {
            dao.atualizar(idSelecionado, new Bicicleta(txtMarca.getText().trim(), Integer.parseInt(txtMarcha.getText().trim()), Double.parseDouble(txtVelocidade.getText().trim().replace(",", ".")), txtTipo.getText().trim(), Double.parseDouble(txtPeso.getText().trim().replace(",", "."))));
            limpar();
            atualizarTabela();
            lblResultado.setText("Registro atualizado!");
        } catch (NumberFormatException e) {
            lblResultado.setText("Confira os campos numéricos.");
        } catch (SQLException e) {
            lblResultado.setText("Erro ao atualizar: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @FXML
    private void excluir() {
        if (idSelecionado < 0) {
            lblResultado.setText("Selecione um registro na tabela.");
            return;
        }
        try {
            dao.excluir(idSelecionado);
            limpar();
            atualizarTabela();
            lblResultado.setText("Registro excluído!");
        } catch (SQLException e) {
            lblResultado.setText("Erro ao excluir: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @FXML
    private void limpar() {
                txtMarca.clear();
        txtMarcha.clear();
        txtVelocidade.clear();
        txtTipo.clear();
        txtPeso.clear();
        idSelecionado = -1;
        tabela.getSelectionModel().clearSelection();
    }

    @FXML
    private void atualizar() {
        atualizarTabela();
    }

    @FXML
    private void voltar() throws IOException {
        App.setRoot("primary");
    }
}
