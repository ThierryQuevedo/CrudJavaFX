package com.template.validator;

import static com.template.util.DialogUtil.*;

public class DesenhoValidator {
    public static boolean validarDesenho(String nome, String criador, String anoLancamento, String protagonista){
        if (nome.isEmpty() || criador.isEmpty() || anoLancamento.isEmpty() || protagonista.isEmpty()) {
            showWarning("Preencha todos os campos antes de prosseguir");
            return false;
        }
        else return true;
    }

}
