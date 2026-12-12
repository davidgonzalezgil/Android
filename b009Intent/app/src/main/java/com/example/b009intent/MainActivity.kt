package com.example.b009intent

import android.os.Bundle
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        var btnAbrirWeb = findViewById<Button>(R.id.btnCalcular)
        var webView = findViewById<WebView>(R.id.web)

        webView.webViewClient = WebViewClient()
        webView.settings.javaScriptEnabled = true

        btnAbrirWeb.setOnClickListener {
            webView.loadUrl("https://www.cebem.es/es/")
        }
    }
}