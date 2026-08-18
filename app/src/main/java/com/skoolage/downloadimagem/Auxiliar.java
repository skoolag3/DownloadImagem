package com.skoolage.downloadimagem;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;

import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;

public class Auxiliar {

    public static Bitmap baixarImagem(String endereco) {
        try {
            URL url = new URL(endereco);
            URLConnection conexao = url.openConnection();

            conexao.setConnectTimeout(10000);
            conexao.setReadTimeout(10000);

            try (InputStream entrada = conexao.getInputStream()) {
                return BitmapFactory.decodeStream(entrada);
            }

        } catch (Exception e) {
            return null;
        }
    }
}