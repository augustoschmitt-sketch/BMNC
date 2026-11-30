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
import com.bmnc.balanca.dao.BancoHelper;
import com.bmnc.balanca.util.Util;

public class HomeFragment extends Fragment {

    private static final String[] NOMES = {"Obras", "Engenheiros", "Fases", "Funções", "Usuários"};
    private static final String[] TABELAS = {"obras", "engenheiros", "fases", "funcoes", "usuarios"};
    private static final String[] ICONES = {"🏗️", "👷", "📋", "🛠️", "👥"};
    private static final String[] CORES = {"#DCE8FF", "#D7F0E2", "#FFE8CC", "#FFF3C4", "#E8E0FF"};

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_home, container, false);
        MainActivity main = (MainActivity) requireActivity();

        String primeiroNome = main.getNomeUsuario().trim().split(" ")[0];
        ((TextView) v.findViewById(R.id.txtOla)).setText("Olá, " + primeiroNome + "!");

        BancoHelper banco = BancoHelper.get(requireContext());
        LinearLayout grade = v.findViewById(R.id.grade);
        int margem = Util.dp(requireContext(), 6);

        LinearLayout linha = null;
        for (int i = 0; i < NOMES.length; i++) {
            if (i % 2 == 0) {
                linha = new LinearLayout(requireContext());
                linha.setOrientation(LinearLayout.HORIZONTAL);
                grade.addView(linha, new LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
            }

            View tile = inflater.inflate(R.layout.item_tile, linha, false);
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                    0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
            lp.setMargins(margem, margem, margem, margem);
            tile.setLayoutParams(lp);

            TextView icone = tile.findViewById(R.id.txtIcone);
            icone.setText(ICONES[i]);
            icone.setBackground(Util.circulo(Color.parseColor(CORES[i])));
            ((TextView) tile.findViewById(R.id.txtNome)).setText(NOMES[i]);

            int qtd = banco.contar(TABELAS[i]);
            ((TextView) tile.findViewById(R.id.txtQtd)).setText(qtd + (qtd == 1 ? " item" : " itens"));

            final int indice = i;
            tile.setOnClickListener(x -> main.abrirModulo(indice));
            linha.addView(tile);
        }

        if (NOMES.length % 2 == 1) {
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0, 1, 1f);
            lp.setMargins(margem, margem, margem, margem);
            linha.addView(new View(requireContext()), lp);
        }
        return v;
    }
}
