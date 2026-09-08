package com.template.util;

import com.template.model.dto.DesenhoDTO;
import com.template.validator.IDesenhoValidator;
import javafx.scene.control.TextField;

import static com.template.util.DialogUtil.showError;

public class FormFill {
    private final IDesenhoValidator desenhoValidator;

    public FormFill(IDesenhoValidator desenhoValidator) {
        this.desenhoValidator = desenhoValidator;
    }

    public DesenhoDTO extrairDesenhoFormulario(
            DesenhoDTO desenhoDTO,
            TextField txtNome,
            TextField txtCriador,
            TextField txtAnoLancamento,
            TextField txtProtagonista
    ) {
        String nome = txtNome.getText();
        String criador = txtCriador.getText();
        String anoLancamentoString = txtAnoLancamento.getText();
        String protagonista = txtProtagonista.getText();

        if (!desenhoValidator.validarDesenho(nome, criador, anoLancamentoString, protagonista)) {
            return null;
        }

        try {
            desenhoDTO.setNome(nome);
            desenhoDTO.setProtagonista(protagonista);
            desenhoDTO.setCriador(criador);
            desenhoDTO.setAnoLancamento(Integer.parseInt(anoLancamentoString.trim()));
            return desenhoDTO;
        } catch (Exception e) {
            showError("Formato de ano invalido");
            return null;
        }
    }
}