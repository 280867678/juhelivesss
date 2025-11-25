package com.comeback.data.ui.commom;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

import com.comeback.data.base.BaseActivity;
import com.sexy.hub.R;

public class PlayActivity extends BaseActivity {


    @Override
    public int mo8637d() {
        return R.layout.activity_xj_play;
    }

    @Override
    public void mo8636e() {

    }


    public static void m9693m(@NonNull Context context, @NonNull String str, String str2) {
        Intent intent = new Intent(context, PlayActivity.class);
        m4464A("QhAP", intent, str, "WQMOAQ==", str2, context, intent);
    }

    public static void m4464A(String str, Intent intent, String str2, String str3, String str4, Context context, Intent intent2) {
        intent.putExtra(str, str2);
        intent.putExtra(str3, str4);
        context.startActivity(intent2);
    }
}