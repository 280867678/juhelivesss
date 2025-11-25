package com.comeback.data.ui.md;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

import com.comeback.data.base.BaseAbstractAdapter;
import com.comeback.data.base.BaseRefreshActivity;

public class ChanelActivity extends BaseRefreshActivity {

//    @Override
//    protected void onCreate(Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        setContentView(R.layout.activity_chanel);
//    }




    public static void m8984t(Context context, String str, String str2) {
        Intent intent = new Intent(context, ChanelActivity.class);
        m4464A("WQMOAQ==", intent, str, "VAoCCg4fcF0=", str2, context, intent);
    }

    public static void m4464A(String str, Intent intent, String str2, String str3, String str4, Context context, Intent intent2) {
        intent.putExtra(str, str2);
        intent.putExtra(str3, str4);
        context.startActivity(intent2);
    }

    @Override
    public BaseAbstractAdapter mo8654l() {
        return null;
    }

    @Override
    public void mo8642p(int i) {

    }
}