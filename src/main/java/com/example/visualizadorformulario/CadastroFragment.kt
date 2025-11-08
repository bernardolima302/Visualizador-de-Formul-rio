package com.example.visualizadorformulario

import android.os.Bundle
import android.view.View
import android.widget.EditText
import androidx.core.widget.addTextChangedListener
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels

class CadastroFragment : Fragment(R.layout.fragment_cadastro) {

    private val sharedViewModel: SharedViewModel by activityViewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val editNome = view.findViewById<EditText>(R.id.edit_nome)
        val editEmail = view.findViewById<EditText>(R.id.edit_email)
        val editTelefone = view.findViewById<EditText>(R.id.edit_telefone)

        editNome.addTextChangedListener {
            sharedViewModel.nome.value = it.toString()
        }

        editEmail.addTextChangedListener {
            sharedViewModel.email.value = it.toString()
        }

        editTelefone.addTextChangedListener {
            sharedViewModel.telefone.value = it.toString()
        }
    }
}
