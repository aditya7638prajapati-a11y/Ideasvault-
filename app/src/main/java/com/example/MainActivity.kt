package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.local.IdeaUnlockDatabase
import com.example.data.local.UserPreferencesDataStore
import com.example.data.repository.DemoPlaceholderAiRepository
import com.example.data.repository.IdeaUnlockRepository
import com.example.ui.IdeaUnlockApp
import com.example.ui.theme.IdeaUnlockTheme
import com.example.ui.viewmodel.IdeaUnlockViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val db = IdeaUnlockDatabase.getInstance(applicationContext)
        val prefs = UserPreferencesDataStore(applicationContext)
        val repository = IdeaUnlockRepository(db, prefs)
        val aiRepository = DemoPlaceholderAiRepository()

        setContent {
            val viewModel: IdeaUnlockViewModel = viewModel(
                factory = IdeaUnlockViewModel.provideFactory(repository, aiRepository)
            )
            val isDarkTheme by viewModel.isDarkTheme.collectAsStateWithLifecycle()

            IdeaUnlockTheme(darkTheme = isDarkTheme) {
                IdeaUnlockApp(viewModel = viewModel)
            }
        }
    }
}
