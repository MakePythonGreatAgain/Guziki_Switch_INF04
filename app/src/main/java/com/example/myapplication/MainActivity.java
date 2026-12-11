package com.example.myapplication;

import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private Button WsteczButton;
    private Button NastepnyButton;
    private View MainLayout;

    private ImageView imageView;

    private Switch SwitchButton;
    private EditText NumberObraz;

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
        NumberObraz = findViewById(R.id.NumberObraz);
        NumberObraz.addTextChangedListener(
                new TextWatcher() {
                    @Override
                    public void afterTextChanged(Editable editable) {

                    }

                    @Override
                    public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                    }

                    @Override
                    public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                        Toast.makeText(MainActivity.this, ""+charSequence.toString(), Toast.LENGTH_SHORT).show();

                        if (!charSequence.toString().equals("")){
                            String numerTekstowo = charSequence.toString();
                            int numer = Integer.parseInt(numerTekstowo);
                            if (numer > 0 && numer <= 4){
                                imageView.setImageResource(imageArray[numer - 1]);
                            }

                        }

                    }
                }
        );

        NastepnyButton.setOnClickListener(view -> {
            if (IndeksObrazu >= imageArray.length - 1){

                IndeksObrazu = 0;
            }
            else {
                IndeksObrazu++;
            }
            imageView.setImageResource(imageArray[IndeksObrazu]);
        });
        WsteczButton.setOnClickListener(view -> {
            if(IndeksObrazu <= 0)
            {
                IndeksObrazu = imageArray.length - 1;
            }
            else {
                IndeksObrazu--;
            }
            imageView.setImageResource(imageArray[IndeksObrazu]);

        });
        SwitchButton.setOnCheckedChangeListener(
                new CompoundButton.OnCheckedChangeListener() {
                    @Override
                    public void onCheckedChanged(@NonNull CompoundButton compoundButton, boolean b) {
                        if (b)
                        {
                            MainLayout.setBackgroundColor(Color.rgb(3,20,100));
                        }
                        else {
                            MainLayout.setBackgroundColor(Color.rgb(48, 91, 76));
                        }
                    }
                }
        );

    }
    private int imageArray(int IndeksObraz)
    {
        return 0;
    }
}