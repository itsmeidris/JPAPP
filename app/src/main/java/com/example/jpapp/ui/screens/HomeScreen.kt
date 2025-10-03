package com.example.jpapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.jpapp.ui.components.UserInfoCard
import com.example.jpapp.ui.viewmodels.UserViewModel
import com.example.jpapp.R

@Composable
fun HomeScreen(userViewModel: UserViewModel = viewModel()) {
    val users by userViewModel.users.collectAsState()

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Users List")

        LazyColumn {
            items(users) { user ->
                UserInfoCard(
                    name = user.name,
                    email = user.email,
                    imageResId = R.drawable.android,
                    onButtonClick = { println("Clicked ${user.name}") }
                )
            }
        }
    }
}
