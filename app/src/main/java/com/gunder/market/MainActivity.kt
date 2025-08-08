package com.gunder.market

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.gunder.market.component.BottomBar
import com.gunder.market.component.MainBannerVertical
import com.gunder.market.component.MainBottomCategory
import com.gunder.market.component.MainCardCategory
import com.gunder.market.component.MainImageCategory
import com.gunder.market.component.MainTopBar
import com.gunder.market.component.MainTopCategory
import com.gunder.market.component.TopMenu
import com.gunder.market.model.dummyListBanner
import com.gunder.market.model.dummyListBottomCategory
import com.gunder.market.model.dummyListCardForYou
import com.gunder.market.model.dummyListTopCategory
import com.gunder.market.model.dummyListTopMenu
import com.gunder.market.ui.theme.MarketTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MarketTheme {
                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    MarketApp()
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MarketApp(modifier: Modifier = Modifier) {
    Scaffold(bottomBar = {BottomBar()}) {
        padding ->
        Column(
            modifier = modifier
                .verticalScroll(rememberScrollState())
                .padding(padding)
        ) {
            MainTopBar()
            MainTopMenu()
            TopCategory()
            CardCategory()
            BottomCategory()
            MainImageCategory()
            MainCardBannerVertical()
        }
    }


}

@Composable
fun MainTopMenu(modifier: Modifier = Modifier) {
    LazyRow(modifier.padding(4.dp)) {
        items(dummyListTopMenu){
            TopMenu(listTopMenu = it)
        }
    }
}

@Composable
fun TopCategory(modifier: Modifier = Modifier) {
    LazyRow(
    ) {
        items(dummyListTopCategory){
            MainTopCategory(listTopCategory = it)
        }
    }
}

@Composable
fun CardCategory(modifier: Modifier = Modifier) {
    LazyRow(
        modifier.padding(),
        horizontalArrangement = Arrangement.spacedBy(8.dp )
    ) {
        items(dummyListBanner){
            MainCardCategory(listBanner = it)
        }
    }
}

@Composable
fun MainCardBannerVertical(modifier: Modifier = Modifier) {
    LazyRow(
        contentPadding = PaddingValues(start = 16.dp),
    ) {
        items(dummyListCardForYou){
            MainBannerVertical(listBanner = it)
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun MainCardBannerVerticalPreview() {
    MainCardBannerVertical()
}



@Preview
@Composable
private fun CardCategoryPreview() {
    MarketTheme {
        CardCategory()
    }
}

@Preview(showBackground = true)
@Composable
private fun TopCategoryPreview() {
    MarketTheme {
        TopCategory()
    }
}

@Composable
fun BottomCategory(modifier: Modifier = Modifier) {
    LazyRow(
    ) {
        items(dummyListBottomCategory){
            MainBottomCategory(listCategory = it)
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun BottomCategoryPreview() {
    MarketTheme {
        BottomCategory()
    }
}

@Preview(showBackground = true)
@Composable
private fun MainTopMenuPreview() {
    MarketTheme {
        MainTopMenu()
    }
}

@Preview(device = Devices.DEFAULT, showBackground = true)
@Composable
fun MarketAppPreview() {
    MarketTheme {
        MarketApp()
    }
}