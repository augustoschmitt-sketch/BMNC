package com.bmnc.balanca.ui;

import android.os.Bundle;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

import com.bmnc.balanca.R;
import com.bmnc.balanca.dao.DaoUsuarios;
import com.bmnc.balanca.modelo.Usuario;
import com.bmnc.balanca.util.Util;

public class CadastroActivity extends AppCompatActivity {

    private EditText edtNome, edtSobrenome, edtEmail, edtSenha, edtConfirmar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cadastro);

        edtNome = findViewById(R.id.edtNome);
        edtSobrenome = findViewById(R.id.edtSobrenome);
        edtEmail = findViewById(R.id.edtEmail);
        edtSenha = findViewById(R.id.edtSenha);
        edtConfirmar = findViewById(R.id.edtConfirmar);

        findViewById(R.id.btnCriar).setOnClickListener(v -> criarConta());
        findViewById(R.id.lnkLogin).setOnClickListener(v -> finish());
    }

    private void criarConta() {
        String nome = edtNome.getText().toString().trim();
        String sobrenome = edtSobrenome.getText().toString().trim();
        String email = edtEmail.getText().toString().trim();
        String senha = edtSenha.getText().toString();
        String confirmar = edtConfirmar.getText().toString();

        if (nome.isEmpty() || sobrenome.isEmpty() || email.isEmpty() || senha.isEmpty() || confirmar.isEmpty()) {
            Util.msg(this, "Por favor, preencha todos os campos!");
            return;
        }
        if (!senha.equals(confirmar)) {
            Util.msg(this, "As senhas não coincidem! Digite novamente.");
            return;
        }

        DaoUsuarios dao = new DaoUsuarios(this);
        if (dao.emailExiste(email, 0)) {
            Util.msg(this, "Este e-mail já está cadastrado!");
            return;
        }

        Usuario u = new Usuario();
        u.nome = nome + " " + sobrenome;
        u.email = email;
        u.senha = senha;
        if (dao.salvar(u)) {
            Util.msg(this, "Usuário cadastrado com sucesso!");
            finish();
        }
    }
}
