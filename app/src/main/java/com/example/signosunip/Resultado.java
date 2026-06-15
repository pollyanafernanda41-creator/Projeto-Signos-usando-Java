package com.example.signosunip;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Resultado extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_resultado);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Bundle args = getIntent().getBundleExtra("signo");

        if (args != null) {

            // Pega o Signo enviado pela tela Principal
            Signo signoRecebido = (Signo) args.getSerializable("resultado");

            // Atribui o identificador numérico da imagem
            int imageResource = getResources().getIdentifier(signoRecebido.getImagem(), null, getPackageName());

            // Pega o recurso da pasta Drawable
            Drawable res = ContextCompat.getDrawable(getApplicationContext(), imageResource);

            // Vincula a imagem da tela
            ImageView imageSigno = (ImageView) findViewById(R.id.imgSigno);
            // Seta a nova imagem
            imageSigno.setImageDrawable(res);

            // Vincula os TextFields da tela
            TextView resultado = (TextView) findViewById(R.id.textSigno);
            TextView datas = (TextView) findViewById(R.id.textData);

            // Seta o texto dos TextFields a partir do código Java
            resultado.setText(signoRecebido.getNome());
            datas.setText("de " + signoRecebido.getDiaInicio() + "/" + signoRecebido.getMesInicio() +
                    " até " + signoRecebido.getDiaFim() + "/" + signoRecebido.getMesFim());



            // Referência o botão Voltar da View ao código Java
            Button voltar = (Button) findViewById(R.id.buttonVoltar);
            voltar.setOnClickListener(new View.OnClickListener() {
                public void onClick(View view) {
                    // o método finish finaliza a Activity
                    finish();
                }
            });
        }
    }
}
