package org.example.controller;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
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
    @FXML private TableView<Ciclista> tabela;
    @FXML private TableColumn<Ciclista, Integer> colId;
    @FXML private TableColumn<Ciclista, String> colNome;
    @FXML private TableColumn<Ciclista, Integer> colIdade;
    @FXML private TableColumn<Ciclista, Double> colQuilometragemTotal;
    private final CiclistaDAO dao = new CiclistaDAO();
    private int idSelecionado = -1;

    @FXML
    private void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        colIdade.setCellValueFactory(new PropertyValueFactory<>("idade"));
        colQuilometragemTotal.setCellValueFactory(new PropertyValueFactory<>("quilometragemTotal"));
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

    private void preencherFormulario(Ciclista item) {
        if (item == null) return;
        idSelecionado = item.getId();
        txtNome.setText(String.valueOf(item.getNome()));
        txtIdade.setText(String.valueOf(item.getIdade()));
        txtQuilometragem.setText(String.valueOf(item.getQuilometragemTotal()));
    }

    @FXML
    private void cadastrar() {
        try {
            Ciclista item = new Ciclista(txtNome.getText().trim(), Integer.parseInt(txtIdade.getText().trim()), Double.parseDouble(txtQuilometragem.getText().trim().replace(",", ".")));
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
            dao.atualizar(idSelecionado, new Ciclista(txtNome.getText().trim(), Integer.parseInt(txtIdade.getText().trim()), Double.parseDouble(txtQuilometragem.getText().trim().replace(",", "."))));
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
        txtIdade.clear();
        txtQuilometragem.clear();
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
