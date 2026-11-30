package com.bmnc.balanca.dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.bmnc.balanca.modelo.Obra;
import com.bmnc.balanca.util.Util;

import java.util.ArrayList;
import java.util.List;

public class DaoObras {

    private final SQLiteDatabase db;

    public DaoObras(Context c) {
        db = BancoHelper.get(c).getWritableDatabase();
    }

    public List<Obra> listar() {
        List<Obra> lista = new ArrayList<>();
        String sql = "SELECT o.idObra, o.Descricao, o.dtInicio, o.dtFim, o.idEngenheiro, e.dsNome "
                + "FROM obras o LEFT JOIN engenheiros e ON e.idEngenheiro = o.idEngenheiro "
                + "ORDER BY o.idObra";
        try (Cursor c = db.rawQuery(sql, null)) {
            while (c.moveToNext()) {
                Obra o = new Obra();
                o.id = c.getInt(0);
                o.descricao = c.getString(1);
                o.inicio = Util.texto(c, 2);
                o.fim = Util.texto(c, 3);
                o.idEngenheiro = c.getInt(4);
                o.nomeEngenheiro = Util.texto(c, 5);
                lista.add(o);
            }
        }
        return lista;
    }

    public boolean salvar(Obra o) {
        ContentValues cv = new ContentValues();
        cv.put("Descricao", o.descricao);
        cv.put("dtInicio", o.inicio);
        cv.put("dtFim", o.fim);
        cv.put("idEngenheiro", o.idEngenheiro);
        if (o.id == 0) {
            return db.insert("obras", null, cv) != -1;
        }
        return db.update("obras", cv, "idObra = ?", new String[]{String.valueOf(o.id)}) > 0;
    }

    public void excluir(int id) {
        db.delete("obras", "idObra = ?", new String[]{String.valueOf(id)});
    }
}
