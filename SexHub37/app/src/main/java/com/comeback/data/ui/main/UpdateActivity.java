package com.comeback.data.ui.main;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.Html;
import android.widget.TextView;

import com.comeback.data.base.BaseActivity;
import com.sexy.hub.R;

import butterknife.BindView;

public class UpdateActivity extends BaseActivity {

    @BindView(R.id.tv_content)
    public TextView tvContent;
    @BindView(R.id.tv_title)
    public TextView tvTitle;

    @Override
    public int mo8637d() {
        return R.layout.activity_update;
    }

    @Override
    public void mo8636e() {
        m9871j(-1);
        this.tvTitle.setText("警告");
        if (m10453l0()) {
            m10437q1(this.tvContent, "你正在使用的 App 疑似是非法破解的版本，非法破解版可能会被恶意植入病毒，请谨慎使用。<br><br>我们的 App不含任何侵犯用户隐私的代码，也不会包含任何流氓功能，请放心使用。<br><br>你可以通过以下几个渠道下载正版：<br><br>2.加入telegram群获取下载链接<br> https://t.me/sexyhub888<br><br>3.网盘下载<br> https://xyz6969.lanzoui.com/s/home2  <br><br> https://xyz6969.lanzoui.com/s/home3  <br><br> https://xyz6969.lanzoui.com/s/home4  <br><br> https://xyz6969.lanzoui.com/s/home5");
        } else {
            m10437q1(this.tvContent, "你正在使用的 App 疑似是非法破解的版本，非法破解版可能会被恶意植入病毒，请谨慎使用。<br><br>我们的 App不含任何侵犯用户隐私的代码，也不会包含任何流氓功能，请放心使用。<br><br>你可以通过以下几个渠道下载正版：<br><br>2.加入telegram群获取下载链接<br> https://t.me/mmfygf<br><br>3.网盘下载<br> https://mmhy.lanzouw.com/s/gardenhome  <br><br> https://mmhy.lanzouw.com/s/gardenhome2  <br><br> https://mmhy.lanzouw.com/s/gardenhome3  <br><br> https://mmhy.lanzouw.com/s/gardenhome4");
        }
    }

    public static boolean m10453l0() {
        return "Sexyhub".equals("Sexyhub");
    }

    public static void m10437q1(TextView textView, String str) {
        if (Build.VERSION.SDK_INT >= 24) {
            textView.setText(Html.fromHtml(str, 0));
        } else {
            textView.setText(Html.fromHtml(str));
        }
    }



    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
    }

    public static void m9048l(Context context) {
        m4426w(context, UpdateActivity.class);
    }

    public static void m4426w(Context context, Class cls) {
        context.startActivity(new Intent(context, cls));
    }
}