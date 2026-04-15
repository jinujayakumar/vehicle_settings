package com.example.myapplication.viewmodel

import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory

/**
 * Provides [ViewModelProvider.Factory] to create instances of ViewModels for the entire app.
 */
object AppViewModelProvider {
    val Factory = viewModelFactory {
        initializer {
            ChecklistViewModel()
        }
        // You can add more initializers for other ViewModels here
        // initializer { 
        //     OtherViewModel(dependencies) 
        // }
    }
}
