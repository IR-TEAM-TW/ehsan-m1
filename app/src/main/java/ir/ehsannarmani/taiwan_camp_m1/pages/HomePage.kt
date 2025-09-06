package ir.ehsannarmani.taiwan_camp_m1.pages

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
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
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.coroutines.resume
import kotlin.coroutines.suspendCoroutine

@Composable
fun HomePage() {
    val title = remember {
        TextAnimator(
            target = "Experience Art"
        )
    }
    val description = remember {
        TextAnimator(
            target = "We are thrilled to invite you to join us for an extraordinary event that will immerse you in the world of art."
        )
    }
    val gradientHeight = remember { Animatable(1f) }
    LaunchedEffect(Unit) {
        delay(100)
        launch {
            gradientHeight.animateTo(.45f, animationSpec = tween(3000, easing = LinearEasing))
        }
        launch {
            delay(2800)
            title.complete(1000)
        }
        launch {
            delay(2800+900)
            description.complete(4000)
        }
    }
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center){
        Column(modifier = Modifier.padding(bottom = 48.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Spacer(Modifier.height(22.dp))
            Image(
                painter = painterResource(R.drawable.logo),
                contentScale = ContentScale.Crop,
                contentDescription = null,
                modifier = Modifier.size(70.dp)
            )
            val shape = RoundedCornerShape(
                topStartPercent = 100,
                topEndPercent = 100
            )
            Spacer(Modifier.height(22.dp))
            Image(
                painter = painterResource(R.drawable.louvre),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier=Modifier.width(300.dp).height(450.dp)
                    .border(
                        2.dp,
                        primary,
                        shape,
                    )
                    .padding(32.dp)
                    .clip(shape)
            )
        }
        Column(modifier= Modifier
            .fillMaxWidth()
            .fillMaxHeight(gradientHeight.value)
            .align(Alignment.BottomCenter)
        ){
            Box(Modifier.fillMaxWidth().height(100.dp)
                .background(Brush.verticalGradient(listOf(
                    Color.Transparent,
                    background
                )))
            )
            Box(Modifier.fillMaxSize()
                .background(background)
            )
        }
        Column(
            modifier=Modifier.align(Alignment.BottomCenter)
                .height(250.dp)
                .padding(horizontal = 22.dp)
            ,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = title.text.value,
                fontSize = 36.sp,
                fontFamily = playfair,
                color = primaryLight
            )
            Spacer(Modifier.height(12.dp))
            Text(
                text = description.text.value,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(12.dp))
            AnimatedVisibility(
                visible = description.completed.value,
                enter = slideInVertically(tween(500)){it/2}+ fadeIn(tween(700))
            ) {
                val navController = LocalNav.current
                Column {
                    Button(
                        onClick = {
                            navController.navigate(Routes.Explore.route)
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = primary
                        )
                    ) {
                        Text("Explore Now",color = background, fontFamily = playfair, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    }
                    Spacer(Modifier.height(22.dp))
                }
            }
        }
    }
}

private class TextAnimator(val target:String){
    val completed = mutableStateOf(false)

    val text = mutableStateOf("")

    private val scope = CoroutineScope(SupervisorJob()+Dispatchers.Default)

    suspend fun complete(duration:Long) = suspendCoroutine {
        scope.launch {
            val perLetterDuration = duration/target.length
            target.forEach { letter->
                text.value += letter
                delay(perLetterDuration)
            }
            completed.value = true
            it.resume(Unit)
        }
    }
}