package com.hirechecker.app
import android.app.Activity
import android.os.Bundle
import android.webkit.WebView
import android.webkit.WebViewClient
class MainActivity : Activity() {
 override fun onCreate(savedInstanceState: Bundle?) {
  super.onCreate(savedInstanceState)
  val web=WebView(this); web.webViewClient=WebViewClient(); web.settings.javaScriptEnabled=true
  web.loadUrl("file:///android_asset/index.html"); setContentView(web)
 }
}
