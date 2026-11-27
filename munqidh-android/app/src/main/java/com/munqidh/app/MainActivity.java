package com.munqidh.app;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.webkit.JavascriptInterface;
import android.webkit.WebSettings;
import android.webkit.WebView;

public class MainActivity extends Activity {

    private static final String PREFS = "munqidh_storage";
    private WebView webView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        webView = new WebView(this);
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);

        webView.addJavascriptInterface(new StorageBridge(), "AndroidStorage");
        webView.loadUrl("file:///android_asset/index.html");
        setContentView(webView);
    }

    @Override
    public void onBackPressed() {
        if (webView.canGoBack()) {
            webView.goBack();
        } else {
            super.onBackPressed();
        }
    }

    /**
     * Key-value bridge the web app uses instead of a cloud SDK.
     * Backed by SharedPreferences so profiles and the session
     * survive app restarts.
     */
    private class StorageBridge {

        @JavascriptInterface
        public String get(String key) {
            SharedPreferences prefs = getApplicationContext()
                    .getSharedPreferences(PREFS, Context.MODE_PRIVATE);
            String value = prefs.getString(key, null);
            return value != null ? value : "";
        }

        @JavascriptInterface
        public void set(String key, String value) {
            getApplicationContext().getSharedPreferences(PREFS, Context.MODE_PRIVATE)
                    .edit().putString(key, value).apply();
        }

        @JavascriptInterface
        public void delete(String key) {
            getApplicationContext().getSharedPreferences(PREFS, Context.MODE_PRIVATE)
                    .edit().remove(key).apply();
        }
    }
}
