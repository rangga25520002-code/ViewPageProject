    package com.example.viewpageproject.pager


    import androidx.compose.foundation.layout.fillMaxSize
    import androidx.compose.foundation.layout.padding
    import androidx.compose.foundation.pager.HorizontalPager
    import androidx.compose.foundation.pager.rememberPagerState
    import androidx.compose.material3.Text
    import androidx.compose.runtime.Composable
    import androidx.compose.ui.Modifier
    import androidx.compose.ui.unit.dp
    import com.example.viewpageproject.components.CityList
    import com.example.viewpageproject.components.WisataList
    import com.example.viewpageproject.data.CityDataResaurce

    @Composable
    fun CityTabCarousel() {
        val pagerState = rememberPagerState( pageCount = { 3 })

        HorizontalPager(
            state = pagerState,
            modifier = Modifier.fillMaxSize()
        ) { page ->
            when (page) {
                0 -> {
                    Text(
                        text = "This is our Favorite City",
                        modifier = Modifier.padding(16.dp)
                    )
                }
                1 -> {
                    CityList(citylist = CityDataResaurce().loadCities())
                }
                2 -> {
                    WisataList()
                }
            }
        }
    }