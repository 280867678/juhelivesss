package com.comeback.data.util;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

import androidx.annotation.DrawableRes;

import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.request.BaseRequestOptions;
import com.comeback.data.App;
import com.sexy.hub.R;

public class GlideUtil {

    public static void m10429t0(String str, ImageView imageView) {
        m10432s0(App.f283b, str, imageView, R.drawable.default_img_bg, null);
    }

    @SuppressLint({"CheckResult"})
    /* renamed from: s0 */
    public static void m10432s0(Context context, String str, ImageView imageView, @DrawableRes int i, BaseRequestOptions baseRequestOptions) {
        RequestBuilder<Drawable> mo3987p = Glide.with(context).load(str);
        if (i != 0) {
            mo3987p.fallback(i);
        }
        if (baseRequestOptions != null) {
            mo3987p.apply(baseRequestOptions);
        }
        mo3987p.into(imageView);
    }


}
