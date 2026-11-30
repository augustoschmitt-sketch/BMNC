package com.bmnc.balanca.ui;

import com.bmnc.balanca.dao.DaoEngenheiros;
import com.bmnc.balanca.modelo.Engenheiro;
import com.bmnc.balanca.modelo.Linha;
import com.bmnc.balanca.util.Util;

import java.util.ArrayList;
import java.util.List;

public class EngenheirosFragment extends CrudFragment {

    @Override protected String nomePlural() { return "Engenheiros"; }
    @Override protected String nomeSingular() { return "Engenheiro"; }
    @Override protected String artigo() { return "o"; }

    @Override
    protected List<Linha> carregar() {
        List<Linha> linhas = new ArrayList<>();
        for (Engenheiro e : new DaoEngenheiros(requireContext()).listar()) {
            String detalhe = "CREA: " + e.crea;
            if (!e.admissao.isEmpty()) {
                detalhe += "  •  Admissão: " + Util.dataBr(e.admissao);
            }
            linhas.add(new Linha(e.id, e.nome, detalhe, e));
        }
        return linhas;
    }

    @Override
    protected void abrirFormulario(Linha linha) {
        boolean novo = (linha == null);
        int cor = novo ? Util.VERDE : Util.AZUL;
        FormDialog dialogo = new FormDialog(requireContext(),
                novo ? "Novo Engenheiro" : "Editar Engenheiro", cor,
                "Salvar", cor)
                .texto("Nome (dsNome)", "Digite o nome completo")
                .texto("CREA (nrCREA)", "Ex: 123456")
                .data("Data de Admissão (dtAdmissao)");
        if (!novo) {
            Engenheiro e = (Engenheiro) linha.dado;
            dialogo.valores(e.nome, e.crea, e.admissao);
        }
        dialogo.mostrar(v -> {
            if (v[0].isEmpty() || v[1].isEmpty()) {
                Util.msg(requireContext(), "Preencha pelo menos Nome e CREA!");
                return false;
            }
            Engenheiro e = novo ? new Engenheiro() : (Engenheiro) linha.dado;
            e.nome = v[0];
            e.crea = v[1];
            e.admissao = v[2];
            new DaoEngenheiros(requireContext()).salvar(e);
            recarregar();
            return true;
        });
    }

    @Override
    protected void excluir(Linha linha) {
        new DaoEngenheiros(requireContext()).excluir(linha.id);
    }
}
