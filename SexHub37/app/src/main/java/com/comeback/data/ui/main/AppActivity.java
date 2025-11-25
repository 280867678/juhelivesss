package com.comeback.data.ui.main;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import com.comeback.data.base.BaseActivity;
import com.sexy.hub.R;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import com.tencent.smtt.sdk.WebView;

import butterknife.BindView;

public class AppActivity extends BaseActivity {
    /* renamed from: b */
    public String f2735b;

    /* renamed from: c */
    public boolean f2736c;

    /* renamed from: d */
    public String f2737d;
    @BindView(R.id.tv_jump)
    public TextView tvJump;
    @BindView(R.id.web_view)
    public WebView webView;

    @Override
    public int mo8637d() {
        return R.layout.activity_app;
    }

    @Override
    public void mo8636e() {
        m9871j(-1);
        WebView webView = this.webView;
        String str = this.f2735b;
        this.f2737d = str.substring(0, str.lastIndexOf("/"));
        webView.getSettings().setJavaScriptEnabled(true);
//        webView.addJavascriptInterface(new C1453a(this), "java_obj");
//        webView.setWebViewClient(new p090g.p135e.p136a.p146j.p160c0.AppActivity(this));
        webView.loadUrl(str);
        this.tvJump.setVisibility(this.f2736c ? View.VISIBLE : View.GONE);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.webView.canGoBack()) {
            this.webView.goBack();
        } else {
            super.onBackPressed();
        }
    }

    @Override // com.comeback.data.base.BaseActivity
    /* renamed from: c */
    public void mo8643c(Intent intent) {
        this.f2735b = intent.getStringExtra(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL);
        this.f2736c = intent.getBooleanExtra("showJumpBrowser", false);
    }

    public static void m9085p(Context context, String str, boolean z) {
        Intent intent = new Intent(context, AppActivity.class);
        intent.putExtra(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL, str);
        intent.putExtra("showJumpBrowser", z);
        context.startActivity(intent);
    }

    public static void m9086o(Context context, String str) {
        Intent intent = new Intent(context, AppActivity.class);
        m4423z("url", intent, str, context, intent);
    }

    public static void m4423z(String str, Intent intent, String str2, Context context, Intent intent2) {
        intent.putExtra(str, str2);
        context.startActivity(intent2);
    }
}