package com.example.viewpageproject.components

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import com.example.viewpageproject.data.City

@Composable
fun CityList(citylist: List<City>) {
    LazyColumn {
        items(citylist) {City ->
            CityCard(City)
        }
    }
}