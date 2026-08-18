package com.template.services;

import com.template.model.dao.DesenhoDAO;
import com.template.model.dto.DesenhoDTO;

import java.util.ArrayList;

public class DesenhoService {
    private final DesenhoDAO desenhoDAO;

    public DesenhoService(){
        this.desenhoDAO = new DesenhoDAO();
    }

    public ArrayList<DesenhoDTO> listarTodos(){
        return desenhoDAO.selecionarDesenho();
    }

    public void salvar(DesenhoDTO desenhoDTO){
        desenhoDAO.cadastrarDesenho(desenhoDTO);
    }

    public void atualizar(DesenhoDTO desenhoDTO){
        desenhoDAO.atualizarDesenho(desenhoDTO);
    }

    public void deletar(DesenhoDTO desenhoDTO){
        desenhoDAO.deletarDesenho(desenhoDTO);
    }
}
