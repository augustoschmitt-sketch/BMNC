package com.bmnc.balanca.dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.bmnc.balanca.modelo.Usuario;
import com.bmnc.balanca.util.Util;

import java.util.ArrayList;
import java.util.List;

public class DaoUsuarios {

    private final SQLiteDatabase db;

    public DaoUsuarios(Context c) {
        db = BancoHelper.get(c).getWritableDatabase();
    }

    public List<Usuario> listar() {
        List<Usuario> lista = new ArrayList<>();
        try (Cursor c = db.rawQuery("SELECT idUsuario, Nome, Email FROM usuarios ORDER BY idUsuario", null)) {
            while (c.moveToNext()) {
                Usuario u = new Usuario();
                u.id = c.getInt(0);
                u.nome = c.getString(1);
                u.email = c.getString(2);
                lista.add(u);
            }
        }
        return lista;
    }

    public Usuario autenticar(String email, String senha) {
        try (Cursor c = db.rawQuery("SELECT idUsuario, Nome, Email FROM usuarios WHERE Email = ? AND Senha = ?",
                new String[]{email, Util.hash(senha)})) {
            if (c.moveToFirst()) {
                Usuario u = new Usuario();
                u.id = c.getInt(0);
                u.nome = c.getString(1);
                u.email = c.getString(2);
                return u;
            }
        }
        return null;
    }

    public boolean emailExiste(String email, int ignorarId) {
        try (Cursor c = db.rawQuery("SELECT 1 FROM usuarios WHERE Email = ? AND idUsuario <> ?",
                new String[]{email, String.valueOf(ignorarId)})) {
            return c.moveToFirst();
        }
    }

    public boolean salvar(Usuario u) {
        ContentValues cv = new ContentValues();
        cv.put("Nome", u.nome);
        cv.put("Email", u.email);
        if (!u.senha.isEmpty()) {
            cv.put("Senha", Util.hash(u.senha));
        }
        if (u.id == 0) {
            return db.insert("usuarios", null, cv) != -1;
        }
        return db.update("usuarios", cv, "idUsuario = ?", new String[]{String.valueOf(u.id)}) > 0;
    }

    public void excluir(int id) {
        db.delete("usuarios", "idUsuario = ?", new String[]{String.valueOf(id)});
    }
}
