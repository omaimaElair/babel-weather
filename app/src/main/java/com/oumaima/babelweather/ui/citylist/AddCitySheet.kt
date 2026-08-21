package com.oumaima.babelweather.ui.citylist

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.oumaima.babelweather.domain.model.City
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddCitySheet(
    query: String,
    searchState: GeoUiState,
    onQueryChanged: (String) -> Unit,
    onAddCity: (City) -> Unit,
    onDismiss: () -> Unit
) {
    ModalBottomSheet(
        onDismissRequest = onDismiss
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {

            Text(
                text = "Add city",
                fontSize = 22.sp,
                fontWeight = FontWeight.SemiBold
            )

            Spacer(Modifier.height(12.dp))

            OutlinedTextField(
                value = query,
                onValueChange = onQueryChanged,
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                placeholder = {
                    Text("Search city")
                }
            )

            Spacer(Modifier.height(12.dp))

            when (searchState) {

                GeoUiState.Idle -> Unit

                GeoUiState.Loading -> {
                    CircularProgressIndicator(
                        modifier = Modifier.align(Alignment.CenterHorizontally)
                    )
                }

                GeoUiState.Error -> {
                    Text("Unable to search cities")
                }

                is GeoUiState.Success -> {
                    LazyColumn {
                        items(
                            items = searchState.cities,
                            key = { it.id }
                        ) { city ->

                            CitySearchResult(
                                city = city,
                                onAdd = {
                                    onAddCity(city)
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}