package com.bmnc.balanca.ui;

import com.bmnc.balanca.dao.DaoUsuarios;
import com.bmnc.balanca.modelo.Linha;
import com.bmnc.balanca.modelo.Usuario;
import com.bmnc.balanca.util.Util;

import java.util.ArrayList;
import java.util.List;

public class UsuariosFragment extends CrudFragment {

    @Override protected String nomePlural() { return "Usuários"; }
    @Override protected String nomeSingular() { return "Usuário"; }
    @Override protected String artigo() { return "o"; }

    @Override
    protected List<Linha> carregar() {
        List<Linha> linhas = new ArrayList<>();
        for (Usuario u : new DaoUsuarios(requireContext()).listar()) {
            linhas.add(new Linha(u.id, u.nome, u.email, u));
        }
        return linhas;
    }

    @Override
    protected void abrirFormulario(Linha linha) {
        boolean novo = (linha == null);
        int cor = novo ? Util.VERDE : Util.AZUL;
        FormDialog dialogo = new FormDialog(requireContext(),
                novo ? "Novo Usuário" : "Editar Usuário", cor,
                "Salvar", cor)
                .texto("Nome", "Digite o nome")
                .email("E-mail", "email@exemplo.com")
                .senha("Senha", novo ? "Digite a senha" : "Deixe em branco para manter");
        if (!novo) {
            Usuario u = (Usuario) linha.dado;
            dialogo.valores(u.nome, u.email);
        }
        dialogo.mostrar(v -> {
            if (v[0].isEmpty() || v[1].isEmpty()) {
                Util.msg(requireContext(), "Preencha Nome e E-mail!");
                return false;
            }
            if (novo && v[2].isEmpty()) {
                Util.msg(requireContext(), "Digite uma senha para o novo usuário!");
                return false;
            }
            DaoUsuarios dao = new DaoUsuarios(requireContext());
            Usuario u = novo ? new Usuario() : (Usuario) linha.dado;
            if (dao.emailExiste(v[1], u.id)) {
                Util.msg(requireContext(), "Este e-mail já está cadastrado!");
                return false;
            }
            u.nome = v[0];
            u.email = v[1];
            u.senha = v[2];
            dao.salvar(u);
            recarregar();
            return true;
        });
    }

    @Override
    protected void excluir(Linha linha) {
        new DaoUsuarios(requireContext()).excluir(linha.id);
    }
}
