package com.template.validator;

import java.util.regex.Pattern;

public class AnoLancamentoValidador implements Validator<int> {
    private static final String ANO_REGEX = "^\\d{4}$";
    private final Pattern pattern = Pattern.compile(ANO_REGEX);
    private final int ano;

    public AnoLancamentoValidador(int ano) {
        this.ano = ano;
    }


    @Override
    public boolean validar(int valor) {
        return false;
    }

    @Override
    public String getMensagemErro() {
        return "";
    }

    @Override
    public int getValor() {
        return 0;
    }
}
