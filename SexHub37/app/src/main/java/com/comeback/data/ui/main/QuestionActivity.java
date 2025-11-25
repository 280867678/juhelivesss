package com.comeback.data.ui.main;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

import com.comeback.data.base.BaseActivity;
import com.sexy.hub.R;

public class QuestionActivity extends BaseActivity {


    @Override
    public int mo8637d() {
        return R.layout.activity_question;
    }

    @Override
    public void mo8636e() {
        m9871j(-1);
    }

    public static void m9060l(Context context) {
        m4426w(context, QuestionActivity.class);
    }



    public static void m4426w(Context context, Class cls) {
        context.startActivity(new Intent(context, cls));
    }
}