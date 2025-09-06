package ir.ehsannarmani.taiwan_camp_m1.pages

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ir.ehsannarmani.taiwan_camp_m1.R
import ir.ehsannarmani.taiwan_camp_m1.components.LocalNav
import ir.ehsannarmani.taiwan_camp_m1.components.Routes
import ir.ehsannarmani.taiwan_camp_m1.ui.theme.background
import ir.ehsannarmani.taiwan_camp_m1.ui.theme.optima
import ir.ehsannarmani.taiwan_camp_m1.ui.theme.playfair
import ir.ehsannarmani.taiwan_camp_m1.ui.theme.primary

enum class Tabs {
    Artists, Artworks
}

@Composable
fun ArtistsPage(modifier: Modifier = Modifier) {

    val artists = remember {
        buildList {
            add(
                Artist(
                    picture = R.drawable.leonardo_da_vinci,
                    name = "Leonardo da Vinci",
                    years = "1452 - 1519",
                    arts = listOf(
                        Artist.Art(
                            photo = R.drawable.mona_lisa,
                            shape = CircleShape
                        ),
                        Artist.Art(
                            photo = R.drawable.lady_ermine,
                            shape = RoundedCornerShape(
                                bottomEndPercent = 100,
                                bottomStartPercent = 100
                            )
                        ),
                        Artist.Art(
                            photo = R.drawable.litta_madonna,
                            shape = RoundedCornerShape(0)
                        ),
                    )
                )
            )
            add(
                Artist(
                    picture = R.drawable.michelangelo,
                    name = "Michelangelo",
                    years = "1475 - 1564",
                    arts = listOf(
                        Artist.Art(
                            photo = R.drawable.david,
                            shape = RoundedCornerShape(
                                bottomEndPercent = 100,
                                bottomStartPercent = 100
                            )
                        ),
                        Artist.Art(
                            photo = R.drawable.torment_of_saint_anthony,
                            shape = CircleShape
                        ),
                        Artist.Art(
                            photo = R.drawable.delphic_sibyl,
                            shape = RoundedCornerShape(
                                topStartPercent = 100,
                                topEndPercent = 100
                            )
                        ),
                    )
                )
            )
            add(
                Artist(
                    picture = R.drawable.gustav_klimt,
                    name = "Gustav Klimt",
                    years = "(1862 - 1918",
                    arts = listOf(
                        Artist.Art(
                            photo = R.drawable.the_kiss,
                            shape = RoundedCornerShape(
                                topEndPercent = 100,
                                topStartPercent = 100
                            )
                        ),
                        Artist.Art(
                            photo = R.drawable.adele_bloch_bauer,
                            shape = RoundedCornerShape(0)
                        ),
                        Artist.Art(
                            photo = R.drawable.lady_with_fan,
                            shape = CircleShape
                        ),
                    )
                )
            )
        }
    }

    Box(Modifier.fillMaxSize()) {
        Column {
            repeat(5) {
                Row(
                    Modifier
                        .fillMaxWidth()
                        .weight(1f)
                ) {
                    repeat(5) {
                        Image(
                            painter = painterResource(R.drawable.background),
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .fillMaxHeight()
                                .weight(1f),
                            contentDescription = null
                        )
                    }
                }
            }
        }
        Column(modifier = Modifier
            .padding()
            .verticalScroll(rememberScrollState())) {
            Spacer(Modifier.height(32.dp))
            val horizPadding = 22.dp
            Column(modifier = Modifier.padding(horizontal = horizPadding)) {
                Text(
                    "Explore the art of",
                    fontFamily = playfair,
                    fontSize = 25.sp,
                    color = background
                )
                Text("Renaissance", fontFamily = playfair, color = primary, fontSize = 35.sp)
                Spacer(Modifier.height(16.dp))
                SearchBox()
                Spacer(Modifier.height(16.dp))
            }
            Spacer(Modifier.height(12.dp))
            Tabs()
            Spacer(Modifier.height(6.dp))
            Column(modifier = Modifier) {
                artists.forEachIndexed { index, artist ->
                    val avatar: @Composable () -> Unit = {
                        Image(
                            painter = painterResource(artist.picture),
                            contentScale = ContentScale.Crop,
                            contentDescription = null,
                            modifier = Modifier
                                .size(60.dp)
                                .clip(CircleShape)
                        )
                    }
                    val reverse = index % 2 == 0
                    Row(
                        modifier = Modifier.padding(horizPadding).fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = if (reverse) Arrangement.Start else Arrangement.End

                    ) {
                        if (reverse) {
                            avatar()
                            Spacer(Modifier.width(10.dp))
                        }
                        Column(
                            modifier = Modifier,
                            verticalArrangement = Arrangement.spacedBy(4.dp),
                            horizontalAlignment = if(reverse) Alignment.Start else Alignment.End
                        ) {
                            Text(
                                text = artist.name,
                                fontSize = 18.sp,
                                color = background,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = artist.years,
                                color = Color.DarkGray,
                                fontSize = 14.sp,
                                fontFamily = optima
                            )
                        }
                        if (!reverse) {
                            Spacer(Modifier.width(10.dp))
                            avatar()
                        }
                    }
                    Spacer(Modifier.height(4.dp))
                    val nav = LocalNav.current

                    LazyRow(
                        contentPadding = PaddingValues(horizontal = horizPadding),
                        horizontalArrangement = Arrangement.spacedBy(22.dp),
                        reverseLayout = !reverse
                    ) {
                        items(artist.arts.run {
                            if (!reverse) reversed() else this
                        }) { art ->
                            Image(
                                painter = painterResource(art.photo),
                                contentDescription = null,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .width(120.dp)
                                    .height(150.dp)
                                    .clip(art.shape)
                                    .clickable {
                                        if(index == 0){
                                            nav.navigate(Routes.Exhibit.route)
                                        }
                                    }
                            )
                        }
                    }
                    Spacer(Modifier.height(16.dp))
                }
            }
        }
    }
}

