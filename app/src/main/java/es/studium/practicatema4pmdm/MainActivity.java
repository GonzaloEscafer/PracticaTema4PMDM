package es.studium.practicatema4pmdm;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.WindowCompat;

public class MainActivity extends AppCompatActivity implements OnInterface {

    Button btnComenzar;

    // Variables para almacenar los datos de los diálogos
    private String nombreSeleccionado = "";
    private String sexoSeleccionado = "";
    private String razaSeleccionada = "";
    private String profesionSeleccionada = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Compatibilidad edge-to-edge
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        setContentView(R.layout.activity_main);

        // Ajuste de padding según las barras del sistema
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), new androidx.core.view.OnApplyWindowInsetsListener() {
            @Override
            public WindowInsetsCompat onApplyWindowInsets(View v, WindowInsetsCompat insets) {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                return insets;
            }
        });

        btnComenzar = findViewById(R.id.btnComenzar);
        btnComenzar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Abrir el primer diálogo (nombre)
                DialogoNombre dialogoNombre = new DialogoNombre();
                dialogoNombre.setCancelable(false);
                dialogoNombre.show(getSupportFragmentManager(), "DialogoNombre");
            }
        });
    }


    @Override
    public void onNombre(String nombre) {
        this.nombreSeleccionado = nombre;
        Toast.makeText(this, "Nombre: " + nombre, Toast.LENGTH_SHORT).show();

        // Abrir el diálogo de sexo después de recibir el nombre
        DialogoSexo dialogoSexo = new DialogoSexo();
        dialogoSexo.setCancelable(false);
        dialogoSexo.show(getSupportFragmentManager(), "DialogoSexo");
    }

    @Override
    public void onSexo(String sexo) {
        this.sexoSeleccionado = sexo;
        Toast.makeText(this, "Sexo: " + sexo, Toast.LENGTH_SHORT).show();

        // Abrir el diálogo de raza después de recibir el sexo
        DialogoRaza dialogoRaza = new DialogoRaza();
        dialogoRaza.setCancelable(false);
        dialogoRaza.show(getSupportFragmentManager(), "DialogoRaza");
    }

    @Override
    public void onRaza(String raza) {
        this.razaSeleccionada = raza;
        Toast.makeText(this, "Raza: " + raza, Toast.LENGTH_SHORT).show();

        // Abrir el diálogo de profesión después de recibir la raza
        DialogoProfesion dialogoProfesion = new DialogoProfesion();
        dialogoProfesion.setCancelable(false);
        dialogoProfesion.show(getSupportFragmentManager(), "DialogoProfesion");
    }

    @Override
    public void onProfesion(String profesion) {
        this.profesionSeleccionada = profesion;

        FragmentResultado fragment = FragmentResultado.newInstance(
                nombreSeleccionado,
                sexoSeleccionado,
                razaSeleccionada,
                profesionSeleccionada
        );

        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.main, fragment)
                .commit();
    }


}