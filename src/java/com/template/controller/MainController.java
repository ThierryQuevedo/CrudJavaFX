package com.template.controller;

import com.template.model.dao.DesenhoDAO;
import com.template.model.dto.DesenhoDTO;
import com.template.util.DialogUtil;
import javafx.collections.FXCollections;
import javafx.collections.transformation.SortedList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.KeyCode;
import static com.template.util.DialogUtil.*;
import static com.template.validator.DesenhoValidator.*;

import java.util.ArrayList;

public class MainController {

    @FXML private Button btnDeletar;
    @FXML private Button btnAtualizar;
    @FXML private Button btnSalvar;
    @FXML private Button btnLimpar;
    @FXML private TextField txtId;
    @FXML private TextField txtNome;
    @FXML private TextField txtAnoLancamento;
    @FXML private TextField txtProtagonista;
    @FXML private TextField txtCriador;
    @FXML private TableView<DesenhoDTO> tblDesenho;
    @FXML private TableColumn<DesenhoDTO, Integer> colId;
    @FXML private TableColumn<DesenhoDTO, String> colNome;
    @FXML private TableColumn<DesenhoDTO, Integer> colAnoLancamento;
    @FXML private TableColumn<DesenhoDTO, String> colProtagonista;
    @FXML private TableColumn<DesenhoDTO, String> colCriador;

    @FXML
    private void initialize() {

        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        colAnoLancamento.setCellValueFactory(new PropertyValueFactory<>("anoLancamento"));
        colProtagonista.setCellValueFactory(new PropertyValueFactory<>("protagonista"));
        colCriador.setCellValueFactory(new PropertyValueFactory<>("criador"));


        btnAtualizar.disableProperty().bind(tblDesenho.getSelectionModel().selectedItemProperty().isNull());
        btnDeletar.disableProperty().bind(tblDesenho.getSelectionModel().selectedItemProperty().isNull());

        txtAnoLancamento.textProperty().addListener((observable, oldValue, newValue) -> {
            if (!newValue.matches("\\d*")) {
                txtAnoLancamento.setText(newValue.replaceAll("[^\\d]", ""));
            }
        });

        tblDesenho.setStyle("-fx-selection-bar: #0078D7; -fx-selection-bar-non-focused: #E5E5E5;");

        txtId.setFocusTraversable(false);
        tblDesenho.setFocusTraversable(false);

        txtNome.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.TAB) {
                txtAnoLancamento.requestFocus();
                event.consume();
            }
        });

        txtAnoLancamento.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.TAB) {
                txtProtagonista.requestFocus();
                event.consume();
            }
        });

        txtProtagonista.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.TAB) {
                txtCriador.requestFocus();
                event.consume();
            }
        });

        txtCriador.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.TAB) {
                btnSalvar.requestFocus();
                event.consume();
            }
        });

        carregarDesenhos();
    }

    @FXML
    private void carregarDesenhos() {
        DesenhoDAO objDesenhoDAO = new DesenhoDAO();
        ArrayList<DesenhoDTO> listaDesenhos = objDesenhoDAO.selecionarDesenho();
        SortedList<DesenhoDTO> listaOrdenavel = new SortedList<>(FXCollections.observableArrayList(listaDesenhos));
        listaOrdenavel.comparatorProperty().bind(tblDesenho.comparatorProperty());

        tblDesenho.setItems(listaOrdenavel);
    }

    @FXML
    private void btnSalvarAction(ActionEvent event) {
        String nome = txtNome.getText();
        String protagonista = txtProtagonista.getText();
        String criador = txtCriador.getText();
        String anoLancamentoString = txtAnoLancamento.getText();

        if(!validarDesenho(nome,criador,anoLancamentoString,protagonista)){
            return;
        }

        int anoLancamento = 0;
        try {
            anoLancamento = Integer.parseInt(txtAnoLancamento.getText().trim());
        } catch (NumberFormatException e) {
            return;
        }




        DesenhoDTO objdesenhodto = new DesenhoDTO();
        objdesenhodto.setNome(nome);
        objdesenhodto.setAnoLancamento(anoLancamento);
        objdesenhodto.setCriador(criador);
        objdesenhodto.setProtagonista(protagonista);

        DesenhoDAO objdesenhodao = new DesenhoDAO();
        objdesenhodao.cadastrarDesenho(objdesenhodto);

        carregarDesenhos();
        showInfo("Desenho cadastrado!");
        btnLimparAction(null);
    }

    @FXML
    private void btnLimparAction(ActionEvent event) {
        txtId.clear();
        txtNome.clear();
        txtAnoLancamento.clear();
        txtProtagonista.clear();
        txtCriador.clear();
        tblDesenho.getSelectionModel().clearSelection();

        txtNome.requestFocus();
    }

    @FXML
    private void btnAtualizarAction() {
        DesenhoDTO desenhodto = tblDesenho.getSelectionModel().getSelectedItem();
        if (txtNome.getText().trim().isEmpty() || txtCriador.getText().trim().isEmpty() || txtAnoLancamento.getText().trim().isEmpty() || txtCriador.getText().trim().isEmpty() || txtProtagonista.getText().trim().isEmpty()) {
            showError("Preencha todos os campos");
            return;
        }

        if (desenhodto != null && showConfirmation("Tem certeza que quer alterar esses dados?")) {
            try {
                int id = Integer.parseInt(txtId.getText());
                String nome = txtNome.getText();
                String protagonista = txtProtagonista.getText();
                String criador = txtCriador.getText();
                String anoLancamentoString = txtAnoLancamento.getText();
                int anoLancamento = 0;

                if(!validarDesenho(nome,criador,anoLancamentoString,protagonista)){
                    return;
                }
                try {
                    anoLancamento = Integer.parseInt(txtAnoLancamento.getText().trim());
                } catch (NumberFormatException e) {
                    return;
                }
                desenhodto.setNome(nome);
                desenhodto.setProtagonista(protagonista);
                desenhodto.setAnoLancamento(anoLancamento);
                desenhodto.setCriador(criador);

                DesenhoDAO objdesenhodao = new DesenhoDAO();
                objdesenhodao.atualizarDesenho(desenhodto);

                carregarDesenhos();

                btnLimparAction(null);
            } catch (NumberFormatException e) {
            }
        }
    }

    @FXML
    private void btnDeletarAction() {
        DesenhoDTO desenhodto = tblDesenho.getSelectionModel().getSelectedItem();

        if (desenhodto != null && showConfirmation("Tem certeza que quer deletar?")) {
            DesenhoDAO objdesenhodao = new DesenhoDAO();
            objdesenhodao.deletarDesenho(desenhodto);

            carregarDesenhos();
            btnLimparAction(null);
        }
    }

    @FXML
    private void carregarCampos() {
        DesenhoDTO desenhoDTO = tblDesenho.getSelectionModel().getSelectedItem();

        if (desenhoDTO != null) {
            txtId.setText(String.valueOf(desenhoDTO.getId()));
            txtNome.setText(desenhoDTO.getNome());
            txtAnoLancamento.setText(String.valueOf(desenhoDTO.getAnoLancamento()));
            txtProtagonista.setText(desenhoDTO.getProtagonista());
            txtCriador.setText(desenhoDTO.getCriador());
        }
    }
}