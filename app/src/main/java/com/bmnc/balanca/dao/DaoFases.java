package com.bmnc.balanca.dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.bmnc.balanca.modelo.Fase;

import java.util.ArrayList;
import java.util.List;

public class DaoFases {

    private final SQLiteDatabase db;

    public DaoFases(Context c) {
        db = BancoHelper.get(c).getWritableDatabase();
    }

    public List<Fase> listar() {
        List<Fase> lista = new ArrayList<>();
        try (Cursor c = db.rawQuery("SELECT idFase, dsFase FROM fases ORDER BY idFase", null)) {
            while (c.moveToNext()) {
                Fase x = new Fase();
                x.id = c.getInt(0);
                x.descricao = c.getString(1);
                lista.add(x);
            }
        }
        return lista;
    }

    public boolean salvar(Fase x) {
        ContentValues cv = new ContentValues();
        cv.put("dsFase", x.descricao);
        if (x.id == 0) {
            return db.insert("fases", null, cv) != -1;
        }
        return db.update("fases", cv, "idFase = ?", new String[]{String.valueOf(x.id)}) > 0;
    }

    public void excluir(int id) {
        db.delete("fases", "idFase = ?", new String[]{String.valueOf(id)});
    }
}
