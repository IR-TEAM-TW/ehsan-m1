package ir.ehsannarmani.taiwan_camp_m1.pages

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.util.lerp
import com.google.gson.Gson
import com.google.gson.annotations.SerializedName
import com.google.gson.reflect.TypeToken
import ir.ehsannarmani.taiwan_camp_m1.R
import ir.ehsannarmani.taiwan_camp_m1.ui.theme.background
import ir.ehsannarmani.taiwan_camp_m1.ui.theme.optima
import ir.ehsannarmani.taiwan_camp_m1.ui.theme.primary
import kotlin.math.absoluteValue

@Composable
fun ExhibitPage(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val items = remember {
        context.resources.openRawResource(R.raw.artworks)
            .bufferedReader()
            .readText()
            .let {
                val token = object : TypeToken<List<Exhibit>>() {}
                Gson().fromJson(it, token)
            }
            .mapIndexed { index, exhibit ->
                val img = when (index) {
                    0 -> R.drawable.mona_lisa
                    1 -> R.drawable.lady_ermine
                    2 -> R.drawable.litta_madonna
                    else -> error("")
                }
                exhibit.copy(image = img)
            }
    }
    val pagerState = rememberPagerState(initialPage = 1) { items.count() }
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        HorizontalPager(
            state = pagerState,
            contentPadding = PaddingValues(horizontal = 42.dp)
        ) {
            val fraction = (pagerState.currentPage - it) + pagerState.currentPageOffsetFraction
            val reverse = it % 2 != 0
            val shape = when {
                reverse -> RoundedCornerShape(topEndPercent = 100, topStartPercent = 100)
                else -> RoundedCornerShape(bottomEndPercent = 100, bottomStartPercent = 100)
            }
            val item = items[it]
            Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                Column(
                    modifier = Modifier
                        .height(430.dp)
                        .width(270.dp)
                        .graphicsLayer {
                            val rotation = lerp(
                                start = 0f,
                                stop = 10f,
                                fraction = fraction
                            )
                            rotationZ = -rotation
                        }
                        .clip(shape)

                ) {
                    val details: @Composable () -> Unit = {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(primary)
                                .padding(horizontal = 22.dp, vertical = 12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column {
                                Text(
                                    text = item.title,
                                    color = background,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 18.sp
                                )
                                Text(
                                    text = item.years+", "+item.bornAt,
                                    color = Color.DarkGray,
                                    fontSize = 14.sp
                                )
                            }
                            IconButton(
                                onClick = {},
                                colors = IconButtonDefaults.iconButtonColors(
                                    containerColor = background
                                )
                            ) {
                                Icon(
                                    painter = painterResource(R.drawable.arrow_outward),
                                    contentDescription = null,
                                    tint = Color.White,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }
                    }
                    if (!reverse) {
                        details()
                    }
                    Image(
                        painter = painterResource(item.image),
                        contentScale = ContentScale.Crop,
                        contentDescription = null,
                        modifier = Modifier
                            .fillMaxSize()
                            .weight(1f)
                    )
                    if (reverse) {
                        details()
                    }
                }
            }
        }
        Spacer(Modifier.height(42.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 48.dp)
        ) {
            Image(
                painter = painterResource(R.drawable.quote),
                contentScale = ContentScale.Crop,
                contentDescription = null,
                colorFilter = ColorFilter.tint(Color(0xff333333)),
                modifier = Modifier
                    .size(50.dp)
                    .align(Alignment.TopStart)
                    .offset(-16.dp, -24.dp)
            )
            Box(
                modifier = Modifier

                    .fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                items.map { it.comment }.forEachIndexed { index, text ->
                    val pageOffset =
                        (pagerState.currentPage - index) + pagerState.currentPageOffsetFraction

                    val alpha = (1f - (pageOffset.absoluteValue).coerceIn(0f, 1f))
                    val distance = with(LocalDensity.current) { 20.dp.toPx() }
                    val translationY = when {
                        pageOffset > 0 -> pageOffset * distance
                        else -> pageOffset * -distance
                    }
                    Text(
                        text = text,
                        modifier = Modifier.graphicsLayer {
                            this.alpha = alpha
                            this.translationY = translationY

                        },
                        fontFamily = optima,
                        textAlign = TextAlign.Center
                    )
                }
            }

        }
    }
}

data class Exhibit(
    val title: String,
    val years: String,
    @SerializedName("born_at") val bornAt: String,
    val comment: String,
    val image: Int = 0
)