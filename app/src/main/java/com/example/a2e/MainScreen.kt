package com.example.a2e

import android.R
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridScope
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.foundation.lazy.staggeredgrid.items
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import kotlin.text.appendLine

/*@Composable
fun MainScreen() {

    // todo. Текст «Добро пожаловать во Францию!»;

    // todo. Область поиска;

    // todo. Список достопримечательностей;

    // todo. Нижняя навигация.

    // TODO ок достопримечательностей должен содержать не менее 3 разных элементов;

    // TODO  Значок сердца в каждом элементе списка может быть подсвечен;

    // TODO  Нижняя навигация для «**Достопримечательностей**» и «**Аккаунт**» должна иметь соответствующий дизайн значков;

    // TODO  Логотип в нижней навигации должен быть заменен предоставленным материалом;

    // TODO  Нажатие на кнопку «**Достопримечательности**» внизу ведет на страницу «**Достопримечательности**».

}*/
@Composable
fun MainScreen(InnerPad: PaddingValues, model: ViewModeel, navController: NavHostController) {
    val otfState = rememberTextFieldState()
    Box(
        modifier = Modifier
            .padding(InnerPad)
            .fillMaxWidth(), contentAlignment = Alignment.Center
    ) {
        Column(Modifier.fillMaxWidth(0.88f), horizontalAlignment = Alignment.CenterHorizontally) {
            Text(buildAnnotatedString {
                withStyle(style = SpanStyle(fontSize = 40.sp)) {
                    appendLine("Welcome To")
                    appendLine()
                    withStyle(
                        style = SpanStyle(
                            color = Color(
                                255, 117, 0, 255
                            )
                        )
                    ) { append("France") }
                    append("!")
                }
            })
            OutlinedTextField(otfState, leadingIcon = {
                Icon(
                    painter = painterResource(R.drawable.ic_menu_zoom), contentDescription = null
                )
            }, placeholder = { Text("......") })
            Spacer(Modifier.height(30.dp))

            LazyVerticalStaggeredGrid(columns = StaggeredGridCells.Fixed(2)) {
                items(model.trips.filter { it.title.contains(otfState.text.toString(), ignoreCase = true) }) {
                    MainCardItem(it)
                }
            }
        }
    }
}

@Composable
fun MainCardItem(item: Trip) {
    Box(
        Modifier
            .fillMaxSize()
            .padding(4.dp)
    ) {
        Card(shape = RectangleShape, ) {
            Column(Modifier.fillMaxSize().padding(16.dp)) {
                Column(Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally) {
                    Image(painter = painterResource(item.image), null)
                }
                Text(item.title)
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceAround
                ) {
                    Text(item.Username, fontSize = 12.sp)
                    Row(verticalAlignment = Alignment.CenterVertically) {

                        IconButton(onClick = {},Modifier.size(18.dp)) {
                            Icon(
                                painter = painterResource(R.drawable.ic_media_next),
                                null,
                                modifier = Modifier.size(14.dp)
                            )
                        }
                        Text(item.favorites.toString(),fontSize = 12.sp)


                    }
                }
            }
        }
    }
}
