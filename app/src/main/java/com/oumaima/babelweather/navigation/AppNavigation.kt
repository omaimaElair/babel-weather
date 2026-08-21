package com.oumaima.babelweather.navigation


import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.oumaima.babelweather.ui.citylist.CityListScreen
import com.oumaima.babelweather.ui.details.WeatherDetailScreen
import kotlinx.serialization.Serializable

@Serializable
object CityList

@Serializable
data class ForeCastDetails(val cityId: Int)

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = CityList) {
        composable<CityList> {
            CityListScreen{
                navController.navigate(ForeCastDetails(it))
            }
        }
        composable<ForeCastDetails>{
            WeatherDetailScreen()
        }
    }
}


