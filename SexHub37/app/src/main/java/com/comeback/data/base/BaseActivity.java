package com.comeback.data.base;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Window;
import android.view.WindowManager;

import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.ColorUtils;
import androidx.recyclerview.widget.RecyclerView;

import com.comeback.data.ui.main.UpdateActivity;
import com.comeback.data.ui.main.adapter.MainAdapter;
import com.comeback.data.ui.main.bean.HomeBean;
import com.comeback.data.util.SPHelper;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

import rx.subscriptions.CompositeSubscription; //导入依赖的package包/类

import butterknife.ButterKnife;

public abstract class BaseActivity extends AppCompatActivity {

    public CompositeSubscription f299a = new CompositeSubscription();
    public abstract int mo8637d();

    public void mo8643c(Intent intent) {
    }

    public abstract void mo8636e();


    public void m9872i() {
        getWindow().getDecorView().setSystemUiVisibility(1280);
        getWindow().setStatusBarColor(0);
    }


    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(mo8637d());
        mo8643c(getIntent());
        ButterKnife.bind(this);
        mo8636e();
        if (getClass().getName().equals("com.comeback.data.ui.main.MainActivity")) {
            try {
                Field declaredField = Class.forName(getClass().getName()).getDeclaredField("rvList");
                declaredField.setAccessible(true);
                for (HomeBean t : ((MainAdapter) ((RecyclerView) declaredField.get(this)).getAdapter()).f297b) {
                    if (!TextUtils.isEmpty(t.getIconUrl()) && t.isReal()) {
                        return;
                    }
                }
                if (System.currentTimeMillis() - SPHelper.m3518b().f11014a.getLong("first_time", -1L) > 259200000) {
                    UpdateActivity.m9048l(this);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        if (getClass().getName().equals("com.comeback.data.ui.main.SecretGardenActivity")) {
            try {
                Field declaredField2 = Class.forName(getClass().getName()).getDeclaredField("rvAd");
                declaredField2.setAccessible(true);
                for (HomeBean t2 : ((MainAdapter) ((RecyclerView) declaredField2.get(this)).getAdapter()).f297b) {
                    if (!TextUtils.isEmpty(t2.getIconUrl()) && t2.isReal()) {
                        return;
                    }
                }
                if (System.currentTimeMillis() - SPHelper.m3518b().f11014a.getLong("first_time", -1L) > 259200000) {
                    UpdateActivity.m9048l(this);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f299a.unsubscribe();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();

    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();

    }

    public void m9874g() {
        getWindow().setFlags(1024, 1024);
    }


    public void m9871j(@ColorInt int i) {
        if (Build.VERSION.SDK_INT >= 23) {
            getWindow().addFlags(Integer.MIN_VALUE);
            getWindow().clearFlags(67108864);
            getWindow().setStatusBarColor(i);
            if (!(ColorUtils.calculateLuminance(i) >= 0.5d)) {
                getWindow().getDecorView().setSystemUiVisibility(0);
                return;
            }
            m9876b(getWindow(), true);
            m9877a(getWindow(), true);
            getWindow().getDecorView().setSystemUiVisibility(8192);
        }
    }


    public static boolean m9876b(Window window, boolean z) {
        boolean z2 = false;
        if (window != null) {
            Class<?> cls = window.getClass();
            try {
                Class<?> cls2 = Class.forName("android.view.MiuiWindowManager$LayoutParams");
                int i = cls2.getField("EXTRA_FLAG_STATUS_BAR_DARK_MODE").getInt(cls2);
                Method method = cls.getMethod("setExtraFlags", Integer.TYPE, Integer.TYPE);
                if (z) {
                    method.invoke(window, Integer.valueOf(i), Integer.valueOf(i));
                    z2 = true;
                } else {
                    method.invoke(window, 0, Integer.valueOf(i));
                    z2 = true;
                }
            } catch (Exception e) {
            }
        }
        return z2;
    }


    public static boolean m9877a(Window window, boolean z) {
        if (window == null) {
            return false;
        }
        try {
            WindowManager.LayoutParams attributes = window.getAttributes();
            Field declaredField = WindowManager.LayoutParams.class.getDeclaredField("MEIZU_FLAG_DARK_STATUS_BAR_ICON");
            Field declaredField2 = WindowManager.LayoutParams.class.getDeclaredField("meizuFlags");
            declaredField.setAccessible(true);
            declaredField2.setAccessible(true);
            int i = declaredField.getInt(null);
            int i2 = declaredField2.getInt(attributes);
            declaredField2.setInt(attributes, z ? i | i2 : (i ^ (-1)) & i2);
            window.setAttributes(attributes);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

}
