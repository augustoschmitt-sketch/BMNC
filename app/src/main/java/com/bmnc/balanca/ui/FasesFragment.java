package com.bmnc.balanca.ui;

import com.bmnc.balanca.dao.DaoFases;
import com.bmnc.balanca.modelo.Fase;
import com.bmnc.balanca.modelo.Linha;
import com.bmnc.balanca.util.Util;

import java.util.ArrayList;
import java.util.List;

public class FasesFragment extends CrudFragment {

    @Override protected String nomePlural() { return "Fases"; }
    @Override protected String nomeSingular() { return "Fase"; }
    @Override protected String artigo() { return "a"; }

    @Override
    protected List<Linha> carregar() {
        List<Linha> linhas = new ArrayList<>();
        for (Fase x : new DaoFases(requireContext()).listar()) {
            linhas.add(new Linha(x.id, x.descricao, null, x));
        }
        return linhas;
    }

    @Override
    protected void abrirFormulario(Linha linha) {
        boolean novo = (linha == null);
        int cor = novo ? Util.VERDE : Util.AZUL;
        FormDialog dialogo = new FormDialog(requireContext(),
                novo ? "Nova Fase" : "Editar Fase", cor,
                "Salvar", cor)
                .texto("Nome da Fase (dsFase)", "Ex: Fundação");
        if (!novo) {
            dialogo.valores(((Fase) linha.dado).descricao);
        }
        dialogo.mostrar(v -> {
            if (v[0].isEmpty()) {
                Util.msg(requireContext(), "Preencha o nome da fase!");
                return false;
            }
            Fase x = novo ? new Fase() : (Fase) linha.dado;
            x.descricao = v[0];
            new DaoFases(requireContext()).salvar(x);
            recarregar();
            return true;
        });
    }

    @Override
    protected void excluir(Linha linha) {
        new DaoFases(requireContext()).excluir(linha.id);
    }
}
