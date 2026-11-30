package com.bmnc.balanca.ui;

import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.text.InputType;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Spinner;
import android.widget.TextView;

import com.bmnc.balanca.R;
import com.bmnc.balanca.util.Util;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

public class FormDialog {

    private static final int TEXTO = 0, EMAIL = 1, SENHA = 2, DATA = 3, ESCOLHA = 4;

    public interface AoSalvar {

        boolean salvar(String[] valores);
    }

    private static class Campo {
        int tipo;
        String rotulo;
        View view;
        String dataIso = "";
        int[] ids;
    }

    private final Context ctx;
    private final String titulo, textoBotao;
    private final int corTopo, corBotao;
    private final List<Campo> campos = new ArrayList<>();
    private String mensagem;

    public FormDialog(Context ctx, String titulo, int corTopo, String textoBotao, int corBotao) {
        this.ctx = ctx;
        this.titulo = titulo;
        this.corTopo = corTopo;
        this.textoBotao = textoBotao;
        this.corBotao = corBotao;
    }

    public FormDialog mensagem(String m) {
        mensagem = m;
        return this;
    }

    public FormDialog texto(String rotulo, String dica) {
        return campoTexto(TEXTO, rotulo, dica);
    }

    public FormDialog email(String rotulo, String dica) {
        return campoTexto(EMAIL, rotulo, dica);
    }

    public FormDialog senha(String rotulo, String dica) {
        return campoTexto(SENHA, rotulo, dica);
    }

    private FormDialog campoTexto(int tipo, String rotulo, String dica) {
        EditText et = new EditText(ctx);
        et.setBackgroundResource(R.drawable.bg_input);
        et.setPadding(Util.dp(ctx, 12), Util.dp(ctx, 10), Util.dp(ctx, 12), Util.dp(ctx, 10));
        et.setTextSize(14);
        et.setHint(dica);
        int input = InputType.TYPE_CLASS_TEXT;
        if (tipo == EMAIL) input |= InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS;
        if (tipo == SENHA) input |= InputType.TYPE_TEXT_VARIATION_PASSWORD;
        et.setInputType(input);
        return adicionar(tipo, rotulo, et, null);
    }

    public FormDialog data(String rotulo) {
        final EditText et = new EditText(ctx);
        et.setBackgroundResource(R.drawable.bg_input);
        et.setPadding(Util.dp(ctx, 12), Util.dp(ctx, 10), Util.dp(ctx, 12), Util.dp(ctx, 10));
        et.setTextSize(14);
        et.setHint("dd/mm/aaaa");
        et.setFocusable(false);
        et.setClickable(true);
        adicionar(DATA, rotulo, et, null);
        final Campo campo = campos.get(campos.size() - 1);
        et.setOnClickListener(v -> escolherData(campo, et));
        return this;
    }

    public FormDialog escolha(String rotulo, String[] nomes, int[] ids) {
        Spinner sp = new Spinner(ctx);
        sp.setAdapter(new ArrayAdapter<>(ctx, android.R.layout.simple_spinner_dropdown_item, nomes));
        return adicionar(ESCOLHA, rotulo, sp, ids);
    }

    private FormDialog adicionar(int tipo, String rotulo, View view, int[] ids) {
        Campo c = new Campo();
        c.tipo = tipo;
        c.rotulo = rotulo;
        c.view = view;
        c.ids = ids;
        campos.add(c);
        return this;
    }

    public FormDialog valores(String... v) {
        for (int i = 0; i < campos.size() && i < v.length; i++) {
            Campo c = campos.get(i);
            String valor = v[i] == null ? "" : v[i];
            if (c.tipo == DATA) {
                c.dataIso = valor;
                ((EditText) c.view).setText(Util.dataBr(valor));
            } else if (c.tipo == ESCOLHA) {
                for (int k = 0; k < c.ids.length; k++) {
                    if (String.valueOf(c.ids[k]).equals(valor)) {
                        ((Spinner) c.view).setSelection(k);
                    }
                }
            } else {
                ((EditText) c.view).setText(valor);
            }
        }
        return this;
    }

    private void escolherData(Campo c, EditText et) {
        Calendar cal = Calendar.getInstance();
        String[] p = c.dataIso.split("-");
        if (p.length == 3) {
            cal.set(Integer.parseInt(p[0]), Integer.parseInt(p[1]) - 1, Integer.parseInt(p[2]));
        }
        new DatePickerDialog(ctx, (view, ano, mes, dia) -> {
            c.dataIso = String.format(Locale.US, "%04d-%02d-%02d", ano, mes + 1, dia);
            et.setText(Util.dataBr(c.dataIso));
        }, cal.get(Calendar.YEAR), cal.get(Calendar.MONTH), cal.get(Calendar.DAY_OF_MONTH)).show();
    }

