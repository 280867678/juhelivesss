package com.comeback.data.ui.main;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

import com.sexy.hub.R;

public class SecretGardenActivity extends AppCompatActivity {

    public static void m9049v(Context context) {
//        outline.m4426w(context, SecretGardenActivity.class);
        context.startActivity(new Intent(context, SecretGardenActivity.class));
    }


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_secret_garden);
    }
}