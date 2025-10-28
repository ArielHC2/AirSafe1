package com.example.airsafeeva0212

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.SeekBar
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.google.firebase.database.FirebaseDatabase

class Fragment_Programar : Fragment() {

    private lateinit var seekBarCO: SeekBar
    private lateinit var textNivelCO: TextView
    private lateinit var guardarButton: Button
    private var limiteCO: Int = 0

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_programar, container, false)

        // Inicializar vistas
        seekBarCO = view.findViewById(R.id.seekBarCO)
        textNivelCO = view.findViewById(R.id.textNivelCO)
        guardarButton = view.findViewById(R.id.guardarLimiteButton)

        // Actualizar texto al mover el SeekBar
        seekBarCO.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                textNivelCO.text = "Nivel de CO: $progress ppm"
                limiteCO = progress
            }

            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })

        // Guardar valor seleccionado en Firebase
        guardarButton.setOnClickListener {
            val database = FirebaseDatabase.getInstance()
            val reference = database.getReference("limiteCO")
            reference.setValue(limiteCO)
                .addOnSuccessListener {
                    Toast.makeText(context, "Límite guardado: $limiteCO ppm", Toast.LENGTH_SHORT).show()
                }
                .addOnFailureListener {
                    Toast.makeText(context, "Error al guardar límite", Toast.LENGTH_SHORT).show()
                }
        }

        return view
    }
}