    public void mostrar(AoSalvar acao) {
        int p16 = Util.dp(ctx, 16);

        LinearLayout raiz = new LinearLayout(ctx);
        raiz.setOrientation(LinearLayout.VERTICAL);
        raiz.setBackground(Util.forma(ctx, Color.WHITE, 8));

        TextView topo = new TextView(ctx);
        topo.setText(titulo);
        topo.setTextColor(Color.WHITE);
        topo.setTextSize(16);
        topo.setTypeface(null, Typeface.BOLD);
        topo.setPadding(p16, Util.dp(ctx, 14), p16, Util.dp(ctx, 14));
        GradientDrawable fundoTopo = new GradientDrawable();
        fundoTopo.setColor(corTopo);
        float r = Util.dp(ctx, 8);
        fundoTopo.setCornerRadii(new float[]{r, r, r, r, 0, 0, 0, 0});
        topo.setBackground(fundoTopo);
        raiz.addView(topo);

        LinearLayout corpo = new LinearLayout(ctx);
        corpo.setOrientation(LinearLayout.VERTICAL);
        corpo.setPadding(p16, p16, p16, Util.dp(ctx, 8));
        if (mensagem != null) {
            TextView t = new TextView(ctx);
            t.setText(mensagem);
            t.setTextColor(Color.parseColor("#212529"));
            t.setTextSize(14);
            corpo.addView(t);
        }
        for (Campo c : campos) {
            TextView rotulo = new TextView(ctx);
            rotulo.setText(c.rotulo);
            rotulo.setTextColor(Color.parseColor("#495057"));
            rotulo.setTextSize(13);
            LinearLayout.LayoutParams lpRotulo = new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            lpRotulo.topMargin = Util.dp(ctx, 8);
            corpo.addView(rotulo, lpRotulo);

            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            lp.topMargin = Util.dp(ctx, 4);
            corpo.addView(c.view, lp);
        }
        raiz.addView(corpo);

        LinearLayout rodape = new LinearLayout(ctx);
        rodape.setOrientation(LinearLayout.HORIZONTAL);
        rodape.setGravity(Gravity.END);
        rodape.setPadding(p16, Util.dp(ctx, 8), p16, p16);
        Button btnCancelar = botao("Cancelar", Util.CINZA);
        Button btnSalvar = botao(textoBotao, corBotao);
        LinearLayout.LayoutParams lpSalvar = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        lpSalvar.leftMargin = Util.dp(ctx, 8);
        rodape.addView(btnCancelar);
        rodape.addView(btnSalvar, lpSalvar);
        raiz.addView(rodape);

        ScrollView rolagem = new ScrollView(ctx);
        rolagem.addView(raiz);

        final AlertDialog dialog = new AlertDialog.Builder(ctx).setView(rolagem).create();
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));

        btnCancelar.setOnClickListener(v -> dialog.dismiss());
        btnSalvar.setOnClickListener(v -> {
            if (acao == null || acao.salvar(lerValores())) {
                dialog.dismiss();
            }
        });

        dialog.show();
        dialog.getWindow().setLayout((int) (ctx.getResources().getDisplayMetrics().widthPixels * 0.92),
                ViewGroup.LayoutParams.WRAP_CONTENT);
    }

    private Button botao(String texto, int cor) {
        Button b = new Button(ctx);
        b.setText(texto);
        b.setTextColor(Color.WHITE);
        b.setTextSize(13);
        b.setAllCaps(false);
        b.setMinHeight(0);
        b.setMinimumHeight(0);
        b.setMinWidth(0);
        b.setMinimumWidth(0);
        b.setPadding(Util.dp(ctx, 14), Util.dp(ctx, 8), Util.dp(ctx, 14), Util.dp(ctx, 8));
        b.setBackground(Util.forma(ctx, cor, 5));
        return b;
    }

    private String[] lerValores() {
        String[] v = new String[campos.size()];
        for (int i = 0; i < v.length; i++) {
            Campo c = campos.get(i);
            if (c.tipo == DATA) {
                v[i] = c.dataIso;
            } else if (c.tipo == ESCOLHA) {
                int pos = ((Spinner) c.view).getSelectedItemPosition();
                v[i] = (pos >= 0 && pos < c.ids.length) ? String.valueOf(c.ids[pos]) : "0";
            } else if (c.tipo == SENHA) {
                v[i] = ((EditText) c.view).getText().toString();
            } else {
                v[i] = ((EditText) c.view).getText().toString().trim();
            }
        }
        return v;
    }
}
