package com.example.viewpageproject.pager

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import com.example.viewpageproject.components.CityList
import com.example.viewpageproject.data.CityDataResaurce

@Composable

fun CityApp() {
    Column {
        CityTabCarousel()
        CityList(citylist = CityDataResaurce().loadCities())
    }
}