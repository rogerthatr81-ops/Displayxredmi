package com.nightclock.app

import android.service.dreams.DreamService
import android.webkit.WebView

class ClockDreamService : DreamService() {
    private var web: WebView? = null

    override fun onAttachedToWindow() {
        super.onAttachedToWindow()
        isInteractive = false
        isFullscreen = true
        isScreenBright = true
        val w = WebView(this)
        ClockWeb.setup(w)
        web = w
        setContentView(w)
        w.loadUrl(ClockWeb.URL)
    }

    override fun onDetachedFromWindow() {
        web?.destroy()
        web = null
        super.onDetachedFromWindow()
    }
}
