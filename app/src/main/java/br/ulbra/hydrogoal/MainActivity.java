package br.ulbra.hydrogoal;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etPeso, etIdade, etAgua;
    RadioButton rbSedentario, rbModerado, rbIntenso;
    Button btnCalcular;
    TextView txtResultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etPeso = findViewById(R.id.etPeso);
        etIdade = findViewById(R.id.etIdade);
        etAgua = findViewById(R.id.etAgua);

        rbSedentario = findViewById(R.id.rbSedentario);
        rbModerado = findViewById(R.id.rbModerado);
        rbIntenso = findViewById(R.id.rbIntenso);

        btnCalcular = findViewById(R.id.btnCalcular);
        txtResultado = findViewById(R.id.txtResultado);

        btnCalcular.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String pesoTexto = etPeso.getText().toString();
                String idadeTexto = etIdade.getText().toString();
                String aguaTexto = etAgua.getText().toString();

                if (pesoTexto.isEmpty() || idadeTexto.isEmpty() || aguaTexto.isEmpty()) {
                    txtResultado.setText("Preencha todos os campos!");
                    return;
                }

                double peso = Double.parseDouble(pesoTexto);
                int idade = Integer.parseInt(idadeTexto);
                int agua = Integer.parseInt(aguaTexto);

                if (peso <= 0 || idade <= 0) {
                    txtResultado.setText("Peso e idade devem ser maiores que 0.");
                    return;
                }

                int extra = 0;

                if (rbModerado.isChecked()) {
                    extra = 300;
                }

                if (rbIntenso.isChecked()) {
                    extra = 600;
                }

                double consumoTotal = (peso * 35) + extra;

                double restante = consumoTotal - agua;

                txtResultado.setText(
                        "Meta diária: " + consumoTotal + " ml\n\n" +
                                "Faltam: " + restante + " ml"
                );

            }
        });

    }
}