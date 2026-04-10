package com.mateus_dias.calculadora_imc;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.security.InvalidParameterException;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.i("Ciclo de Vida", getLocalClassName() + ".onCreate() chamado.");
        setContentView(R.layout.activity_main);
    }

    public void generate_report(View view){
        EditText name = (EditText) findViewById(R.id.edt1);
        EditText age = (EditText) findViewById(R.id.edt2);
        EditText weight = (EditText) findViewById(R.id.edt3);
        EditText height = (EditText) findViewById(R.id.edt4);
        Intent it = new Intent(this, Screen2.class);
        Bundle params = new Bundle();

        try {
            if(name.getText().toString().isEmpty() || age.getText().toString().isEmpty() ||
                    weight.getText().toString().isEmpty() || height.getText().toString().isEmpty())
                throw new RuntimeException("Preencha todos os campos!");

            int age_value = Integer.parseInt(age.getText().toString());
            double weight_value = Double.parseDouble((weight.getText().toString()));
            double height_value = Double.parseDouble((height.getText().toString()));

            if(!input_valid(age_value, weight_value, height_value))
                throw new InvalidParameterException("Idade, Peso e Altura devem ser > 0.");

            params.putString("name", name.getText().toString());
            params.putInt("age", Integer.parseInt(age.getText().toString()));
            params.putDouble("weight", Double.parseDouble((weight.getText().toString())));
            params.putDouble("height", Double.parseDouble((height.getText().toString())));

            it.putExtras(params);
            startActivity(it);

            finish();
        }catch (Exception e){
            TextView error = (TextView) findViewById(R.id.error_msg);
            error.setText(e.getMessage());
        }
    }

    private boolean input_valid(int age, double weight, double height){
        return age > 0 && !(weight <= 0.0) && !(height <= 0.0);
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