package com.mateus_dias.calculadora_imc;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Screen2 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.i("Ciclo de Vida", getLocalClassName() + ".onCreate() chamado.");
        setContentView(R.layout.activity_screen2);

        display_info();
    }

    @SuppressLint({"DefaultLocale", "SetTextI18n"})
    public void display_info(){
        TextView name_view = (TextView) findViewById(R.id.txt_e1);
        TextView age_view = (TextView) findViewById(R.id.txt_e2);
        TextView weight_view = (TextView) findViewById(R.id.txt_e3);
        TextView height_view = (TextView) findViewById(R.id.txt_e4);
        TextView imc_view = (TextView) findViewById(R.id.txt_e5);
        TextView classification_view = (TextView) findViewById(R.id.txt_e6);

        Intent it = getIntent();
        Bundle params = it.getExtras();

        assert params != null;
        String name = params.getString("name");
        int age = params.getInt("age");
        double weight = params.getDouble("weight");
        double height = params.getDouble("height");

        double imc = calculate_imc(weight, height);

        int imc_formatted = (int) Math.round(imc * 10);
        String classification = classify_imc(imc_formatted);

        name_view.setText(name);
        age_view.setText(age + " " + getString(R.string.years_old));
        weight_view.setText(weight + " " + getString(R.string.kilograma_simbol));
        height_view.setText(height + " " + getString(R.string.meter_simbol));
        imc_view.setText(String.format("%.1f", imc) + " " + getString(R.string.imc_measurement));
        classification_view.setText(classification);

    }

    private double calculate_imc(double weight, double height){
        return weight/(height*height);
    }

    private String classify_imc(int imc){
        if(imc < 185) {
            return "Abaixo do Peso";
        }else if (imc < 250){
            return "Saudável";
        } else if (imc < 300) {
            return "Sobrepeso";
        } else if (imc < 350) {
            return "Obesidade Grau I";
        } else if (imc < 400) {
            return "Obesidade Grau II (severa)";
        }else
            return "Obesidade Grau III (mórbida)";
    }

    public void back_to_main(View view){
        Intent it = new Intent(this, MainActivity.class);
        startActivity(it);
        finish();
    }

    protected void onStart(){
        super.onStart();
        Log.i("Ciclo de Vida", getLocalClassName() + ".onStart() chamado.");
    }

    protected void onResume(){
        super.onResume();
        Log.i("Ciclo de Vida", getLocalClassName() + ".onResume() chamado.");
    }

    protected void onPause(){
        super.onPause();
        Log.i("Ciclo de Vida", getLocalClassName() + ".onPause() chamado.");
    }

    protected void onStop(){
        super.onStop();
        Log.i("Ciclo de Vida", getLocalClassName() + ".onStop() chamado.");
    }

    protected void onDestroy(){
        super.onDestroy();
        Log.i("Ciclo de Vida", getLocalClassName() + ".onDestroy() chamado.");
    }

    protected void onRestart(){
        super.onRestart();
        Log.i("Ciclo de Vida", getLocalClassName() + ".onRestart() chamado.");
    }
}