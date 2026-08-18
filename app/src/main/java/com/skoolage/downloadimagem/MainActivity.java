package com.skoolage.downloadimagem;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainActivity extends AppCompatActivity {

    private EditText edtURL;
    private ProgressBar pgbDownload;
    private Button btnBaixar;
    private ImageView imgFoto;

    // Executar a tarefa fora da thread principal
    private final ExecutorService executor =
            Executors.newSingleThreadExecutor();

    private final Handler handler =
            new Handler(Looper.getMainLooper());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        edtURL = findViewById(R.id.edtUrl);
        btnBaixar = findViewById(R.id.btnBaixar);
        pgbDownload = findViewById(R.id.pgbDownload);
        imgFoto = findViewById(R.id.imgFoto);

        btnBaixar.setOnClickListener(v -> baixarImagem());
    }

    private void baixarImagem() {

        String endereco = edtURL.getText().toString().trim();

        if (endereco.isEmpty()) {
            Toast.makeText(
                    this,
                    "Informe o endereço de uma imagem!",
                    Toast.LENGTH_LONG
            ).show();

            return;
        }

        pgbDownload.setVisibility(View.VISIBLE);
        btnBaixar.setEnabled(false);

        executor.execute(() -> {

            Bitmap bmp = Auxiliar.baixarImagem(endereco);

            handler.post(() -> {

                pgbDownload.setVisibility(View.GONE);
                btnBaixar.setEnabled(true);

                if (bmp != null) {
                    imgFoto.setImageBitmap(bmp);
                } else {
                    Toast.makeText(
                            this,
                            "Erro ao baixar imagem",
                            Toast.LENGTH_LONG
                    ).show();
                }

            });
        });
    }
}