package com.example.a2e

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.navigation.NavHostController

@Composable
fun MessagePage(messageList: List<MessageItem>, InnerPad: PaddingValues, model: ViewModeel, navController: NavHostController) {
    Column(Modifier.padding(InnerPad),) {
        Text("Messages")
        LazyColumn(Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally) {
            items(messageList){
                Card(
                    modifier = Modifier.fillMaxWidth(0.8f)
                ) {
                    Row(){
                        Image(painter = painterResource(it.image),null)
                        Column() {
                            Text(it.title)
                            Text(it.text, overflow = TextOverflow.Ellipsis)
                        }
                    }
                }
            }
        }
    }
    messageList
    //Todo Кнопка «Назад»;
    //Todo Текст «Сообщения»;
    //Todo Список сообщений, каждый элемент сообщения:

    //todo Значок;
    //todo Текст;
    //todo Время;

    //todo Информация о действиях пользователя «Имя пользователя поставило лайк/оставил комментарий к...».

    //Todo Убедитесь, что список сообщений содержит как минимум два элемента;
    //Todo Улучшите дизайн значков;
    //Todo Улучшите дизайн кнопки «Назад»;
    //Todo Нажмите кнопку «Назад», чтобы перейти на страницу «Аккаунт-2».
}
data class MessageItem(
    val title: String= "Likes",
    val image: Int= R.drawable.ic_launcher_foreground,
    val text: String = "User213 Liked the Post"
)