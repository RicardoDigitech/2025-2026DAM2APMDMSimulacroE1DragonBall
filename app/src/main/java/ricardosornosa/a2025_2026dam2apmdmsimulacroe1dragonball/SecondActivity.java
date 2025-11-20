package ricardosornosa.a2025_2026dam2apmdmsimulacroe1dragonball;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SecondActivity extends AppCompatActivity {

    private TextView lblDistancia;
    private TextView lblResultado;
    private Button btnDevolver;

    private int distancia;
    private String destino;
    private float resultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        inicializarVistas();


        Intent intent = getIntent();
        Bundle bundle = intent.getExtras();
        if (bundle != null) {
            distancia = bundle.getInt(getString(R.string.key_distancia));
            destino = bundle.getString(getString(R.string.key_destino));

            destino = destino.toLowerCase();
            destino = destino.replace(" ", "");

            switch (destino) {
                case "vueltasdenubevoladora":
                    resultado = distancia / 50f;
                    break;
                case "saltosinstantaneos":
                case "saltosinstantáneos":
                    resultado = distancia / 10000f;
                    break;
                case "zenkaimetros":
                case "zenkai-metros":
                    resultado = distancia * 1000f;
                    break;
                default:
                    break;
            }

            lblDistancia.setText(String.valueOf(distancia));
            lblResultado.setText(String.valueOf(resultado));
        }

        btnDevolver.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intentDevolver = new Intent();
                Bundle bundleDevolver = new Bundle();
                bundleDevolver.putFloat(getString(R.string.key_resultado), resultado);
                intentDevolver.putExtras(bundleDevolver);

                setResult(RESULT_OK, intentDevolver);
                finish();
            }
        });
    }

    private void inicializarVistas() {
        lblDistancia = findViewById(R.id.lblDistanciaSecond);
        lblResultado = findViewById(R.id.lblResultadoSecond);
        btnDevolver = findViewById(R.id.btnDevolverSecond);
    }
}