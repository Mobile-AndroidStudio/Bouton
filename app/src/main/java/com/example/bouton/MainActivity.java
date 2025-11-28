package com.example.bouton;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import com.example.bouton.R;

public class MainActivity extends AppCompatActivity {

    TextView txtAffichage;
    EditText editSaisie;
    Button btnAfficher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtAffichage = findViewById(R.id.txtAffichage);
        editSaisie    = findViewById(R.id.editSaisie);
        btnAfficher   = findViewById(R.id.btnAfficher);

        // Listner OnClick par instanciation anonyme (comme demandé)
        btnAfficher.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                // 1) Récupérer le texte saisi
                String texte = editSaisie.getText().toString();

                // 2) Affichage dans le TextView
                txtAffichage.setText(texte);

                // 3) Modifier le texte du bouton après le clic
                btnAfficher.setText("Déjà cliqué !");
            }
        });
    }
}
