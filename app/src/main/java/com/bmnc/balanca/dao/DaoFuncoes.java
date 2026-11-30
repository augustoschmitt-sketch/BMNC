package com.bmnc.balanca.dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.bmnc.balanca.modelo.Funcao;

import java.util.ArrayList;
import java.util.List;

public class DaoFuncoes {

    private final SQLiteDatabase db;

    public DaoFuncoes(Context c) {
        db = BancoHelper.get(c).getWritableDatabase();
    }

    public List<Funcao> listar() {
        List<Funcao> lista = new ArrayList<>();
        try (Cursor c = db.rawQuery("SELECT idFuncao, dsFuncao FROM funcoes ORDER BY idFuncao", null)) {
            while (c.moveToNext()) {
                Funcao x = new Funcao();
                x.id = c.getInt(0);
                x.descricao = c.getString(1);
                lista.add(x);
            }
        }
        return lista;
    }

    public boolean salvar(Funcao x) {
        ContentValues cv = new ContentValues();
        cv.put("dsFuncao", x.descricao);
        if (x.id == 0) {
            return db.insert("funcoes", null, cv) != -1;
        }
        return db.update("funcoes", cv, "idFuncao = ?", new String[]{String.valueOf(x.id)}) > 0;
    }

    public void excluir(int id) {
        db.delete("funcoes", "idFuncao = ?", new String[]{String.valueOf(id)});
    }
}
