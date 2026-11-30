package com.bmnc.balanca.ui;

import com.bmnc.balanca.dao.DaoFuncoes;
import com.bmnc.balanca.modelo.Funcao;
import com.bmnc.balanca.modelo.Linha;
import com.bmnc.balanca.util.Util;

import java.util.ArrayList;
import java.util.List;

public class FuncoesFragment extends CrudFragment {

    @Override protected String nomePlural() { return "Funções"; }
    @Override protected String nomeSingular() { return "Função"; }
    @Override protected String artigo() { return "a"; }

    @Override
    protected List<Linha> carregar() {
        List<Linha> linhas = new ArrayList<>();
        for (Funcao x : new DaoFuncoes(requireContext()).listar()) {
            linhas.add(new Linha(x.id, x.descricao, null, x));
        }
        return linhas;
    }

    @Override
    protected void abrirFormulario(Linha linha) {
        boolean novo = (linha == null);
        int cor = novo ? Util.VERDE : Util.AZUL;
        FormDialog dialogo = new FormDialog(requireContext(),
                novo ? "Nova Função" : "Editar Função", cor,
                "Salvar", cor)
                .texto("Descrição (dsFuncao)", "Ex: Pedreiro");
        if (!novo) {
            dialogo.valores(((Funcao) linha.dado).descricao);
        }
        dialogo.mostrar(v -> {
            if (v[0].isEmpty()) {
                Util.msg(requireContext(), "Preencha a descrição da função!");
                return false;
            }
            Funcao x = novo ? new Funcao() : (Funcao) linha.dado;
            x.descricao = v[0];
            new DaoFuncoes(requireContext()).salvar(x);
            recarregar();
            return true;
        });
    }

    @Override
    protected void excluir(Linha linha) {
        new DaoFuncoes(requireContext()).excluir(linha.id);
    }
}
