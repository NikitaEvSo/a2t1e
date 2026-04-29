package com.example.a2e

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController

@Composable
fun ProfileNav(
    InnerPad: PaddingValues, model: ViewModeel, navController: NavHostController, account: Account?
) {
    var screen by remember { mutableStateOf(0) }
    var account by remember { mutableStateOf(account) }
    when (screen) {
        0 -> if (account != null) Profile(
            account!!,
            { it: Int -> screen = it },
            InnerPad = InnerPad,
            model = model,
            navController = navController
        ) else Profile(
            { it: Int -> screen = it },
            InnerPad = InnerPad,
            model = model,
            navController = navController
        )
        1 -> SingInUp({ accounti: Account, screeni: Int ->
            screen = screeni
            account = accounti
        },InnerPad)
    }
}

@Composable
fun Profile(
    function: (Int) -> Unit,
    InnerPad: PaddingValues,
    model: ViewModeel,
    navController: NavHostController
) {
    //Todo Текст «Учетная запись»;
    //Todo Аватар;
    //Todo Кнопка «Присоединяйтесь к нам сейчас»;
    //Todo Текст «чтобы узнать больше о достопримечательностях Франции»;

    //Todo Нажмите кнопку «Присоединиться сейчас», чтобы перейти на страницу входа/регистрации.

    Column(Modifier.padding(InnerPad)) {
        Text("Account")
        Column(Modifier.fillMaxSize(),horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(painter = painterResource(android.R.drawable.ic_menu_mylocation), null)
            Button(onClick = { function(1) }) {
                Text("Join us now")

            }
            Text("to discover more sights of France")
        }
    }


}

@Composable
fun SingInUp(function: (Account, Int) -> Unit,InnerPad: PaddingValues,) {
//    # Страница входа/регистрации
//            Необходимые элементы:
    //Todo Текст «Вход/регистрация»;
    //Todo Текст «Ваш адрес электронной почты»;
    //Todo Текст «Ваш пароль»;
    //Todo Поле ввода адреса электронной почты;
    //Todo Поле ввода пароля;
    //Todo Значок в виде глаза;
    //Todo Кнопка «Вход/регистрация»;
    //Todo Текст «ПРОЧИТАТЬ ПОЛЬЗОВАТЕЛЬСКОЕ СОГЛАШЕНИЕ»;

    //Todo Нажмите на поле ввода адреса электронной почты, чтобы очистить текст;
    //Todo Нажмите на значок в виде глаза, чтобы отобразить пароль как «123456» вместо «******»;
    //Todo Нажмите на поле ввода пароля, чтобы очистить текст;
    //Todo Нажмите кнопку «Войти/Зарегистрироваться», чтобы перейти на страницу «Учетная запись-2».
    val otfState1 = rememberTextFieldState()
    var otfState2 by remember { mutableStateOf("") }
    var otvt2 by remember { mutableStateOf(false) }
    Column(Modifier.padding(InnerPad)) {
        Text("Sing in/up")
        Column(Modifier.fillMaxSize(),horizontalAlignment = Alignment.CenterHorizontally
        ) {
            OutlinedTextField(otfState1, label = { Text("Your Email Address") })
            OutlinedTextField(
                value = otfState2,
                onValueChange = { otfState2 = it },
                label = { Text("Your Password") },
                visualTransformation = if (otvt2) {
                    PasswordVisualTransformation()
                } else VisualTransformation.None,
                trailingIcon = {
                    IconButton(onClick = { otvt2 = !otvt2 }) {
                        Icon(painter = painterResource(android.R.drawable.ic_menu_view), null)
                    }
                })
            Button(onClick = {
                function(
                    Account(
                        mail = otfState1.text.toString(), password = otfState2, name = "e"
                    ), 0
                )
            }) { Text("Sigh in") }
            Text("READ USER AGREEMENT", color = Color.Blue, textDecoration = TextDecoration.Underline)
        }
    }
}

@Composable
fun Profile(
    account: Account,
    function: (Int) -> Unit,
    InnerPad: PaddingValues,
    model: ViewModeel,
    navController: NavHostController
) {
    Column(Modifier.padding(InnerPad)) {
        Text("Account")
        Column(Modifier.fillMaxSize(),horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(painter = painterResource(android.R.drawable.ic_menu_mylocation), null)
            Button(onClick = { function(1) }) {
                Text("Logout")
            }
            FlowRow() {
                ProfileBox("4", "Favorites", {})
                ProfileBox("6", "Favorites", {})
                ProfileBox(
                    model.messages.size.toString(),
                    "Favorites",
                    { navController.navigate("Message") })
            }
        }
    }

    //Todo Текст «Учетная запись»;
    //Todo Аватар;
    //Todo Текст «Имя пользователя»;
    //Todo Кнопка «Выход»;
    //Todo Кнопка «Избранное»;
    //Todo Кнопка «Сообщения»;
    //Todo Кнопка «Сообщения»;
    //Todo Нижняя навигация.

    //Todo Кнопки нуждаются в улучшении дизайна, например, закругленные углы,    цветовые градиенты и т. д.;
    //Todo Аватар нуждается в улучшении дизайна;
    //Todo Нажмите кнопку «Сообщения», чтобы перейти на страницу сообщений;
}

@Composable
fun ProfileBox(data: String, title: String, onClickFun: () -> Unit) {
    Box(modifier = Modifier.size(100.dp).padding(15.dp).border(width = 1.dp,Color.Black, shape = RectangleShape).padding(10.dp)) {
        Column(
            modifier = Modifier.clickable(onClick = { onClickFun() }),
            horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center
        ) {
            Text(data, fontSize = 30.sp)
            Text(title,fontSize = 12.sp)
        }
    }

}