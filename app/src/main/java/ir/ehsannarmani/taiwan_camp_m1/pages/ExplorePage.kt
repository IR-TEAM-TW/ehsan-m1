package ir.ehsannarmani.taiwan_camp_m1.pages

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ir.ehsannarmani.taiwan_camp_m1.R
import ir.ehsannarmani.taiwan_camp_m1.components.LocalNav
import ir.ehsannarmani.taiwan_camp_m1.components.Routes
import ir.ehsannarmani.taiwan_camp_m1.ui.theme.background
import ir.ehsannarmani.taiwan_camp_m1.ui.theme.optima
import ir.ehsannarmani.taiwan_camp_m1.ui.theme.playfair
import ir.ehsannarmani.taiwan_camp_m1.ui.theme.primary
import ir.ehsannarmani.taiwan_camp_m1.ui.theme.primaryLight

val lightBackground = Color(0xff333333)

@Composable
fun ExplorePage(modifier: Modifier = Modifier) {
    val nav = LocalNav.current
    Column(modifier=Modifier.padding(bottom = 24.dp)) {
        Column(modifier=Modifier.padding(top = 16.dp, start = 22.dp)) {
            Text(
                text = "Explore",
                color = primaryLight,
                fontSize = 30.sp,
                fontFamily = playfair
            )
            Spacer(Modifier.height(12.dp))
            HorizontalDivider()
        }
        Spacer(Modifier.height(12.dp))
        Column(modifier=Modifier.padding(horizontal = 22.dp).fillMaxSize(), verticalArrangement = Arrangement.Center) {
            Row(
                modifier=Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Upcoming Event",
                    fontSize = 27.sp
                )
                TextButton(onClick = {
                    nav.navigate(Routes.Ticketing.route)
                }, colors = ButtonDefaults.textButtonColors(
                    contentColor = Color.White
                )) {
                    Text(
                        text = "Tickets",
                        fontFamily = playfair,
                    )
                    Spacer(Modifier.width(4.dp))
                    Icon(
                        painter = painterResource(R.drawable.chevron_right),
                        contentDescription = null,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
            Spacer(Modifier.height(8.dp))
            Column(
                modifier=Modifier
                    .clip(RoundedCornerShape(10.dp))
                    .background(lightBackground)
            ) {
                Image(
                    painter = painterResource(R.drawable.renaissance),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier=Modifier.fillMaxWidth().height(250.dp)
                )
                Row(modifier=Modifier.fillMaxWidth().padding(horizontal = 22.dp, vertical = 22.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(22.dp)) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("10", fontSize = 24.sp, fontWeight = FontWeight.Bold)
                        Text("OCT", fontFamily = optima)
                    }
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text(
                            text = "Renaissance Exhibition",
                            fontSize = 25.sp
                        )
                        Column(modifier=Modifier.padding(start = 8.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                                Text(
                                    text = "9:00 AM",
                                )
                                Icon(
                                    painter = painterResource(R.drawable.arrow_right_alt),
                                    contentDescription = null,
                                    modifier = Modifier.size(20.dp)
                                )
                                Text(
                                    text = "6:00 PM",
                                )
                            }
                            Text(
                                text = "Indulge in the rich tapestry of Renaissance art",
                                textDecoration = TextDecoration.Underline,
                                color = primary
                            )
                            Text(
                                text = "+33 (0)1 23 45 67 89",
                                textDecoration = TextDecoration.Underline,
                            )
                        }
                    }
                }
                Box(modifier = Modifier.fillMaxWidth().height(65.dp)
                    .background(primary)
                    .clickable {
                        nav.navigate(Routes.Artists.route)
                    }
                    , contentAlignment = Alignment.Center){
                    Text("Visit Gallery", fontSize = 18.sp,color = background)
                }
            }
        }
    }
}