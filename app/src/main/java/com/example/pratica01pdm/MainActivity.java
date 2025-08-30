package com.example.pratica01pdm;

import android.os.Bundle;


import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RatingBar;
import android.widget.Spinner;
import android.widget.Toast;


import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    public Spinner spinnerRestaurant;
    public RatingBar avaliacaoEstrelas;
    public EditText comentarioEdit;
    public Button botaoEnviar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        spinnerRestaurant = findViewById(R.id.spinnerRestaurant);
        avaliacaoEstrelas = findViewById(R.id.avaliacaoEstrelas);
        comentarioEdit = findViewById(R.id.comentarioEdit);
        botaoEnviar = findViewById(R.id.botaoEnviar);

        String[] restaurantes = {

                "SushiPorto",
                "Heverton Sushiman",
                "Sushiyaki",
                "D+ Sushi",
                "Sushilândia",
                "Porto Norte Sushi",
                "PothNorth Sushi"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_item, restaurantes
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

        spinnerRestaurant.setAdapter(adapter);


        botaoEnviar.setOnClickListener(v -> {
            int pos = spinnerRestaurant.getSelectedItemPosition();
            float estrelas = avaliacaoEstrelas.getRating();
            String comentario = comentarioEdit.getText().toString().trim();

            String nome = spinnerRestaurant.getSelectedItem().toString();
            String msg = "OK! " + nome + " recebeu " + (int) estrelas + "★"
                    + (comentario.isEmpty() ? "" : "\nComentário: " + comentario);
            Toast.makeText(this, msg, Toast.LENGTH_LONG).show();

            spinnerRestaurant.setSelection(0);
            avaliacaoEstrelas.setRating(0f);
            comentarioEdit.setText("");
        });



    }
}