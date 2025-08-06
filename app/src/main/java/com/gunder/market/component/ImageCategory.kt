package com.gunder.market.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.gunder.market.ui.theme.MarketTheme
import com.gunder.market.R

@Composable
fun MainImageCategory(modifier: Modifier = Modifier) {
    Column(
        modifier
            .fillMaxWidth()
            .padding(16.dp),
        Arrangement.Center,
        Alignment.CenterHorizontally
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            modifier = modifier.padding(8.dp)
        ) {
            Card(shape = RoundedCornerShape(8.dp)) {
                Image(painterResource(R.drawable.banner_horizontal_1),"")
            }
            Card(shape = RoundedCornerShape(8.dp)) {
                Image(painterResource(R.drawable.banner_horizontal_2),"")
            }
        }
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            modifier = modifier.padding(8.dp)
        ) {
            Card(shape = RoundedCornerShape(8.dp)) {
                Image(painterResource(R.drawable.banner_horizontal_3),"")
            }
            Card(shape = RoundedCornerShape(8.dp)) {
                Image(painterResource(R.drawable.banner_horizontal_4),"")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun MainImageCategoryPreview() {
    MarketTheme {
        MainImageCategory()
    }
}