package com.example.airsafeeva0212

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.google.firebase.database.*

class Fragment_Historial : Fragment() {

    private lateinit var database: DatabaseReference
    private lateinit var textUltimoDato: TextView

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_historial, container, false)

        // Referencia al TextView
        textUltimoDato = view.findViewById(R.id.textUltimoDato)

        // Configurar referencia a Firebase para datos del sensor
        database = FirebaseDatabase.getInstance().getReference("sensorData")

        // Leer datos en tiempo real desde Firebase
        database.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                if (!snapshot.exists()) {
                    textUltimoDato.text = "Sin datos disponibles"
                    return
                }

                var analogico = 0
                var fechaDato = "-"

                for (dataSnapshot in snapshot.children) {
                    // Leer solo el dato analógico y la fecha
                    analogico = dataSnapshot.child("analogico").getValue(Int::class.java) ?: 0
                    fechaDato = dataSnapshot.child("fecha").getValue(String::class.java) ?: "-"
                }

                // Mostrar los datos en la interfaz
                textUltimoDato.text = "Valor analógico: ${analogico}\nFecha: ${fechaDato}"
            }

            override fun onCancelled(error: DatabaseError) {
                Log.e("Firebase", "Error al leer datos: ${error.message}")
            }
        })

        return view
    }
}
