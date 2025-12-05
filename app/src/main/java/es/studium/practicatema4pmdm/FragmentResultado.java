package es.studium.practicatema4pmdm;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class FragmentResultado extends Fragment {


    public static FragmentResultado newInstance(String nombre, String sexo, String raza, String profesion) {
        FragmentResultado fragment = new FragmentResultado();
        Bundle args = new Bundle();
        args.putString("nombre", nombre);
        args.putString("sexo", sexo);
        args.putString("raza", raza);
        args.putString("profesion", profesion);
        fragment.setArguments(args);
        return fragment;
    }


    private String nombre, sexo, raza, profesion;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_resultado, container, false);

        // Recuperar datos
        if (getArguments() != null) {
            nombre = getArguments().getString("nombre");
            sexo = getArguments().getString("sexo");
            raza = getArguments().getString("raza");
            profesion = getArguments().getString("profesion");
        }

        ImageView imgPersonaje = view.findViewById(R.id.imgResultado);
        TextView txtNombre = view.findViewById(R.id.txtNombreResultado);
        TextView txtVida = view.findViewById(R.id.txtVida);
        TextView txtMagia = view.findViewById(R.id.txtMagia);
        TextView txtFuerza = view.findViewById(R.id.txtFuerza);
        TextView txtVelocidad = view.findViewById(R.id.txtVelocidad);

        Button btnVolver = view.findViewById(R.id.btnVolver);


        btnVolver.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (getActivity() != null) {


                    android.content.Intent intent = new android.content.Intent(getActivity(), MainActivity.class);
                    getActivity().startActivity(intent);
                    getActivity().finish();
                }
            }
        });

        // Mostrar nombre
        txtNombre.setText("Nombre: " + nombre);

        // ASIGNAR IMAGEN
        String nombreArchivo = raza.toLowerCase() + "_" + profesion.toLowerCase() + "_" + sexo.toLowerCase();
        nombreArchivo = nombreArchivo.replace(" ", "_"); // Por si hay espacios

        int idImagen = getResources().getIdentifier(nombreArchivo, "drawable", getActivity().getPackageName());

        if (idImagen != 0) {
            imgPersonaje.setImageResource(idImagen);
        } else {
            imgPersonaje.setImageResource(R.drawable.elfo_arquero_hombre);
        }

        // ESTADÍSTICAS ALEATORIAS
        txtVida.setText("Vida: " + ((int)(Math.random() * 100)));
        txtMagia.setText("Magia: " + (int)(Math.random() * 10));
        txtFuerza.setText("Fuerza: " + ((int)(Math.random() * 20)));
        txtVelocidad.setText("Velocidad: " + ((int)(Math.random() * 5)));

        return view;
    }
}
