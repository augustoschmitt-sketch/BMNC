package com.bmnc.balanca.ui;

import com.bmnc.balanca.dao.DaoEngenheiros;
import com.bmnc.balanca.dao.DaoObras;
import com.bmnc.balanca.modelo.Engenheiro;
import com.bmnc.balanca.modelo.Linha;
import com.bmnc.balanca.modelo.Obra;
import com.bmnc.balanca.util.Util;

import java.util.ArrayList;
import java.util.List;

public class ObrasFragment extends CrudFragment {

    @Override protected String nomePlural() { return "Obras"; }
    @Override protected String nomeSingular() { return "Obra"; }
    @Override protected String artigo() { return "a"; }

    @Override
    protected List<Linha> carregar() {
        List<Linha> linhas = new ArrayList<>();
        for (Obra o : new DaoObras(requireContext()).listar()) {
            String detalhe = "Engenheiro: " + (o.nomeEngenheiro.isEmpty() ? "—" : o.nomeEngenheiro);
            if (!o.inicio.isEmpty()) {
                detalhe += "\nInício: " + Util.dataBr(o.inicio);
            }
            if (!o.fim.isEmpty()) {
                detalhe += "  •  Fim: " + Util.dataBr(o.fim);
            }
            linhas.add(new Linha(o.id, o.descricao, detalhe, o));
        }
        return linhas;
    }

    @Override
    protected void abrirFormulario(Linha linha) {
        boolean novo = (linha == null);
        int cor = novo ? Util.VERDE : Util.AZUL;

        List<Engenheiro> engenheiros = new DaoEngenheiros(requireContext()).listar();
        String[] nomes = new String[engenheiros.size() + 1];
        int[] ids = new int[engenheiros.size() + 1];
        nomes[0] = "(sem engenheiro)";
        ids[0] = 0;
        for (int i = 0; i < engenheiros.size(); i++) {
            nomes[i + 1] = engenheiros.get(i).nome;
            ids[i + 1] = engenheiros.get(i).id;
        }

        FormDialog dialogo = new FormDialog(requireContext(),
                novo ? "Nova Obra" : "Editar Obra", cor,
                "Salvar", cor)
                .texto("Descrição / Nome da Obra", "Ex: Casa Residencial")
                .escolha("Engenheiro Responsável", nomes, ids)
                .data("Data de Início (dtInicio)")
                .data("Data de Fim (dtFim)");
        if (!novo) {
            Obra o = (Obra) linha.dado;
            dialogo.valores(o.descricao, String.valueOf(o.idEngenheiro), o.inicio, o.fim);
        }
        dialogo.mostrar(v -> {
            if (v[0].isEmpty()) {
                Util.msg(requireContext(), "Preencha a descrição da obra!");
                return false;
            }
            Obra o = novo ? new Obra() : (Obra) linha.dado;
            o.descricao = v[0];
            o.idEngenheiro = Integer.parseInt(v[1]);
            o.inicio = v[2];
            o.fim = v[3];
            new DaoObras(requireContext()).salvar(o);
            recarregar();
            return true;
        });
    }

    @Override
    protected void excluir(Linha linha) {
        new DaoObras(requireContext()).excluir(linha.id);
    }
}
