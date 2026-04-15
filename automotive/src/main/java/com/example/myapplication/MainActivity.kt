package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myapplication.viewmodel.*
import com.example.myapplication.viewmodel.AppViewModelProvider
import com.example.myapplication.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                val viewModel: ChecklistViewModel = viewModel(
                    factory = AppViewModelProvider.Factory
                )
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    CheckboxList(
                        viewModel = viewModel,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun CheckboxList(
    viewModel: ChecklistViewModel,
    modifier: Modifier = Modifier
) {
    val items = viewModel.items

    LazyColumn(modifier = modifier.fillMaxSize()) {
        items(items) { item ->
            when (item) {
                is CheckBoxItem -> CheckBoxRow(item) { viewModel.toggleCheckBox(item) }
                is RadioButtonItem -> RadioButtonRow(item) { viewModel.selectRadioButton(item) }
                is RadioButtonMultipleChoicesItem -> RadioGroupRow(item) { index ->
                    viewModel.updateRadioGroupSelection(item, index)
                }
                is LabelItem -> LabelRow(item)
            }
            HorizontalDivider()
        }
    }
}

@Composable
fun CheckBoxRow(item: CheckBoxItem, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(checked = item.isChecked, onCheckedChange = null)
        Spacer(modifier = Modifier.width(16.dp))
        Text(text = item.text, style = MaterialTheme.typography.bodyLarge)
    }
}

@Composable
fun RadioButtonRow(item: RadioButtonItem, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        RadioButton(selected = item.isSelected, onClick = null)
        Spacer(modifier = Modifier.width(16.dp))
        Text(text = item.text, style = MaterialTheme.typography.bodyLarge)
    }
}

@Composable
fun RadioGroupRow(item: RadioButtonMultipleChoicesItem, onSelect: (Int) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = item.text,
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.weight(1f)
        )
        Row(verticalAlignment = Alignment.CenterVertically) {
            item.options.forEachIndexed { index, option ->
                Row(
                    modifier = Modifier
                        .clickable { onSelect(index) }
                        .padding(start = 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RadioButton(
                        selected = item.selectedOptionIndex == index,
                        onClick = null
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = option)
                }
            }
        }
    }
}

@Composable
fun LabelRow(item: LabelItem) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Text(
            text = item.text,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.secondary
        )
        Image(
            painter = painterResource(id = R.drawable.baseline_navigate_next_24),
            contentDescription = null,
            modifier = Modifier.align(Alignment.CenterEnd)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun CheckboxListPreview() {
    MyApplicationTheme {
        val viewModel = ChecklistViewModel()
        CheckboxList(viewModel = viewModel)
    }
}
