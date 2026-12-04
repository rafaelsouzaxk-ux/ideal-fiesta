package com.nexus.aigameforgex

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.view.ViewGroup
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Toast

class MainActivity : Activity() {
    private lateinit var web: WebView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        web = WebView(this)
        web.layoutParams = ViewGroup.LayoutParams(-1, -1)
        web.settings.javaScriptEnabled = true
        web.settings.domStorageEnabled = true
        web.webChromeClient = WebChromeClient()
        web.webViewClient = WebViewClient()
        web.addJavascriptInterface(Bridge(), "NexusAndroid")
        setContentView(web)
        web.loadUrl("file:///android_asset/index.html")
    }
    inner class Bridge {
        @android.webkit.JavascriptInterface fun startBackground() {
            runOnUiThread {
                try {
                    startForegroundService(Intent(this@MainActivity, KeepAliveService::class.java))
                    Toast.makeText(this@MainActivity, "Serviço do NEXUS iniciado", Toast.LENGTH_SHORT).show()
                } catch (e: Exception) {
                    Toast.makeText(this@MainActivity, "Não foi possível iniciar: ${e.message}", Toast.LENGTH_LONG).show()
                }
            }
        }
        @android.webkit.JavascriptInterface fun stopBackground() {
            runOnUiThread { stopService(Intent(this@MainActivity, KeepAliveService::class.java)) }
        }
        @android.webkit.JavascriptInterface fun openOverlaySettings() {
            runOnUiThread {
                startActivity(Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, Uri.parse("package:$packageName")))
            }
        }
        @android.webkit.JavascriptInterface fun openBatterySettings() {
            runOnUiThread { startActivity(Intent(Settings.ACTION_IGNORE_BATTERY_OPTIMIZATION_SETTINGS)) }
        }
        @android.webkit.JavascriptInterface fun openAppSettings() {
            runOnUiThread { startActivity(Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS, Uri.parse("package:$packageName"))) }
        }
    }
}
