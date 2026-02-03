package com.alpha.dailynewsapp

import android.os.Build
import android.os.Bundle
import android.view.View
import android.view.WindowInsets
import android.view.WindowInsetsController
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.alpha.dailynewsapp.AppNavigation.AppNavigatorHost
import com.alpha.dailynewsapp.Home.ui.ViewAllScreen
import com.alpha.dailynewsapp.MainScreen.ui.MainScreen
//import com.alpha.dailynewsapp.trial.ArticleScreen
import com.alpha.dailynewsapp.ui.theme.DailyNewsAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DailyNewsAppTheme {
           setSystemUIVisibility(true, this)
//                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    //MainScreen()
                   // DetailScreen()
                    AppNavigatorHost()
//                }
            }
        }
    }
}




fun setSystemUIVisibility(hide: Boolean, mainActivity: MainActivity) {
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
        val window = mainActivity.window.insetsController!!
        val windows = WindowInsets.Type.statusBars() or WindowInsets.Type.navigationBars()
        if (hide) window.hide(windows) else window.show(windows)
        // needed for hide, doesn't do anything in show
        window.systemBarsBehavior = WindowInsetsController.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
    } else {
        val view = View.SYSTEM_UI_FLAG_HIDE_NAVIGATION or
                View.SYSTEM_UI_FLAG_FULLSCREEN or
                View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
        mainActivity.window.decorView.systemUiVisibility = if (hide) view else view.inv()
    }
}