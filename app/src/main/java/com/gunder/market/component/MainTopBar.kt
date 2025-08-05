package com.gunder.market.component


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.KeyboardArrowDown
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.Menu
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.ShoppingCart
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.gunder.market.ui.theme.MarketTheme
import com.gunder.market.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainTopBar(modifier: Modifier = Modifier) {
    Column(modifier.padding(16.dp)) {
        Row(
             modifier
                .width(intrinsicSize =  IntrinsicSize.Min),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            OutlinedTextField(
                modifier = modifier.widthIn(min = 225.dp),
                value = "",
                onValueChange = {},
                leadingIcon = {
                    Icon(Icons.Outlined.Search,"")
                },
                placeholder = {
                    Text("Search Here")
                }
            )
            Icon(
                Icons
                    .Outlined
                    .Email,"",
                modifier.size(24.dp)
            )
            Icon(
                Icons
                    .Outlined
                    .ShoppingCart,"",
                modifier.size(24.dp)
            )
            Icon(
                Icons
                    .Outlined
                    .Notifications,"",
                modifier.size(24.dp)
            )
            Icon(
                Icons
                    .Outlined
                    .Menu,"",
                modifier.size(24.dp)
            )
        }
        Row(modifier.padding(top = 5.dp), Arrangement.spacedBy(5.dp),Alignment.CenterVertically) {
            Icon(Icons.Outlined.LocationOn,"", modifier.size(18.dp))
            Text(stringResource(R.string.txt_dummy_address), fontSize = 12.sp)
            Text(stringResource(R.string.txt_dummy_username), fontSize = 12.sp, fontWeight = FontWeight.Bold)
            Icon(Icons.Outlined.KeyboardArrowDown,"", modifier.size(18.dp))
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun MainTopBarPreview() {
    MarketTheme {
        MainTopBar()
    }
}