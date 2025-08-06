package com.gunder.market.component


import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.gunder.market.model.ListBanner
import com.gunder.market.ui.theme.MarketTheme
import com.gunder.market.R

@Composable
fun MainCardCategory(modifier: Modifier = Modifier,listBanner: ListBanner) {
    Card(
        modifier
            .widthIn(175.dp)
            .padding(start = 15.dp, top = 8.dp, bottom = 8.dp)
            .heightIn(48.dp),
        RoundedCornerShape(8.dp)
    ) {
        Image(painterResource(listBanner.imgBanner),"")
    }
}

@Preview()
@Composable
private fun MainCardCategoryPreview() {
    MarketTheme {
        MainCardCategory(listBanner = ListBanner(R.drawable.banner1))
    }
}