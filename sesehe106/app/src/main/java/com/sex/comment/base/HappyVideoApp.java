package com.sex.comment.base;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;

import java.util.HashMap;


//import android.os.util.C0484hN;
//import android.p000os.util.C0643l0;
//import android.p000os.util.C0699mm;
//import android.p000os.util.C0734nm;
//import android.p000os.util.InterfaceC0194cj;
//import android.p000os.util.InterfaceC0256dj;
//import android.p000os.util.InterfaceC0981ui;
//import android.p000os.util.InterfaceC1018vi;
//import android.p000os.util.InterfaceC1089xi;
//import android.p000os.util.utilpiC0837qi;
//import android.p000os.util.utilpiC0874ri;
//import android.p000os.util.xk0;

import androidx.annotation.NonNull;
import androidx.multidex.MultiDex;


import com.scwang.smart.refresh.footer.ClassicsFooter;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;

import com.scwang.smart.refresh.layout.api.RefreshFooter;
import com.scwang.smart.refresh.layout.api.RefreshHeader;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.DefaultRefreshFooterCreator;
import com.scwang.smart.refresh.layout.listener.DefaultRefreshHeaderCreator;
import com.sex.comment.R;
import com.tencent.mmkv.MMKV;
import com.tencent.smtt.export.external.TbsCoreSettings;
import com.tencent.smtt.sdk.QbSdk;


public class HappyVideoApp extends Application {




    @Override // android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
        MultiDex.install(this);
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
//        C0484hN.m8083d(this);
        MMKV.initialize(this);
        SmartRefreshLayout.setDefaultRefreshFooterCreator(new DefaultRefreshFooterCreator() {
            @NonNull
            @Override
            public RefreshFooter createRefreshFooter(@NonNull Context context, @NonNull RefreshLayout layout) {
//                return HappyVideoApp.m4539b(context, layout);
                //指定为经典Footer，默认是 BallPulseFooter
                return new ClassicsFooter(context).setDrawableSize(20);

            }
        });
        SmartRefreshLayout.setDefaultRefreshHeaderCreator(new DefaultRefreshHeaderCreator() {
            @NonNull
            @Override
            public RefreshHeader createRefreshHeader(@NonNull Context context, @NonNull RefreshLayout layout) {
//                return HappyVideoApp.m4538c(context, layout);
                layout.setPrimaryColorsId(R.color.purple_200, android.R.color.white);//全局设置主题颜色
                return new ClassicsHeader(context);//.setTimeFormat(new DynamicTimeFormat("更新于 %s"));//指定为经典Header，默认是 贝塞尔雷达Header

            }
        });

//        SmartRefreshLayout.setDefaultRefreshFooterCreator(new InterfaceC0194cj() { // from class: android.os.util.tj
//            @Override // android.p000os.util.InterfaceC0194cj
//            /* renamed from: b */
//            public final InterfaceC0981ui mo6292b(Context context, InterfaceC1089xi interfaceC1089xi) {
//                return HappyVideoApp.m4539b(context, interfaceC1089xi);
//            }
//        });
//        SmartRefreshLayout.setDefaultRefreshHeaderCreator(new InterfaceC0256dj() { // from class: android.os.util.sj
//            @Override // android.p000os.util.InterfaceC0256dj
//            /* renamed from: b */
//            public final InterfaceC1018vi mo6489b(Context context, InterfaceC1089xi interfaceC1089xi) {
//                return HappyVideoApp.m4538c(context, interfaceC1089xi);
//            }
//        });

        HashMap hashMap = new HashMap();
        hashMap.put(TbsCoreSettings.TBS_SETTINGS_USE_SPEEDY_CLASSLOADER, Boolean.TRUE);
        hashMap.put(TbsCoreSettings.TBS_SETTINGS_USE_DEXLOADER_SERVICE, Boolean.TRUE);
        QbSdk.initTbsSettings(hashMap);

        String property = System.getProperty("http.proxyHost");
        String property2 = System.getProperty("http.proxyPort");
        if (property2 == null) {
            property2 = "-1";
        }
        int parseInt = Integer.parseInt(property2);
        if (TextUtils.isEmpty(property) || parseInt == -1) {
            return;
        }

    }
}
