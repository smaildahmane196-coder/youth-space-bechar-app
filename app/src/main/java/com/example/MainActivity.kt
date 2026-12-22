package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.ui.unit.LayoutDirection
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.AppLanguage
import com.example.ui.BecharFacilitiesApp
import com.example.ui.MainViewModel
import com.example.ui.theme.BecharFacilitiesTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val mainViewModel: MainViewModel = viewModel()
            val language by mainViewModel.language.collectAsStateWithLifecycle()
            val direction = if (language == AppLanguage.EN) LayoutDirection.Ltr else LayoutDirection.Rtl
            BecharFacilitiesTheme(layoutDirection = direction) {
                BecharFacilitiesApp(viewModel = mainViewModel)
            }
        }
    }
}
