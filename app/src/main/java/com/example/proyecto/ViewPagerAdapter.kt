package com.example.proyecto
import androidx.fragment.app.FragmentActivity
import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter

class ViewPagerAdapter(fragmentActivity: FragmentActivity):
FragmentStateAdapter(fragmentActivity){

    // bnumero de pesta;as
    override fun getItemCount(): Int =3

    // navegacion de los fragmentos
    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0-> Feacmento1()
            1-> Fracmento2()
            3-> Fracmento3()
            else -> Feacmento1()
        }
    }
}