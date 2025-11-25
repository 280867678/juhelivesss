package com.comeback.data.ui.main;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.comeback.data.App;
import com.comeback.data.base.BaseActivity;
import com.comeback.data.network.ApiService;
import com.comeback.data.network.NetHelper;
import com.comeback.data.ui.main.bean.C1480AD;
import com.comeback.data.ui.main.bean.ConfigBean;
import com.comeback.data.util.SPHelper;
import com.sexy.hub.R;


import java.io.IOException;

import butterknife.BindView;
import butterknife.OnClick;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class LauncherActivity extends BaseActivity {
    /* renamed from: k */
    public static String[] f2751k = {"android.permission.READ_PHONE_STATE"};

    /* renamed from: b */
    public boolean f2752b;

    /* renamed from: c */
    public boolean f2753c;

    /* renamed from: d */
    public boolean f2754d;
    @BindView(R.id.fl_ad)
    public FrameLayout flAd;
    @BindView(R.id.fl_progress)
    public FrameLayout flProgress;

    /* renamed from: i */
    public Call<ResponseBody> f2759i;
    @BindView(R.id.iv_cover)
    public ImageView ivCover;
    @BindView(R.id.ll_logo)
    public LinearLayout llLogo;
    @BindView(R.id.tv_count)
    public TextView tvCount;
    @BindView(R.id.tv_name)
    public TextView tvName;
    @BindView(R.id.tv_name1)
    public TextView tvName1;


    public int f2755e = 7;
    public int f2757g = 6;
    public C1480AD f2760j = null;

    @Override
    public int mo8637d() {
        return R.layout.activity_launcher;
    }

    @Override
    public void mo8636e() {
        if (!"sexhub".equals("sexhub")) {
            this.tvName.setText("秘密");
            this.tvName1.setText("花园");
        }
        m9872i();


//        InterfaceC5376d<ResponseBody> m3775c = C3937c.m3766a().m3775c(BuildConfig.URL_CONFIG);
//        this.f2759i = m3775c;
//        m3775c.mo135e(new p090g.p135e.p136a.p146j.p160c0.LauncherActivity(this));
        //"https://seyhu.oss-cn-hangzhou.aliyuncs.com/cc3.jpg"
        Call<ResponseBody> m3775c = NetHelper.m3766a().m3775c("https://ahuab.s3.ap-northeast-3.amazonaws.com/cc3.jpg");
        this.f2759i = m3775c;
        m3775c.enqueue(new Callback<ResponseBody>() {
            @Override
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                if (response.raw().code() > 300) {
                    m9075m();
                    return;
                }
//                try {
//                    Log.e("response::",response.body().string());
//                } catch (IOException e) {
//                    e.printStackTrace();
//                }
                try {
                    App.f283b.m9879c(response.body().string());
                    f2753c = true;
                    f2760j = App.f286e.getLaunch();
                    m9076l(LauncherActivity.this);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }

            @Override
            public void onFailure(Call<ResponseBody> call, Throwable t) {
                m9075m();
            }
        });



        m9072p();
    }

    public static void m9075m() {
//        if (launcherActivity == null) {
//            throw null;
//        }
//        InterfaceC5376d<ResponseBody> m3775c = C3937c.m3766a().m3775c(BuildConfig.URL_CONFIGG);
//        launcherActivity.f2759i = m3775c;
//        m3775c.mo135e(new C3795k(launcherActivity));
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
    }

    @Override
    // com.comeback.data.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        Call<ResponseBody> interfaceC5376d = this.f2759i;
        if (interfaceC5376d != null) {
            interfaceC5376d.cancel();
        }
        this.tvName.removeCallbacks(this.f2756f);
        this.tvCount.removeCallbacks(this.f2758h);
    }

    @Override
    // androidx.fragment.app.FragmentActivity, android.app.Activity, androidx.core.app.ActivityCompat.OnRequestPermissionsResultCallback
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        if (i != 1) {
            return;
        }
        if (iArr.length <= 0 || iArr[0] != 0) {
            new AlertDialog.Builder(this)
                    .setTitle("提示")
                    .setMessage("我们不会泄露您的信息，请放心给予必要的权限，以便于给你们带来更好的体验。")
                    .setNegativeButton("好的", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            m9072p();
                            dialog.dismiss();
                        }
                    }).show();
        } else {
            mo8636e();
        }
    }

    @Override
    // com.comeback.data.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.f2752b) {
            m9073o();
        }
    }

    @OnClick
    public void onViewClicked(View view) {
        int id = view.getId();
        if (id != R.id.iv_cover) {
            if (id != R.id.tv_count) {
                return;
            }
            m9073o();
            return;
        }
        this.tvCount.removeCallbacks(this.f2756f);
        try {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse(this.f2760j.getTargetUrl())));
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.f2752b = true;
    }

    public void m9072p() {
        try {
            if (ContextCompat.checkSelfPermission(this, "android.permission.READ_PHONE_STATE") != 0) {
                ActivityCompat.requestPermissions(this, f2751k, 1);
            } else {
                m9074n();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Runnable f2758h = new Runnable() {
        @Override
        public void run() {


            int i = f2757g;
            int i2 = i - 1;
            f2757g = i2;
            if (i > 2) {
                tvCount.setText(String.valueOf(i2));

                tvCount.postDelayed(f2756f, 1200L);
                return;
            }
            f2757g = i2 - 1;
            if (i2 <= 0) {
                m9073o();
                return;
            }
            tvCount.setText("跳过");
            tvCount.setClickable(true);

            tvCount.postDelayed(f2756f, 1200L);
        }
    };

    public Runnable f2756f = new Runnable() {
        @Override
        public void run() {

            int i = f2755e - 1;
            f2755e = i;
            if (i > 0) {
                tvName.postDelayed(f2756f, 250L);
            } else if (i == 0) {
                tvName.postDelayed(f2756f, 500L);
            } else {
                f2754d = true;
                m9076l(LauncherActivity.this);
            }
        }
    };

    public static void m9076l(LauncherActivity launcherActivity) {
        if (launcherActivity.f2754d) {
            if (launcherActivity.f2753c) {
                ConfigBean configBean = App.f286e;
                launcherActivity.m9073o();
                return;
            }
            launcherActivity.llLogo.setVisibility(View.GONE);
            launcherActivity.flProgress.setVisibility(View.VISIBLE);
        }
    }

    public final void m9073o() {
        if ("sexhub".equals("sexhub")) {
            MainActivity.m9062u(this, MainActivity.class);
        } else {
            SecretGardenActivity.m9049v(this);
        }
        finish();
    }

    public final void m9074n() {
        if (SPHelper.m3518b().f11014a.getLong("first_time", -1L) == -1) {
            SPHelper m3518b = SPHelper.m3518b();
            long currentTimeMillis = System.currentTimeMillis();
            if (m3518b == null) {
                throw null;
            }
            m3518b.f11014a.edit().putLong("first_time", currentTimeMillis).apply();
        }
        this.tvName.postDelayed(this.f2756f, 250L);
    }


}