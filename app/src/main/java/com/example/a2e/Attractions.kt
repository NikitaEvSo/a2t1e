package com.example.a2e

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.FabPosition
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController

@Composable
fun Attractions(InnerPad: PaddingValues, model: ViewModeel, navController: NavHostController) {
    //Todo Текст «Достопримечательности»;
    //Todo Фон карты;
    //Todo Маркер на карте;
    //Todo Нижняя навигация.
    //Todo Нажмите на маркер, чтобы перейти на страницу с подробной информацией о достопримечательности;
    //Todo Должно быть как минимум три маркера.
    var currentAttraction: Attraction? by remember { mutableStateOf(null) }
    Box(
        Modifier
            .fillMaxSize()
            .background(color = Color(201, 201, 201, 255))
            .padding(InnerPad)
    ) {

        Marker(DpOffset(x = 200.dp, y = 100.dp), Attraction(), { currentAttraction = it })
        Marker(DpOffset(x = 100.dp, y = 300.dp), Attraction(), { currentAttraction = it })
        Marker(DpOffset(x = 300.dp, y = 200.dp), Attraction(), { currentAttraction = it })
        Text("Attractions", modifier = Modifier.align(Alignment.TopCenter))
        currentAttraction?.let {
            Details(
                data = it, close = { currentAttraction = null })
        }
    }

}

@Composable
fun Marker(position: DpOffset, attraction: Attraction, openPopUp: (Attraction) -> Unit) {
    Box(
        modifier = Modifier
            .offset(x = position.x, y = position.y)
            .size(20.dp)
            .clickable(onClick = { openPopUp(attraction) })
            .clip(shape = CircleShape)
            .background(Color.Yellow)
    )
}

data class Attraction(
    val image: Int = R.drawable.ic_launcher_background,
    val title: String = "Эйфелева башня",
    val text: String = "Lorem ipsum dolor sit amet consectetur adipiscing elit. Quisque faucibus ex sapien vitae pellentesque sem placerat. In id cursus mi pretium tellus duis convallis. Tempus leo eu aenean sed diam urna tempor. Pulvinar vivamus fringilla lacus nec metus bibendum egestas. Iaculis massa nisl malesuada lacinia integer nunc posuere. Ut hendrerit semper vel class aptent taciti sociosqu. Ad litora torquent per conubia nostra inceptos himenaeos."

)

@Composable
fun Details(data: Attraction, close: () -> Unit) {

    //Todo Текст «Эйфелева башня»;
    //Todo Изображение;
    //Todo Описание;
    //Todo Кнопка «Перейти сейчас»;
    //Todo Кнопка «Закрыть».
    //Todo Нажмите кнопку «Закрыть», чтобы перейти на **страницу с достопримечательностями**.
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Box(Modifier.fillMaxWidth(0.7f).background(Color.White), contentAlignment = Alignment.Center) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                IconButton(onClick = { close() }) {
                    Icon(painterResource(android.R.drawable.ic_delete), null)

                }
                Text(data.title)
                Image(painter = painterResource(data.image), null)
                Text(data.text)
                Button(onClick = { close() }) {
                    Text("Go now")
                }

            }
        }
    }

}
