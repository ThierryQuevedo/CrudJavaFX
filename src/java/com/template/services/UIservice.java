package com.template.services;

import javafx.scene.control.Control;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;

public class UIservice {
    public static void limparCampos(TableView<?> tabela,  TextField... campos){
        for(TextField campo : campos){
            if(campo != null){
                campo.clear();
            }
        }
        if(tabela != null){
            tabela.getSelectionModel().clearSelection();
        }
    }

    public static void formatarCampoNumero(TextField campo){
        campo.textProperty().addListener((observable, oldValue, newValue) -> {
            if(!newValue.matches("\\d*")){
                campo.setText(newValue.replaceAll("[^\\d]",""));
            }
        });
    }
    public static void configurarNavegacaoTab(Control... controles){
        for(int i = 0; i <  controles.length -1; i++){
            Control atual = controles[i];
            Control proximo = controles[i + 1];

            atual.setOnKeyPressed(event -> {
                if(event.getCode() == KeyCode.TAB){
                    proximo.requestFocus();
                    event.consume();
                }
            });
        }
    }
}
