package com.ticx.game;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

public class MainActivity extends Activity {
    private WebView web;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setStatusBarColor(Color.parseColor("#f4f1ea"));
        web = new WebView(this);
        web.setBackgroundColor(Color.parseColor("#f4f1ea"));
        WebSettings s = web.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        s.setMediaPlaybackRequiresUserGesture(false);
        s.setAllowFileAccess(true);
        s.setTextZoom(100);
        web.setWebViewClient(new WebViewClient());
        web.setWebChromeClient(new WebChromeClient());
        setContentView(web);
        web.loadUrl("file:///android_asset/index.html");
    }

    @Override
    public void onBackPressed() {
        // Butang "back": kembali ke menu dalam game; jika sudah di menu, keluar app
        web.evaluateJavascript(
            "(function(){var m=document.getElementById('menu');" +
            "if(m&&m.classList.contains('on')&&!document.getElementById('intro'))return 'exit';" +
            "var q=document.getElementById('btnQuit');var c=document.getElementById('btnCancel');" +
            "if(document.getElementById('wait').classList.contains('on')){c.click();return 'ok';}" +
            "if(document.getElementById('intro')){return 'exit';}" +
            "q.click();return 'ok';})()",
            v -> { if (v != null && v.contains("exit")) finish(); });
    }

    @Override
    protected void onPause() { super.onPause(); web.onPause(); }

    @Override
    protected void onResume() { super.onResume(); web.onResume(); }
}
