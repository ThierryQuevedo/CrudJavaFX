package com.template.controller;

import com.template.model.dao.DesenhoDAO;
import com.template.model.dto.DesenhoDTO;
import com.template.services.DesenhoService;
import static com.template.services.UIservice.*;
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

    @FXML
    private Button btnDeletar;
    @FXML
    private Button btnAtualizar;
    @FXML
    private Button btnSalvar;
    @FXML
    private Button btnLimpar;
    @FXML
    private TextField txtId;
    @FXML
    private TextField txtNome;
    @FXML
    private TextField txtAnoLancamento;
    @FXML
    private TextField txtProtagonista;
    @FXML
    private TextField txtCriador;
    @FXML
    private TableView<DesenhoDTO> tblDesenho;
    @FXML
    private TableColumn<DesenhoDTO, Integer> colId;
    @FXML
    private TableColumn<DesenhoDTO, String> colNome;
    @FXML
    private TableColumn<DesenhoDTO, Integer> colAnoLancamento;
    @FXML
    private TableColumn<DesenhoDTO, String> colProtagonista;
    @FXML
    private TableColumn<DesenhoDTO, String> colCriador;

    private final DesenhoService desenhoService = new DesenhoService();

    @FXML
    private void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        colAnoLancamento.setCellValueFactory(new PropertyValueFactory<>("anoLancamento"));
        colProtagonista.setCellValueFactory(new PropertyValueFactory<>("protagonista"));
        colCriador.setCellValueFactory(new PropertyValueFactory<>("criador"));

        btnAtualizar.disableProperty().bind(tblDesenho.getSelectionModel().selectedItemProperty().isNull());
        btnDeletar.disableProperty().bind(tblDesenho.getSelectionModel().selectedItemProperty().isNull());
        tblDesenho.setStyle("-fx-selection-bar: #0078D7; -fx-selection-bar-non-focused: #E5E5E5;");

        txtId.setFocusTraversable(false);
        tblDesenho.setFocusTraversable(false);

        formatarCampoNumero(txtAnoLancamento);
        configurarNavegacaoTab(txtAnoLancamento, txtCriador, txtNome, txtProtagonista, btnSalvar);
        carregarDesenhos();
    }

    @FXML
    private void carregarDesenhos() {
        ArrayList<DesenhoDTO> listaDesenhos = desenhoService.listarTodos();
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

        if (!validarDesenho(nome, criador, anoLancamentoString, protagonista)) {
            return;
        }


        try {
            int anoLancamento = Integer.parseInt(txtAnoLancamento.getText().trim());

            DesenhoDTO desenhodto = new DesenhoDTO();
            desenhodto.setNome(nome);
            desenhodto.setAnoLancamento(anoLancamento);
            desenhodto.setCriador(criador);
            desenhodto.setProtagonista(protagonista);

            desenhoService.salvar(desenhodto);

            carregarDesenhos();
            showInfo("Desenho cadastrado!");
            btnLimparAction(null);
        } catch (NumberFormatException e) {
            showError("Formato de ano invalido");
        }
    }

    @FXML
    private void btnLimparAction(ActionEvent event) {
        limparCampos(tblDesenho, txtAnoLancamento, txtNome, txtId, txtProtagonista, txtCriador);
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
                String nome = txtNome.getText();
                String protagonista = txtProtagonista.getText();
                String criador = txtCriador.getText();
                String anoLancamentoString = txtAnoLancamento.getText();

                if (!validarDesenho(nome, criador, anoLancamentoString, protagonista)) {
                    return;
                }
                int anoLancamento = Integer.parseInt(anoLancamentoString.trim());
                desenhodto.setNome(nome);
                desenhodto.setProtagonista(protagonista);
                desenhodto.setAnoLancamento(anoLancamento);
                desenhodto.setCriador(criador);
                desenhoService.atualizar(desenhodto);
                carregarDesenhos();
                btnLimparAction(null);
            } catch (NumberFormatException e) {
                showError("Formato de ano invalido");
            }
        }
    }

    @FXML
    private void btnDeletarAction() {
        DesenhoDTO desenhodto = tblDesenho.getSelectionModel().getSelectedItem();
        if (desenhodto != null && showConfirmation("Tem certeza que quer deletar?")) {
            desenhoService.deletar(desenhodto);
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

    private DesenhoDTO extrairDesenhoFormulario(DesenhoDTO dto) {
        String nome = txtNome.getText();
        String protagonista = txtProtagonista.getText();
        String criador = txtCriador.getText();
        String anoLancamentoString = txtAnoLancamento.getText();

        if (!validarDesenho(nome, criador, anoLancamentoString, protagonista)) {
            return null;
        }

        try{
            dto.setNome(nome);
            dto.setProtagonista(protagonista);
            dto.setCriador(criador);
            dto.setAnoLancamento(Integer.parseInt(anoLancamentoString.trim()));
            return dto;
        } catch (Exception e) {
            showError("Formato de ano invalido");
            return null;
        }
    }
}
