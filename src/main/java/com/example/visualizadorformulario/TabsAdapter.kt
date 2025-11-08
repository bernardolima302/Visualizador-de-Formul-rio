package com.example.visualizadorformulario

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter

class TabsAdapter(activity: FragmentActivity) : FragmentStateAdapter(activity) {

    override fun getItemCount(): Int {
        return 2 // Duas abas: Cadastro e Visualização
    }

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> CadastroFragment() // Seu fragmento de cadastro
            1 -> VisualizacaoFragment() // Seu fragmento de visualização
            else -> throw IllegalArgumentException("Posição inválida")
        }
    }
}
