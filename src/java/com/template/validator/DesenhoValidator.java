package com.template.validator;

import com.template.model.dto.DesenhoDTO;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

import java.util.ArrayList;
import java.util.List;

import static com.template.util.DialogUtil.*;

public class DesenhoValidator {

    public static boolean validarDesenho(String nome, String criador, String anoLancamento, String protagonista) {
        List<Validator<String>> validadores = new ArrayList<>();

        validadores.add(new CampoObrigatorioValidador("Nome", nome));
        validadores.add(new CampoObrigatorioValidador("Criador", criador));
        validadores.add(new CampoObrigatorioValidador("Ano Lançamento", anoLancamento));
        validadores.add(new CampoObrigatorioValidador("Protagonista", protagonista));

        validadores.add(new NomeValidador(nome));
        validadores.add(new AnoLancamentoValidador(anoLancamento));

        // Percorre a lista e valida cada item
        for (Validator<String> validador : validadores) {
            if (!validador.validar(validador.getValor())) {
                showWarning(validador.getMensagemErro());
                return false;
            }
        }

        return true;
    }
}