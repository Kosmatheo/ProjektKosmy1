package com.example.kartkowka;

import android.os.Bundle;
import android.os.PersistableBundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class MainActivity extends AppCompatActivity {
    private ImageView obraz;
    private TextView liczbaPolubow;
    private Button Polub;
    private Button Losuj;
    private ArrayList<Koty> Lista = new ArrayList<>();
    private int r;
    private int aktualnyKot = 0;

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
        obraz = findViewById(R.id.obraz);
        liczbaPolubow = findViewById(R.id.lpolub);
        Polub = findViewById(R.id.polub);
        Losuj = findViewById(R.id.losuj);



        Lista.add(new Koty(
                R.drawable.nekoluga , 0
        ));
        Lista.add(new Koty(
                R.drawable.titancat , 0
        ));
        Lista.add(new Koty(
                R.drawable.axecat , 0
        ));
        Lista.add(new Koty(
                R.drawable.kot1 , 0
        ));
        Random random = new Random();
        if(savedInstanceState != null){
            aktualnyKot = savedInstanceState.getInt("aktualnyKot");
            obraz.setImageResource(Lista.get(aktualnyKot).getObraz());
        }
        Polub.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Lista.get(aktualnyKot).setLpolubien(Lista.get(aktualnyKot).getLpolubien()+1);
                        liczbaPolubow.setText("Liczba polubień: "+Lista.get(aktualnyKot).getLpolubien());
                    }
                }
        );
        Losuj.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        r = aktualnyKot;
                        do {
                            aktualnyKot = random.nextInt(4);
                        }while(aktualnyKot == r);
                        obraz.setImageResource(Lista.get(aktualnyKot).getObraz());
                        liczbaPolubow.setText("Liczba polubień: "+Lista.get(aktualnyKot).getLpolubien());
                    }
                }
        );

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt("aktualnyKot" , aktualnyKot);
    }
}