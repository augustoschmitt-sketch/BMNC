package com.bmnc.balanca.modelo;

public class Linha {
    public int id;
    public String titulo;
    public String detalhe;
    public Object dado;

    public Linha(int id, String titulo, String detalhe, Object dado) {
        this.id = id;
        this.titulo = titulo;
        this.detalhe = detalhe;
        this.dado = dado;
    }
}
