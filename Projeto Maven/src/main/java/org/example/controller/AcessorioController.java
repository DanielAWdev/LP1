package org.example.controller;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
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
    @FXML private TableView<Acessorio> tabela;
    @FXML private TableColumn<Acessorio, Integer> colId;
    @FXML private TableColumn<Acessorio, String> colNome;
    @FXML private TableColumn<Acessorio, String> colMaterial;
    @FXML private TableColumn<Acessorio, Double> colPreco;
    private final AcessorioDAO dao = new AcessorioDAO();
    private int idSelecionado = -1;

    @FXML
    private void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        colMaterial.setCellValueFactory(new PropertyValueFactory<>("material"));
        colPreco.setCellValueFactory(new PropertyValueFactory<>("preco"));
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

    private void preencherFormulario(Acessorio item) {
        if (item == null) return;
        idSelecionado = item.getId();
        txtNome.setText(String.valueOf(item.getNome()));
        txtMaterial.setText(String.valueOf(item.getMaterial()));
        txtPreco.setText(String.valueOf(item.getPreco()));
    }

    @FXML
    private void cadastrar() {
        try {
            Acessorio item = new Acessorio(txtNome.getText().trim(), txtMaterial.getText().trim(), Double.parseDouble(txtPreco.getText().trim().replace(",", ".")));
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
            dao.atualizar(idSelecionado, new Acessorio(txtNome.getText().trim(), txtMaterial.getText().trim(), Double.parseDouble(txtPreco.getText().trim().replace(",", "."))));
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
                txtNome.clear();
        txtMaterial.clear();
        txtPreco.clear();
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
