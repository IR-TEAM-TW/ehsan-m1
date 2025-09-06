package ir.ehsannarmani.taiwan_camp_m1.pages

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ir.ehsannarmani.taiwan_camp_m1.R
import ir.ehsannarmani.taiwan_camp_m1.ui.theme.background
import ir.ehsannarmani.taiwan_camp_m1.ui.theme.playfair
import ir.ehsannarmani.taiwan_camp_m1.ui.theme.primary

@Composable
fun TicketingPage(modifier: Modifier = Modifier) {
    Box(Modifier.fillMaxSize()){

        Box(Modifier.fillMaxWidth().height(250.dp)){
            Image(
                painter = painterResource(R.drawable.museum),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            Box(Modifier.fillMaxSize().background(background.copy(alpha = .5f)))
        }
        Column {
            Column(
                modifier=Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
            ) {
                Text("Official\nTicketing Service", fontSize = 30.sp, textAlign = TextAlign.Center,modifier=Modifier
                    .fillMaxWidth()
                    .padding(
                        top = 72.dp,
                        bottom = 22.dp
                    ), fontFamily = playfair, lineHeight = 30.sp)
                Column(
                    modifier=Modifier.fillMaxWidth()
                ) {
                    Box(Modifier
                        .fillMaxWidth()
                        .height(100.dp)
                        .background(
                            Brush.verticalGradient(
                                listOf(
                                    Color.Transparent,
                                    background
                                )
                            )
                        ))
                    Column(modifier=Modifier
                        .fillMaxWidth()
                        .background(background)
                        .padding(horizontal = 22.dp)
                    ) {
                        Row(modifier=Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                            Text(
                                text = "1. Date to visit",
                                color = primary,
                                fontSize = 24.sp,
                            )
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    painter = painterResource(R.drawable.chevron_left),
                                    contentDescription = null,
                                    modifier = Modifier.size(20.dp)
                                )
                                Text(text = "September")
                                Icon(
                                    painter = painterResource(R.drawable.chevron_right),
                                    contentDescription = null,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }
                        Spacer(Modifier.height(18.dp))
                        val selectedDay = remember { mutableIntStateOf(13) }
                        LazyVerticalGrid(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(250.dp),
                            columns = GridCells.Fixed(7),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            val weekDays = listOf(
                                "Sun","Mon","Tue","Wed","Thu","Fri","Sat"
                            )
                            items(7){
                                val week = weekDays[it]
                                Text(
                                    text = week,
                                    modifier = Modifier.fillMaxWidth(),
                                    textAlign = TextAlign.Center,
                                    color = primary
                                )
                            }
                            val days = 31
                            items(days){
                                val day = it+1
                                val isSelected = day == selectedDay.intValue
                                val closedDays = listOf(17,24)
                                Box(
                                    modifier=Modifier
                                        .aspectRatio(1f)
                                        .border(
                                            1.dp,
                                            primary.copy(alpha = if (isSelected) 1f else 0f),
                                            CircleShape
                                        )
                                        .clip(CircleShape)
                                        .clickable {
                                            if(day !in closedDays && day >= 13){
                                                selectedDay.intValue = day
                                            }
                                        },
                                    contentAlignment = Alignment.Center
                                ){

                                    val color = when{
                                        isSelected -> primary
                                        day < 13 || day in closedDays -> Color.White.copy(alpha = .5f)
                                        else -> Color.White
                                    }
                                    Text(
                                        text = "$day",
                                        color = color
                                    )
                                }
                            }
                        }
                        Spacer(Modifier.height(18.dp))
                        Text(
                            text = "2. Number of tickets",
                            color = primary,
                            fontSize = 24.sp,
                        )
                        Spacer(Modifier.height(14.dp))
                        Row(modifier=Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            Column(modifier=Modifier.fillMaxWidth().weight(1f),verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text("General Admission", fontSize = 14.sp)
                                Text("€22", fontSize = 25.sp,color = primary)
                            }
                            ValueComponent(
                                initialValue = 2
                            )
                        }
                        Spacer(Modifier.height(14.dp))
                        Row(modifier=Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            Column(modifier=Modifier.fillMaxWidth().weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text(text = "Under 18s, Under 26s residents of the EEA, Museum members, Professionals: FREE",
                                    fontSize = 14.sp,
                                )
                                Text("FREE", fontSize = 25.sp,color = primary)
                            }
                            ValueComponent(
                                initialValue = 1
                            )
                        }
                    }
                }
                Spacer(Modifier.height(12.dp))
            }
            Row(modifier=Modifier.fillMaxWidth()
                .height(70.dp)
                .background(primary)
                .padding(horizontal = 18.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Total: €44",
                    color = background,
                    fontSize = 20.sp,
                )
                Button(
                    colors = ButtonDefaults.buttonColors(
                        containerColor = background,
                        contentColor = primary
                    ),
                    onClick = {}
                ) {
                    Text("Checkout", fontFamily = playfair, fontSize = 18.sp)
                }
            }
        }
    }
}

@Composable
fun ValueComponent(
    initialValue:Int,
    min:Int = 0,
    max:Int = 9
) {
    val value = remember { mutableIntStateOf(initialValue) }
    Box(modifier=Modifier.height(50.dp).width(IntrinsicSize.Max)){
        Row(modifier=Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            IconButton(
                onClick = {
                    if(value.value > min){
                        value.value--
                    }
                }
            ) {
                Icon(
                    painter = painterResource(R.drawable.remove),
                    contentDescription = null,
                    modifier = Modifier.size(20.dp)
                )
            }
            Text(text = value.value.toString())
            IconButton(
                onClick = {
                    if(value.value < max){
                        value.value ++
                    }
                }
            ) {
                Icon(
                    painter = painterResource(R.drawable.add),
                    contentDescription = null,
                    modifier = Modifier.size(20.dp)
                )
            }
        }
        HorizontalDivider(color = Color.White, modifier = Modifier.align(Alignment.BottomCenter))
    }
}