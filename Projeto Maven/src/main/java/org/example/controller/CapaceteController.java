package org.example.controller;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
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
    @FXML private TableView<Capacete> tabela;
    @FXML private TableColumn<Capacete, Integer> colId;
    @FXML private TableColumn<Capacete, String> colMarca;
    @FXML private TableColumn<Capacete, String> colTamanho;
    @FXML private TableColumn<Capacete, Boolean> colComVisor;
    private final CapaceteDAO dao = new CapaceteDAO();
    private int idSelecionado = -1;

    @FXML
    private void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colMarca.setCellValueFactory(new PropertyValueFactory<>("marca"));
        colTamanho.setCellValueFactory(new PropertyValueFactory<>("tamanho"));
        colComVisor.setCellValueFactory(new PropertyValueFactory<>("comVisor"));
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

    private void preencherFormulario(Capacete item) {
        if (item == null) return;
        idSelecionado = item.getId();
        txtMarca.setText(String.valueOf(item.getMarca()));
        txtTamanho.setText(String.valueOf(item.getTamanho()));
        chkVisor.setSelected(item.isComVisor());
    }

    @FXML
    private void cadastrar() {
        try {
            Capacete item = new Capacete(txtMarca.getText().trim(), txtTamanho.getText().trim(), chkVisor.isSelected());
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
            dao.atualizar(idSelecionado, new Capacete(txtMarca.getText().trim(), txtTamanho.getText().trim(), chkVisor.isSelected()));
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
        txtTamanho.clear();
        chkVisor.setSelected(false);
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
