package com.comeback.data.ui.H5;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ProgressBar;

import com.comeback.data.base.BaseActivity;
import com.sexy.hub.R;
import com.tencent.smtt.sdk.CookieSyncManager;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import com.tencent.smtt.sdk.WebSettings;
import com.tencent.smtt.sdk.WebView;

import butterknife.BindView;

public class H5Activity extends BaseActivity {
    public String f326b;

    /* renamed from: c */
    public int f327c;
    @BindView(R.id.progress_bar)
    public ProgressBar progressBar;
    @BindView(R.id.web_view)
    public WebView webView;

    @Override
    public int mo8637d() {
        return R.layout.activity_h5;
    }

    @Override // com.comeback.data.base.BaseActivity
    /* renamed from: c */
    public void mo8643c(Intent intent) {
        this.f326b = intent.getStringExtra(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL);
        this.f327c = intent.getIntExtra("color", -1);
    }

    public static void m9850m(Context context, String str, int i) {
        Intent intent = new Intent(context, H5Activity.class);
        intent.putExtra(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL, str);
        intent.putExtra("color", i);
        context.startActivity(intent);
    }

    public static void m9851l(Context context, String str) {
        Intent intent = new Intent(context, H5Activity.class);
        m4423z("url", intent, str, context, intent);
    }
    public static void m4423z(String str, Intent intent, String str2, Context context, Intent intent2) {
        intent.putExtra(str, str2);
        context.startActivity(intent2);
    }

    @Override
    public void mo8636e() {
        int i = this.f327c;
        if (i == -2) {
            m9874g();
        } else if (i != -1) {
            m9871j(i);
        } else {
            m9871j(-1);
        }
        getWindow().setFormat(-3);
        getWindow().setSoftInputMode(18);
//        this.webView.setWebViewClient(new C0788a(this));
//        this.webView.setWebChromeClient(new C0789b(this));
        WebSettings settings = this.webView.getSettings();
        settings.setAllowFileAccess(true);
        settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NARROW_COLUMNS);
        settings.setSupportZoom(true);
        settings.setBuiltInZoomControls(true);
        settings.setUseWideViewPort(true);
        settings.setSupportMultipleWindows(false);
        settings.setAppCacheEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setJavaScriptEnabled(true);
        settings.setGeolocationEnabled(true);
        settings.setAppCacheMaxSize(0x7fffffffffffffffL);
        settings.setAppCachePath(getDir("appcache", 0).getPath());
        settings.setDatabasePath(getDir("databases", 0).getPath());
        settings.setGeolocationDatabasePath(getDir("geolocation", 0).getPath());
        settings.setPluginState(WebSettings.PluginState.ON_DEMAND);
        System.currentTimeMillis();
        this.webView.loadUrl(this.f326b);
        CookieSyncManager.createInstance(this);
        CookieSyncManager.getInstance().sync();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.webView.canGoBack()) {
            this.webView.goBack();
        } else {
            super.onBackPressed();
        }
    }
}