package com.comeback.data;

import android.content.Context;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.multidex.MultiDexApplication;

import com.comeback.data.ui.main.bean.ConfigBean;
import com.comeback.data.ndk.SignHelper;
import com.comeback.data.ui.main.bean.ConfigBean;
//import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.comeback.data.util.AES;
import com.comeback.data.util.SPHelper;
import com.google.gson.Gson;
//import com.scwang.smart.refresh.footer.ClassicsFooter;
//import com.scwang.smart.refresh.header.ClassicsHeader;
//import com.scwang.smart.refresh.layout.SmartRefreshLayout;
//import com.scwang.smart.refresh.layout.api.RefreshFooter;
//import com.scwang.smart.refresh.layout.api.RefreshHeader;
//import com.scwang.smart.refresh.layout.api.RefreshLayout;
//import com.scwang.smart.refresh.layout.listener.DefaultRefreshFooterCreator;
//import com.scwang.smart.refresh.layout.listener.DefaultRefreshHeaderCreator;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.DefaultRefreshFooterCreator;
import com.scwang.smartrefresh.layout.api.DefaultRefreshHeaderCreator;
import com.scwang.smartrefresh.layout.api.RefreshFooter;
import com.scwang.smartrefresh.layout.api.RefreshHeader;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.footer.ClassicsFooter;
import com.scwang.smartrefresh.layout.header.ClassicsHeader;
import com.sexy.hub.R;
import com.tencent.smtt.sdk.QbSdk;

import java.io.PrintStream;

import io.realm.gradle.Realm;


public class App extends MultiDexApplication {

    /* renamed from: b */
    public static App f283b;

    /* renamed from: c */
    public static int f284c;

    /* renamed from: d */
    public static int f285d;

    /* renamed from: e */
    public static ConfigBean f286e;

    /* renamed from: a */
//    public M3U8DownloadTask f287a;



    public void m9879c(String str) {
        Log.e("App.m9879c:",str);
        String str2;
        try {
            if (TextUtils.isEmpty(str)) {
                str2 = SPHelper.m3518b().m3516d("config_cache");
            } else {
                //str2 = "";
//                str2 = PlaybackStateCompatApi21.m10521J(str);
                str2= AES.Decrypt(str);
                SPHelper.m3518b().m3512h("config_cache", "");
            }
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            Log.e("App.m9879c22222:",str2);
            ConfigBean configBean = (ConfigBean) new Gson().fromJson(str2, ConfigBean.class);
            f286e = configBean;
            Constant.m3533a(configBean);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }



    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        f283b = this;
//        SignHelper.validitySign(this);

        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        f285d = displayMetrics.widthPixels;
        f284c = displayMetrics.heightPixels;
        QbSdk.initX5Environment(this, new QbSdk.PreInitCallback() {
            @Override
            public void onCoreInitFinished() {

            }

            @Override
            public void onViewInitFinished(boolean b) {
                PrintStream printStream = System.out;
//                StringFog.m4028a("CVxdWlVNBwcrRtH55Y/E4NLu9YvX6Q==");
            }
        });
        SmartRefreshLayout.setDefaultRefreshHeaderCreator(new DefaultRefreshHeaderCreator() { // from class: g.e.a.b
            @Override // p090g.p364k.p365a.p366a.p367f.DefaultRefreshHeaderCreator
            /* renamed from: a */
            public final RefreshHeader createRefreshHeader(Context context, RefreshLayout refreshLayout) {
//                return App.m9881a(context, refreshLayout);

                refreshLayout.setPrimaryColorsId(R.color.bg_transparent100, R.color.colorAccent);
                return new ClassicsHeader(context);

            }
        });
        SmartRefreshLayout.setDefaultRefreshFooterCreator(new DefaultRefreshFooterCreator() { // from class: g.e.a.a
            @Override // p090g.p364k.p365a.p366a.p367f.DefaultRefreshFooterCreator
            /* renamed from: a */
            public final RefreshFooter createRefreshFooter(Context context, RefreshLayout refreshLayout) {
//                return App.m9880b(context, refreshLayout);
                ClassicsFooter classicsFooter = new ClassicsFooter(context);
//                ImageView imageView = classicsFooter.mArrowView;
//                ImageView imageView2 = classicsFooter.mProgressView;
//                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
//                ViewGroup.LayoutParams layoutParams2 = imageView2.getLayoutParams();
//                int m1708d = SmartUtil.m1708d(20.0f);
//                layoutParams2.width = m1708d;
//                layoutParams.width = m1708d;
//                int m1708d2 = SmartUtil.m1708d(20.0f);
//                layoutParams2.height = m1708d2;
//                layoutParams.height = m1708d2;
//                imageView.setLayoutParams(layoutParams);
//                imageView2.setLayoutParams(layoutParams2);
                return classicsFooter;

            }
        });
        SPHelper.m3518b();//C4120j.m3518b();




//        Realm.init(this); //C4982x.m1153R(this);
//        RealmConfiguration.C4938a c4938a = new RealmConfiguration.C4938a(BaseRealm.f16655g);
//        if ("cache.realm".isEmpty()) {
//            throw new IllegalArgumentException("A non-empty filename must be provided");
//        }
//        c4938a.f16693b = "cache.realm";
//        c4938a.f16697f = true;
//        C4982x.m1151T(c4938a.m1232a());
//        RealmHelper.m3522d(C4982x.m1155P());
//        m9879c("");

//        RealmConfiguration realmConfiguration = new RealmConfiguration
//                .Builder()
//                .name("myRealm.realm")
//                .deleteRealmIfMigrationNeeded()
//                .build();
//        Realm.setDefaultConfiguration(realmConfiguration);
    }
}
