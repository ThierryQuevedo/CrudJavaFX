package com.template.validator;

import java.util.regex.Pattern;

public class AnoLancamentoValidador implements Validator<String> {
    private static final String ANO_REGEX = "^\\d{4}$";
    private final Pattern pattern = Pattern.compile(ANO_REGEX);
    private final String ano;

    public AnoLancamentoValidador(String ano) {
        this.ano = ano;
    }

    @Override
    public boolean validar(String valor) {
        if (valor == null || valor.isBlank()) {
            return false;
        }
        return pattern.matcher(valor).matches();
    }

    @Override
    public String getMensagemErro() {
        return "Ano de lançamento inválido. Deve conter exatamente 4 dígitos.";
    }

    @Override
    public String getValor() {
        return this.ano;
    }
}