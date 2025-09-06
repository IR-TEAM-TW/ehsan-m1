package ir.ehsannarmani.taiwan_camp_m1.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import ir.ehsannarmani.taiwan_camp_m1.pages.ArtistsPage
import ir.ehsannarmani.taiwan_camp_m1.pages.ExhibitPage
import ir.ehsannarmani.taiwan_camp_m1.pages.ExplorePage
import ir.ehsannarmani.taiwan_camp_m1.pages.HomePage
import ir.ehsannarmani.taiwan_camp_m1.pages.TicketingPage
import kotlinx.serialization.Serializable


enum class Routes(val route:String){
    Home("home"),
    Artists("artists"),
    Explore("explore"),
    Ticketing("ticketing"),
    Exhibit("Exhibit")
}

@Composable
fun Navigation(modifier: Modifier) {
    val navController = LocalNav.current
    NavHost(
        modifier = modifier,
        navController = navController,
//        startDestination = Routes.Home.route
        startDestination = Routes.Ticketing.route
    ){
        composable(Routes.Home.route){
            HomePage()
        }
        composable(Routes.Explore.route){
            ExplorePage()
        }
        composable(Routes.Artists.route){
            ArtistsPage()
        }
        composable(Routes.Exhibit.route){
            ExhibitPage()
        }
        composable(Routes.Ticketing.route){
            TicketingPage()
        }
    }
}
val LocalNav = staticCompositionLocalOf<NavHostController> { error("") }