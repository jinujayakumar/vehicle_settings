package com.example.myapplication.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel

sealed class CheckableItem {
    abstract val id: Int
    abstract val text: String
}

data class CheckBoxItem(
    override val id: Int,
    override val text: String,
    val isChecked: Boolean
) : CheckableItem()

data class RadioButtonItem(
    override val id: Int,
    override val text: String,
    val isSelected: Boolean
) : CheckableItem()

data class RadioButtonMultipleChoicesItem(
    override val id: Int,
    override val text: String,
    val options: List<String>,
    val selectedOptionIndex: Int? = null
) : CheckableItem()

data class LabelItem(
    override val id: Int,
    override val text: String
) : CheckableItem()

class ChecklistViewModel : ViewModel() {
    private val _items = mutableStateListOf<CheckableItem>(
        CheckBoxItem(1, "Engine Diagnostics", false),
        RadioButtonItem(2, "Climate Control", false),
        RadioButtonMultipleChoicesItem(3, "Drive Mode", listOf("Eco", "Normal", "Sport"), 1),
        LabelItem(4, "System Status: Online")
    )
    val items: List<CheckableItem> get() = _items

    fun toggleCheckBox(item: CheckBoxItem) {
        val index = _items.indexOf(item)
        if (index != -1) {
            _items[index] = item.copy(isChecked = !item.isChecked)
        }
    }

    fun selectRadioButton(item: RadioButtonItem) {
        val index = _items.indexOf(item)
        if (index != -1) {
            // Unselect other radio buttons if needed, for now just toggle
            _items[index] = item.copy(isSelected = !item.isSelected)
        }
    }

    fun updateRadioGroupSelection(item: RadioButtonMultipleChoicesItem, optionIndex: Int) {
        val index = _items.indexOf(item)
        if (index != -1) {
            _items[index] = item.copy(selectedOptionIndex = optionIndex)
        }
    }
}
