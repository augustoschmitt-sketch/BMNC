package com.bmnc.balanca.ui;

import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.bmnc.balanca.R;
import com.bmnc.balanca.modelo.Linha;
import com.bmnc.balanca.util.Util;

import java.util.List;

public abstract class CrudFragment extends Fragment {

    private static final String[] CORES = {"#0D6EFD", "#198754", "#FD7E14", "#6F42C1", "#0AA2C0"};

    protected abstract String nomePlural();
    protected abstract String nomeSingular();
    protected abstract String artigo();
    protected abstract List<Linha> carregar();
    protected abstract void abrirFormulario(Linha linha);
    protected abstract void excluir(Linha linha);

    private LinearLayout lista;
    private TextView txtVazio;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_crud, container, false);
        lista = v.findViewById(R.id.lista);
        txtVazio = v.findViewById(R.id.txtVazio);
        v.findViewById(R.id.fab).setOnClickListener(x -> abrirFormulario(null));
        recarregar();
        return v;
    }

    protected void recarregar() {
        lista.removeAllViews();
        List<Linha> linhas = carregar();
        txtVazio.setVisibility(linhas.isEmpty() ? View.VISIBLE : View.GONE);

        LayoutInflater inflater = LayoutInflater.from(requireContext());
        for (Linha l : linhas) {
            View item = inflater.inflate(R.layout.item_linha, lista, false);

            TextView inicial = item.findViewById(R.id.txtInicial);
            inicial.setText(l.titulo.isEmpty() ? "?" : l.titulo.substring(0, 1).toUpperCase());
            inicial.setBackground(Util.circulo(Color.parseColor(CORES[l.id % CORES.length])));

            ((TextView) item.findViewById(R.id.txtTitulo)).setText(l.titulo);
            TextView detalhe = item.findViewById(R.id.txtDetalhe);
            if (l.detalhe == null || l.detalhe.isEmpty()) {
                detalhe.setVisibility(View.GONE);
            } else {
                detalhe.setText(l.detalhe);
            }

            item.setOnClickListener(x -> abrirFormulario(l));
            item.findViewById(R.id.btnExcluir).setOnClickListener(x -> confirmarExclusao(l));
            lista.addView(item);
        }
    }

    private void confirmarExclusao(Linha l) {
        String msg = "Tem certeza que deseja remover " + artigo() + " "
                + nomeSingular().toLowerCase() + " \"" + l.titulo + "\"?";
        new FormDialog(requireContext(), "Excluir " + nomeSingular(), Util.VERMELHO,
                "Excluir", Util.VERMELHO)
                .mensagem(msg)
                .mostrar(v -> {
                    excluir(l);
                    recarregar();
                    return true;
                });
    }
}
