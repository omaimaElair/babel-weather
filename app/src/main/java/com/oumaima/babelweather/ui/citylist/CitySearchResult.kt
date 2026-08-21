package com.oumaima.babelweather.ui.citylist

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.oumaima.babelweather.domain.model.City
import com.oumaima.babelweather.ui.theme.SecondaryText

@Composable
fun CitySearchResult(
    city: City,
    onAdd: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = city.name,
                fontWeight = FontWeight.SemiBold
            )

            Text(
                text = listOfNotNull(
                    city.admin,
                    city.country
                ).joinToString(", "),
                color = SecondaryText
            )
        }

        TextButton(
            onClick = onAdd
        ) {
            Text("Add")
        }
    }
}