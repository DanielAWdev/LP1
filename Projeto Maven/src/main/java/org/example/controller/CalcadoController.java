package org.example.controller;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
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
    @FXML private TableView<Calcado> tabela;
    @FXML private TableColumn<Calcado, Integer> colId;
    @FXML private TableColumn<Calcado, String> colModelo;
    @FXML private TableColumn<Calcado, Integer> colNumeracao;
    @FXML private TableColumn<Calcado, Double> colPreco;
    @FXML private TableColumn<Calcado, String> colCor;
    private final CalcadoDAO dao = new CalcadoDAO();
    private int idSelecionado = -1;

    @FXML
    private void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colModelo.setCellValueFactory(new PropertyValueFactory<>("modelo"));
        colNumeracao.setCellValueFactory(new PropertyValueFactory<>("numeracao"));
        colPreco.setCellValueFactory(new PropertyValueFactory<>("preco"));
        colCor.setCellValueFactory(new PropertyValueFactory<>("cor"));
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

    private void preencherFormulario(Calcado item) {
        if (item == null) return;
        idSelecionado = item.getId();
        txtModelo.setText(String.valueOf(item.getModelo()));
        txtNumeracao.setText(String.valueOf(item.getNumeracao()));
        txtPreco.setText(String.valueOf(item.getPreco()));
        txtCor.setText(String.valueOf(item.getCor()));
    }

    @FXML
    private void cadastrar() {
        try {
            Calcado item = new Calcado(txtModelo.getText().trim(), Integer.parseInt(txtNumeracao.getText().trim()), Double.parseDouble(txtPreco.getText().trim().replace(",", ".")), txtCor.getText().trim());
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
            dao.atualizar(idSelecionado, new Calcado(txtModelo.getText().trim(), Integer.parseInt(txtNumeracao.getText().trim()), Double.parseDouble(txtPreco.getText().trim().replace(",", ".")), txtCor.getText().trim()));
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
                txtModelo.clear();
        txtNumeracao.clear();
        txtPreco.clear();
        txtCor.clear();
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
