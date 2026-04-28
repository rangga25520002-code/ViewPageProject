package com.example.viewpageproject.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.viewpageproject.data.WisataDataResource


@Composable
fun WisataList(modifier: Modifier = Modifier) {
    val wisataList = WisataDataResource().loadWisata()

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(wisataList) { wisata ->
            WisataCard(wisata = wisata)
        }
    }
}