package com.bmnc.balanca.dao;

import android.content.Context;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.bmnc.balanca.util.Util;

public class BancoHelper extends SQLiteOpenHelper {

    private static BancoHelper instancia;

    public static synchronized BancoHelper get(Context c) {
        if (instancia == null) {
            instancia = new BancoHelper(c.getApplicationContext());
        }
        return instancia;
    }

    private BancoHelper(Context c) {
        super(c, "bmnc.db", null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE usuarios (idUsuario INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "Nome TEXT NOT NULL, Email TEXT NOT NULL UNIQUE, Senha TEXT NOT NULL)");
        db.execSQL("CREATE TABLE engenheiros (idEngenheiro INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "dsNome TEXT NOT NULL, nrCREA TEXT NOT NULL, dtAdmissao TEXT)");
        db.execSQL("CREATE TABLE funcoes (idFuncao INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "dsFuncao TEXT NOT NULL)");
        db.execSQL("CREATE TABLE fases (idFase INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "dsFase TEXT NOT NULL)");
        db.execSQL("CREATE TABLE obras (idObra INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "Descricao TEXT NOT NULL, dtInicio TEXT, dtFim TEXT, idEngenheiro INTEGER DEFAULT 0)");

        db.execSQL("INSERT INTO usuarios (Nome, Email, Senha) VALUES "
                + "('Usuario Teste', 'teste@email.com.br', '" + Util.hash("123456") + "')");
        db.execSQL("INSERT INTO engenheiros (dsNome, nrCREA, dtAdmissao) VALUES "
                + "('Fabian', 'FSA123423', '2026-11-05'), "
                + "('Flavio', '13131313', '2026-08-25'), "
                + "('Martin Biehl', '68', '2026-11-05'), "
                + "('Luiza', '222222222', '2026-09-10')");
        db.execSQL("INSERT INTO funcoes (dsFuncao) VALUES ('Limpeza'), ('Pedreiro'), ('Eletricista')");
        db.execSQL("INSERT INTO fases (dsFase) VALUES ('Fundação'), ('Estrutura'), ('Acabamento')");
        db.execSQL("INSERT INTO obras (Descricao, dtInicio, dtFim, idEngenheiro) VALUES "
                + "('Casa Residencial', '2026-03-01', '2026-09-30', 1), "
                + "('Rua Principal', '2026-05-10', '2026-12-20', 1), "
                + "('Prédio Comercial', '2026-06-01', '', 2), "
                + "('Reforma da Escola', '2026-08-15', '', 3)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int antiga, int nova) {
        db.execSQL("DROP TABLE IF EXISTS usuarios");
        db.execSQL("DROP TABLE IF EXISTS engenheiros");
        db.execSQL("DROP TABLE IF EXISTS funcoes");
        db.execSQL("DROP TABLE IF EXISTS fases");
        db.execSQL("DROP TABLE IF EXISTS obras");
        onCreate(db);
    }

    public int contar(String tabela) {
        return (int) DatabaseUtils.queryNumEntries(getReadableDatabase(), tabela);
    }
}