@Composable
fun Tabs(modifier: Modifier = Modifier) {
    val currentTab = remember { mutableStateOf(Tabs.Artists) }
    Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
        HorizontalDivider(color = Color.DarkGray, modifier = Modifier.align(Alignment.BottomCenter))
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Tabs.entries.forEach { tab ->
                val isSelected = tab == currentTab.value
                Box(
                    modifier = Modifier
                        .width(IntrinsicSize.Max)
                        .clickable {
                            currentTab.value = tab
                        }
                ) {
                    Text(
                        modifier = Modifier.padding(vertical = 8.dp),
                        text = tab.name,
                        color = if (isSelected) primary else Color.DarkGray,
                        fontSize = 18.sp,
                    )
                    if (isSelected) {
                        HorizontalDivider(
                            color = primary,
                            modifier = Modifier.align(Alignment.BottomCenter),
                            thickness = 3.dp
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun SearchBox(modifier: Modifier = Modifier) {
    val query = remember { mutableStateOf("") }
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, Color.DarkGray)
            .padding(horizontal = 12.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            painter = painterResource(R.drawable.search),
            contentDescription = null,
            modifier = Modifier.size(20.dp),
            tint = Color.DarkGray
        )
        BasicTextField(

            value = query.value,
            onValueChange = {
                query.value = it
            },
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            singleLine = true,
            decorationBox = {
                if (query.value.isEmpty()) {
                    Text("Type to search", fontFamily = playfair, color = Color.DarkGray)
                }
                it()
            }
        )
        Icon(
            painter = painterResource(R.drawable.crop_free),
            contentDescription = null,
            modifier = Modifier.size(20.dp),
            tint = Color.DarkGray
        )
    }
}

data class Artist(
    val picture: Int,
    val name: String,
    val years: String,
    val arts: List<Art>
) {
    data class Art(
        val photo: Int,
        val shape: Shape
    )
}
