package com.example.viewpageproject.data

import com.example.viewpageproject.R

class WisataDataResource {
    fun loadWisata(): List<wisata> {
        return listOf(
            wisata(1, R.string.alunalunmalang, R.drawable.alunalunmalang),
            wisata(2, R.string.bromo, R.drawable.bromo),
            wisata(3, R.string.balekambang, R.drawable.balekambang),
            wisata(4, R.string.candinjago, R.drawable.candinjago),
            wisata(5, R.string.cobanrondo, R.drawable.cobanrondo),
            wisata(6, R.string.kampungwanawarni, R.drawable.kampungwarnawarni),
            wisata(7, R.string.musiumangkut, R.drawable.musiumangkut),
            wisata(8, R.string.musiumbrawijaya, R.drawable.musiumbrawijaya),
            wisata(9, R.string.sumbermaron, R.drawable.sumbermaron),
            wisata(10, R.string.tigawarna, R.drawable.tigawarna)
        )
    }
}