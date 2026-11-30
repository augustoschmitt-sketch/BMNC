package com.bmnc.balanca.dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.bmnc.balanca.modelo.Engenheiro;
import com.bmnc.balanca.util.Util;

import java.util.ArrayList;
import java.util.List;

public class DaoEngenheiros {

    private final SQLiteDatabase db;

    public DaoEngenheiros(Context c) {
        db = BancoHelper.get(c).getWritableDatabase();
    }

    public List<Engenheiro> listar() {
        List<Engenheiro> lista = new ArrayList<>();
        try (Cursor c = db.rawQuery("SELECT idEngenheiro, dsNome, nrCREA, dtAdmissao FROM engenheiros ORDER BY idEngenheiro", null)) {
            while (c.moveToNext()) {
                Engenheiro e = new Engenheiro();
                e.id = c.getInt(0);
                e.nome = c.getString(1);
                e.crea = c.getString(2);
                e.admissao = Util.texto(c, 3);
                lista.add(e);
            }
        }
        return lista;
    }

    public boolean salvar(Engenheiro e) {
        ContentValues cv = new ContentValues();
        cv.put("dsNome", e.nome);
        cv.put("nrCREA", e.crea);
        cv.put("dtAdmissao", e.admissao);
        if (e.id == 0) {
            return db.insert("engenheiros", null, cv) != -1;
        }
        return db.update("engenheiros", cv, "idEngenheiro = ?", new String[]{String.valueOf(e.id)}) > 0;
    }

    public void excluir(int id) {
        db.execSQL("UPDATE obras SET idEngenheiro = 0 WHERE idEngenheiro = ?", new Object[]{id});
        db.delete("engenheiros", "idEngenheiro = ?", new String[]{String.valueOf(id)});
    }
}
