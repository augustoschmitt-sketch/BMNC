package com.bmnc.balanca.util;

import android.content.Context;
import android.database.Cursor;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.widget.Toast;

import java.security.MessageDigest;

public class Util {

    public static final int AZUL = Color.parseColor("#0D6EFD");
    public static final int VERDE = Color.parseColor("#198754");
    public static final int VERMELHO = Color.parseColor("#DC3545");
    public static final int CINZA = Color.parseColor("#6C757D");

    public static int dp(Context c, float valor) {
        return Math.round(valor * c.getResources().getDisplayMetrics().density);
    }

    public static void msg(Context c, String texto) {
        Toast.makeText(c, texto, Toast.LENGTH_SHORT).show();
    }

    public static GradientDrawable forma(Context c, int cor, float raioDp) {
        GradientDrawable g = new GradientDrawable();
        g.setColor(cor);
        g.setCornerRadius(dp(c, raioDp));
        return g;
    }

    public static GradientDrawable circulo(int cor) {
        GradientDrawable g = new GradientDrawable();
        g.setShape(GradientDrawable.OVAL);
        g.setColor(cor);
        return g;
    }

    public static String texto(Cursor c, int coluna) {
        return c.isNull(coluna) ? "" : c.getString(coluna);
    }

    public static String hash(String senha) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] bytes = md.digest(senha.getBytes("UTF-8"));
            StringBuilder sb = new StringBuilder();
            for (byte b : bytes) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (Exception e) {
            return senha;
        }
    }

    public static String dataBr(String iso) {
        if (iso == null) return "";
        String[] p = iso.split("-");
        if (p.length != 3) return "";
        return p[2] + "/" + p[1] + "/" + p[0];
    }
}
