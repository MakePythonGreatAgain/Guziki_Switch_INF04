package com.example.myapplication;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private Button WsteczButton;
    private Button NastepnyButton;
    private View MainLayout;

    private ImageView imageView;

    private Button SwitchButton;

    int IndeksObrazu = 0;

    private final int[] imageArray= new int[]
            {
                    R.drawable.kot1,
                    R.drawable.kot2,
                    R.drawable.kot3,
                    R.drawable.kot4
            };


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.mainlayout), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        if(savedInstanceState != null)
        {
            IndeksObrazu = savedInstanceState.getInt("obraz", 0);
        }

        WsteczButton = findViewById(R.id.WsteczButton);
        NastepnyButton = findViewById(R.id.NastepnyButton);
        imageView = findViewById(R.id.Obraz);
        SwitchButton = findViewById(R.id.buttonSwitch);
        MainLayout = findViewById(R.id.mainlayout);

        NastepnyButton.setOnClickListener(view -> {
            IndeksObrazu++;
        });
        WsteczButton.setOnClickListener(view -> {
            IndeksObrazu--;
        });
        SwitchButton.setOnClickListener(view -> {
            MainLayout.setBackgroundColor(Color.BLUE);

        });


    }
}