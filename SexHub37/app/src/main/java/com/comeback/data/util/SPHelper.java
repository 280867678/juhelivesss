package com.comeback.data.util;

import android.content.SharedPreferences;
import android.text.TextUtils;

import com.comeback.data.App;

public class SPHelper {

    public static final String f11012b = "sexhub";

    public static SPHelper f11013c = null;

    public SharedPreferences f11014a;

    public SPHelper() {
        App app = App.f283b;
        TextUtils.isEmpty(f11012b);
        this.f11014a = app.getSharedPreferences(f11012b, 0);
    }

    public static SPHelper m3518b() {
        if (f11013c == null) {
            f11013c = new SPHelper();
        }
        return f11013c;
    }

    public String m3516d(String str) {
        return str == null ? "" : this.f11014a.getString(str, "");
    }


    public void m3512h(String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        this.f11014a.edit().putString(str, str2).commit();
    }

    public void m3514f(String str, boolean z) {
        if (str == null) {
            return;
        }
        this.f11014a.edit().putBoolean(str, z).apply();
    }

    public void m3513g(String str, int i) {
        if (str == null) {
            return;
        }
        this.f11014a.edit().putInt(str, i).apply();
    }

    public String m3515e(String str, String str2) {
        return str == null ? "" : this.f11014a.getString(str, str2);
    }


}
