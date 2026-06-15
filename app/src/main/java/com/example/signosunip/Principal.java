package com.example.signosunip;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;

public class Principal extends AppCompatActivity {

    private Spinner spinnerDia;
    private Spinner spinnerMes;
    private Button enviar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_principal);

        // Vincula aos Spinners da tela
        // A classe R é a intermediária entre o Java e o XML
        spinnerDia = findViewById(R.id.spinnerDia);
        spinnerMes = findViewById(R.id.spinnerMes);
        enviar = findViewById(R.id.buttonEnviar);

        // Popula os spinners utilizando um ArrayAdpater
        ArrayAdapter<CharSequence> adapterDia = ArrayAdapter.createFromResource(this, R.array.dias, android.R.layout.simple_spinner_item);

        ArrayAdapter<CharSequence> adapterMes = ArrayAdapter.createFromResource(this, R.array.meses, android.R.layout.simple_spinner_item);

        // Define o layout dropdown dos spinners
        adapterDia.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        adapterMes.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

        // Seta o adapter aos spinners
        spinnerDia.setAdapter(adapterDia);
        spinnerMes.setAdapter(adapterMes);

        /* Trata o evento de selecionar o spinner dia para validar a data.
         É necessário implementar os dois métodos da interface AdapterView.OnItemSelectedListener() */

        spinnerDia.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                validarData();
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }

        });

        spinnerMes.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                validarData();
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });

        // Vincula ao botão da tela
        enviar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                // Indice do item selecionado
                int posicaoDia = spinnerDia.getSelectedItemPosition();
                int posicaoMes = spinnerMes.getSelectedItemPosition();

                posicaoDia++;
                posicaoMes++;

                // Instância a classe Interpretador de Signo
                InterpretadorSigno interpretador = new InterpretadorSigno();

                Signo signoResultado = interpretador.interpretar(posicaoDia, posicaoMes);

                // Grava o resultado no Bundle
                Bundle args = new Bundle();
                args.putSerializable("resultado", signoResultado);

                // Intent compartilha dados entre telas
                Intent intent = new Intent(Principal.this, Resultado.class);
                intent.putExtra("signo", args);

                // Passa o resultado do Principal para o Resultado
                startActivity(intent);

            }
        });
    }

    // Um método private para validar Data
    private void validarData() {
        int dia = spinnerDia.getSelectedItemPosition();
        int mes = spinnerMes.getSelectedItemPosition();

        dia++;
        mes++;

        if(dia > 29 && mes == 2) {
            spinnerDia.setSelection(28);
        } else if((mes == 4 || mes == 6 || mes == 9 || mes == 11) && (dia > 30)) {
            spinnerDia.setSelection(29);
        }

        System.out.println("dia " + spinnerDia.getSelectedItem());
        System.out.println("mês " + spinnerMes.getSelectedItem());

    }
}