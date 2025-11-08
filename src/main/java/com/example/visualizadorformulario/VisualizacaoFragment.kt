package com.example.visualizadorformulario

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels

class VisualizacaoFragment : Fragment(R.layout.fragment_visualizacao) {

    private val sharedViewModel: SharedViewModel by activityViewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val textNome = view.findViewById<TextView>(R.id.text_nome)
        val textEmail = view.findViewById<TextView>(R.id.text_email)
        val textTelefone = view.findViewById<TextView>(R.id.text_telefone)

        sharedViewModel.nome.observe(viewLifecycleOwner) { nome ->
            textNome.text = nome ?: "---" // Exibe "---" se for nulo
        }

        sharedViewModel.email.observe(viewLifecycleOwner) { email ->
            textEmail.text = email ?: "---"
        }

        sharedViewModel.telefone.observe(viewLifecycleOwner) { telefone ->
            textTelefone.text = telefone ?: "---"
        }
    }
}