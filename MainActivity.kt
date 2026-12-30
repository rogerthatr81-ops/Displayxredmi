package com.nightclock.app

import android.app.Activity
import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.provider.Settings
import android.view.View
import android.view.WindowManager
import android.webkit.JavascriptInterface
import android.webkit.WebView

object ClockWeb {
    fun setup(w: WebView) {
        w.setBackgroundColor(Color.BLACK)
        w.settings.javaScriptEnabled = true
        w.settings.domStorageEnabled = true
    }
    const val URL = "file:///android_asset/index.html"
}

class MainActivity : Activity() {
    private lateinit var web: WebView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        web = WebView(this)
        ClockWeb.setup(web)
        web.addJavascriptInterface(Bridge(), "Android")
        setContentView(web)
        web.loadUrl(ClockWeb.URL)
    }

    inner class Bridge {
        @JavascriptInterface
        fun openDreamSettings() {
            runOnUiThread {
                try {
                    startActivity(Intent(Settings.ACTION_DREAM_SETTINGS))
                } catch (e: Exception) {
                    startActivity(Intent(Settings.ACTION_DISPLAY_SETTINGS))
                }
            }
        }
    }

    override fun onWindowFocusChanged(hasFocus: Boolean) {
        super.onWindowFocusChanged(hasFocus)
        if (hasFocus) {
            @Suppress("DEPRECATION")
            window.decorView.systemUiVisibility = (View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
                    or View.SYSTEM_UI_FLAG_FULLSCREEN
                    or View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                    or View.SYSTEM_UI_FLAG_LAYOUT_STABLE
                    or View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                    or View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION)
        }
    }

    override fun onDestroy() {
        web.destroy()
        super.onDestroy()
    }
}
