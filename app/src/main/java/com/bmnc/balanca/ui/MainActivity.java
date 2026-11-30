package com.bmnc.balanca.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.bmnc.balanca.R;
import com.bmnc.balanca.util.Util;

public class MainActivity extends AppCompatActivity {

    private TextView btnVoltar, txtTitulo;
    private String nomeUsuario = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        String nome = getIntent().getStringExtra("nome");
        if (nome != null) nomeUsuario = nome;

        btnVoltar = findViewById(R.id.btnVoltar);
        txtTitulo = findViewById(R.id.txtTitulo);

        btnVoltar.setOnClickListener(v -> getOnBackPressedDispatcher().onBackPressed());
        findViewById(R.id.btnSair).setOnClickListener(v -> confirmarSaida());

        getSupportFragmentManager().addOnBackStackChangedListener(this::atualizarBarra);

        if (savedInstanceState == null) {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.conteudo, new HomeFragment()).commit();
        }
    }

    public String getNomeUsuario() {
        return nomeUsuario;
    }

    public void abrirModulo(int indice) {
        Fragment f;
        switch (indice) {
            case 1: f = new EngenheirosFragment(); break;
            case 2: f = new FasesFragment(); break;
            case 3: f = new FuncoesFragment(); break;
            case 4: f = new UsuariosFragment(); break;
            default: f = new ObrasFragment(); break;
        }
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.conteudo, f)
                .addToBackStack(null)
                .commit();
    }

    private void atualizarBarra() {
        Fragment f = getSupportFragmentManager().findFragmentById(R.id.conteudo);
        if (f instanceof CrudFragment) {
            txtTitulo.setText(((CrudFragment) f).nomePlural());
            btnVoltar.setVisibility(View.VISIBLE);
        } else {
            txtTitulo.setText(R.string.app_name);
            btnVoltar.setVisibility(View.GONE);
        }
    }

    private void confirmarSaida() {
        new FormDialog(this, "Sair", Util.VERMELHO, "Sair", Util.VERMELHO)
                .mensagem("Deseja realmente sair?")
                .mostrar(v -> {
                    startActivity(new Intent(this, LoginActivity.class));
                    finish();
                    return true;
                });
    }
}
