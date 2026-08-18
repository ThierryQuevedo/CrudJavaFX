package com.template.validator;

import java.util.regex.Pattern;

public class NomeValidador implements Validator<String> {
    private static final String NOME_REGEX = "^[a-zA-Zà-úÀ-ÚçÇ]+$";
    private final Pattern pattern = Pattern.compile((NOME_REGEX));
    private final String nome;

    public NomeValidador(String nome) {
        this.nome = nome;
    }


    @Override
    public boolean validar(String valor) {
        return this.nome == null && pattern.matcher(this.nome).matches();
    }

    @Override
    public String getMensagemErro() {
        return "Digite um nome valido";
    }

    @Override
    public String getValor() {
        return nome;
    }
}
