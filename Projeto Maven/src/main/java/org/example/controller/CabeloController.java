package org.example.controller;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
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
    @FXML private TableView<Cabelo> tabela;
    @FXML private TableColumn<Cabelo, Integer> colId;
    @FXML private TableColumn<Cabelo, String> colCor;
    @FXML private TableColumn<Cabelo, Double> colComprimento;
    @FXML private TableColumn<Cabelo, String> colEstilo;
    @FXML private TableColumn<Cabelo, String> colTipo;
    @FXML private TableColumn<Cabelo, String> colTextura;
    private final CabeloDAO dao = new CabeloDAO();
    private int idSelecionado = -1;

    @FXML
    private void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colCor.setCellValueFactory(new PropertyValueFactory<>("cor"));
        colComprimento.setCellValueFactory(new PropertyValueFactory<>("comprimento"));
        colEstilo.setCellValueFactory(new PropertyValueFactory<>("estilo"));
        colTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));
        colTextura.setCellValueFactory(new PropertyValueFactory<>("textura"));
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

    private void preencherFormulario(Cabelo item) {
        if (item == null) return;
        idSelecionado = item.getId();
        txtCor.setText(String.valueOf(item.getCor()));
        txtComprimento.setText(String.valueOf(item.getComprimento()));
        txtEstilo.setText(String.valueOf(item.getEstilo()));
        txtTipo.setText(String.valueOf(item.getTipo()));
        txtTextura.setText(String.valueOf(item.getTextura()));
    }

    @FXML
    private void cadastrar() {
        try {
            Cabelo item = new Cabelo(txtCor.getText().trim(), Double.parseDouble(txtComprimento.getText().trim().replace(",", ".")), txtEstilo.getText().trim(), txtTipo.getText().trim(), txtTextura.getText().trim());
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
            dao.atualizar(idSelecionado, new Cabelo(txtCor.getText().trim(), Double.parseDouble(txtComprimento.getText().trim().replace(",", ".")), txtEstilo.getText().trim(), txtTipo.getText().trim(), txtTextura.getText().trim()));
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
                txtCor.clear();
        txtComprimento.clear();
        txtEstilo.clear();
        txtTipo.clear();
        txtTextura.clear();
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
