package com.plcoding.nav3_guide.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.BiasAlignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.plcoding.nav3_guide.viewmodels.TodoListViewModel

@Composable
fun TodoListScreen(
    viewModel: TodoListViewModel = viewModel {
        TodoListViewModel()
    },
    onStartTodoClick: (String) -> Unit,
    onEndTodoClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val todos by viewModel.todos.collectAsStateWithLifecycle()
    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(16.dp)
    ) {
        items(todos) { todo ->
            Row(
                modifier  = Modifier.width(500.dp).height(50.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Start$todo",
                    modifier = Modifier
                        .clickable {
                            onStartTodoClick(todo)
                        }
                        .padding(16.dp)
                        .background(Color.Red)
                )
                Text(
                    text = "End$todo",
                    modifier = Modifier
                        .clickable {
                            onEndTodoClick(todo)
                        }
                        .padding(16.dp)
                        .background(Color.Magenta)
                )
            }
        }
    }
}