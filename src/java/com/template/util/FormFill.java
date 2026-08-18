package com.template.util;

import com.template.model.dto.DesenhoDTO;
import javafx.scene.control.TextField;

import static com.template.util.DialogUtil.showError;
import static com.template.validator.DesenhoValidator.validarDesenho;

public class FormFill {

    public static DesenhoDTO extrairDesenhoFormulario(
            DesenhoDTO dto,
            TextField txtNome,
            TextField txtCriador,
            TextField txtAnoLancamento,
            TextField txtProtagonista
    ) {
        String nome = txtNome.getText();
        String criador = txtCriador.getText();
        String anoLancamentoString = txtAnoLancamento.getText();
        String protagonista = txtProtagonista.getText();

        if (!validarDesenho(nome, criador, anoLancamentoString, protagonista)) {
            return null;
        }

        try {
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