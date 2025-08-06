package com.gunder.market.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.gunder.market.model.ListBottomCategory
import com.gunder.market.ui.theme.MarketTheme
import com.gunder.market.R
@Composable
fun MainBottomCategory(modifier: Modifier = Modifier,listCategory: ListBottomCategory) {
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Image(
            painterResource(listCategory
                .imgBottomCategory),
            "",
            modifier.size(40.dp)
        )
        Text(
            stringResource(listCategory
                .txtBottomCategory
            ),
            fontSize = 12.sp
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun MainBottomCategoryPreview() {
    MarketTheme {
        MainBottomCategory(listCategory = ListBottomCategory(R.drawable.play,R.string.txt_category_sport))
    }
}