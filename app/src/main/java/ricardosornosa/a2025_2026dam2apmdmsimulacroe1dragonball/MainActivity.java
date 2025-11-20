package ricardosornosa.a2025_2026dam2apmdmsimulacroe1dragonball;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText txtDistancia;
    EditText txtDestino;
    Button btnEnviar;
    TextView lblResultado;
    ActivityResultLauncher<Intent> launcher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inicializarVistas();
        inicializarLaunchers();

        btnEnviar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String distanciaS = txtDistancia.getText().toString();
                String destino = txtDestino.getText().toString();

                if (!distanciaS.isEmpty() && !destino.isEmpty()) {
                    int distancia = Integer.parseInt(distanciaS);

                    Intent intent = new Intent(
                            MainActivity.this,
                            SecondActivity.class
                    );
                    Bundle bundle = new Bundle();
                    bundle.putInt(getString(R.string.key_distancia), distancia);
                    bundle.putString(getString(R.string.key_destino), destino);
                    intent.putExtras(bundle);

                    launcher.launch(intent);
                }
            }
        });
    }

    private void inicializarLaunchers() {
        launcher = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback<ActivityResult>() {
            @Override
            public void onActivityResult(ActivityResult o) {
                if (o.getResultCode() == RESULT_OK) {
                    if (o.getData() != null) {
                        Intent intent = o.getData();
                        Bundle bundle = intent.getExtras();
                        if (bundle != null) {
                            float resultado = bundle.getFloat(getString(R.string.key_resultado));
                            lblResultado.setText(String.valueOf(resultado));
                            Toast.makeText(
                                    MainActivity.this,
                                    "¡Esfera detectada en el planeta Namek!",
                                    Toast.LENGTH_SHORT).show();
                        }
                    }
                }
            }
        });
    }

    private void inicializarVistas() {
        txtDistancia = findViewById(R.id.txtDistanciaMain);
        txtDestino = findViewById(R.id.txtDestinoMain);
        btnEnviar = findViewById(R.id.btnEnviarMain);
        lblResultado = findViewById(R.id.lblResultadoMain);
    }
}