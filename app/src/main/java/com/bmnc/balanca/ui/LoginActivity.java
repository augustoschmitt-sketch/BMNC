package com.bmnc.balanca.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

import com.bmnc.balanca.R;
import com.bmnc.balanca.dao.DaoUsuarios;
import com.bmnc.balanca.modelo.Usuario;
import com.bmnc.balanca.util.Util;

public class LoginActivity extends AppCompatActivity {

    private EditText edtEmail, edtSenha;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        edtEmail = findViewById(R.id.edtEmail);
        edtSenha = findViewById(R.id.edtSenha);

        findViewById(R.id.btnEntrar).setOnClickListener(v -> entrar());
        findViewById(R.id.lnkCadastrar).setOnClickListener(v ->
                startActivity(new Intent(this, CadastroActivity.class)));
    }

    private void entrar() {
        String email = edtEmail.getText().toString().trim();
        String senha = edtSenha.getText().toString();

        if (email.isEmpty() || senha.isEmpty()) {
            Util.msg(this, "Preencha o e-mail e a senha!");
            return;
        }

        Usuario usuario = new DaoUsuarios(this).autenticar(email, senha);
        if (usuario == null) {
            Util.msg(this, "E-mail ou senha incorretos!");
            return;
        }

        Intent i = new Intent(this, MainActivity.class);
        i.putExtra("nome", usuario.nome);
        startActivity(i);
        finish();
    }
}
