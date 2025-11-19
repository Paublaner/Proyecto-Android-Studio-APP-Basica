package com.example.u2s1;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Context;
import android.content.SharedPreferences;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    // Declaración de los botones
    Button btconex;
    Button btsensor;
    Button btguardar;
    Button btcargar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // Carga el diseño de la pantalla

        // Vincula cada botón del layout con su variable
        btconex = findViewById(R.id.btconex);
        btsensor = findViewById(R.id.btsensor);
        btguardar = findViewById(R.id.btguardar);
        btcargar = findViewById(R.id.btcargar);

        // Asigna el mismo listener a todos los botones (usa onClick)
        btconex.setOnClickListener(this);
        btsensor.setOnClickListener(this);
        btguardar.setOnClickListener(this);
        btcargar.setOnClickListener(this);

        // Muestra una página web dentro del WebView
        WebView webView = findViewById(R.id.webView);
        webView.loadUrl("https://www.google.com/");
    }

    // Comprueba si el dispositivo tiene conexión a Internet
    public static boolean hayConectividad(Context context) {
        // Obtiene el servicio de conectividad del sistema
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService(Context.CONNECTIVITY_SERVICE);

        // Verifica si existe una red activa y si está conectada
        if (connectivityManager != null) {
            NetworkInfo activeNetwork = connectivityManager.getActiveNetworkInfo();
            return activeNetwork != null && activeNetwork.isConnected();
        }
        return false; // Si no hay red o el servicio no existe
    }

    // Comprueba si el dispositivo tiene un sensor de temperatura ambiente
    public static boolean haySensor(Context context){
        SensorManager sensorManager = (SensorManager) context.getSystemService(Context.SENSOR_SERVICE);
        // Retorna true si el sensor existe, false si no
        return sensorManager.getDefaultSensor(Sensor.TYPE_AMBIENT_TEMPERATURE) != null;
    }

    @Override
    public void onClick(View v) {
        // Detecta cuál botón fue presionado
        if (v.getId() == R.id.btconex) {
            // Llama a la función hayConectividad() y muestra un mensaje según el resultado
            if (hayConectividad(this)) {
                Toast.makeText(this, "Hay conexión a Internet", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "No hay conexión a Internet", Toast.LENGTH_SHORT).show();
            }
        }

        if(v.getId() == R.id.btsensor){
            // Llama a haySensor() para saber si existe el termómetro
            if(haySensor(this)){
                Toast.makeText(this, "Hay termómetro",Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "No hay termómetro", Toast.LENGTH_SHORT).show();
            }
        }

        if(v.getId() == R.id.btguardar){
            // Accede a las preferencias compartidas (modo privado)
            SharedPreferences sharedPreferences = getPreferences(Context.MODE_PRIVATE);
            SharedPreferences.Editor editor = sharedPreferences.edit();

            // Obtiene el texto del campo EditText
            EditText nombre = findViewById(R.id.nombre);
            editor.putString("Nombre", nombre.getText().toString());

            // Guarda la información y muestra un mensaje de confirmación
            if(editor.commit()){
                Toast.makeText(this, "Se guardó la información", Toast.LENGTH_SHORT).show();
                nombre.setText("");
            } else {
                Toast.makeText(this, "No se ha guardado la información", Toast.LENGTH_SHORT).show();
            }
        }

        if(v.getId() == R.id.btcargar){
            // Recupera los datos guardados en SharedPreferences
            SharedPreferences sharedPreferences = getPreferences(Context.MODE_PRIVATE);
            String datos = sharedPreferences.getString("Nombre", "");

            // Muestra el dato guardado en el EditText
            EditText nombre = findViewById(R.id.nombre);
            nombre.setText(datos);
        }
    }
}