package com.comeback.data.ui.main;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.PointerIconCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import android.text.TextUtils;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.comeback.data.App;
import com.comeback.data.Constant;
import com.comeback.data.base.BaseActivity;
import com.comeback.data.other.han;
import com.comeback.data.ui.H5.H5Activity;
import com.comeback.data.ui.main.adapter.MainAdapter;
import com.comeback.data.ui.main.bean.BannerInterface;
import com.comeback.data.ui.main.bean.ConfigBean;
import com.comeback.data.ui.main.bean.HomeBean;
import com.comeback.data.ui.main.bean.InstallTask;
import com.comeback.data.ui.md.MdActivity;
import com.comeback.data.util.SPHelper;
import com.comeback.data.widget.MarqueeTextView;
import com.comeback.data.widget.viewpager.AdPagerAdapter;
import com.comeback.data.widget.viewpager.PageView;
import com.sexy.hub.R;
import com.tencent.smtt.sdk.TbsVideoCacheTask;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;

import butterknife.BindView;

public class MainActivity extends BaseActivity implements Toolbar.OnMenuItemClickListener,View.OnClickListener {
    @BindView(R.id.banner)
    public PageView banner;

    /* renamed from: c */
    public boolean f2770c;
    @BindView(R.id.iv_bg)
    public ImageView iv_bg;
    @BindView(R.id.ll_notice)
    public LinearLayout llNotice;
    @BindView(R.id.rv_list)
    public RecyclerView rvList;
    @BindView(R.id.toolbar)
    public Toolbar toolbar;
    @BindView(R.id.tv_notice)
    public MarqueeTextView tvNotice;
    @BindView(R.id.tv_version)
    public TextView tv_version;

    /* renamed from: b */
    public int[][] f2769b = {new int[]{16, 20, 21, 7}, new int[]{4, 1, 10, 15}, new int[]{5, 2, 14, 23}, new int[]{8, 7, 25, 3}, new int[]{12, 17, 26, 16}, new int[]{9, 23, 24, 4}, new int[]{15, 3, 5, 17}};

    public static void m9062u(Context context, Class cls) {
//        outline.m4426w(context, MainActivity.class);

        context.startActivity(new Intent(context, cls));
    }

    @Override
    public int mo8637d() {
        return R.layout.activity_main;
    }


    public MainAdapter.InterfaceC1478a f2771d = new MainAdapter.InterfaceC1478a() { // from class: g.e.a.j.c0.d
        @Override // com.comeback.data.p043ui.main.adapter.MainAdapter.InterfaceC1478a
        /* renamed from: a */
        public void mo3937a(HomeBean homeBean) {
            m9067p(homeBean);
        }
    };



    @Override
    public boolean onMenuItemClick(MenuItem item) {
        return false;
    }


    @Override // com.comeback.data.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        han.diaoyon(this);
        super.onResume();
        if (this.f2770c) {
            m9065r();
        }
    }

    public final void m9065r() {
        InstallTask task;
        MainAdapter mainAdapter = new MainAdapter(this);
        this.rvList.setLayoutManager(new GridLayoutManager(this, 5));
        this.rvList.setAdapter(mainAdapter);
        mainAdapter.f2810d = this.f2771d;
        List arrayList = new ArrayList();
        List arrayList2 = new ArrayList();
        ConfigBean configBean = App.f286e;
        List extra = (configBean == null || configBean.getExtra() == null) ? arrayList2 : App.f286e.getExtra();
        arrayList.add(new HomeBean("聚合直播", R.mipmap.icon_launcher, 1, "直播聚合，你懂的"));
        arrayList.add(new HomeBean("香蕉视频", R.mipmap.launcher_xj, 5, "🍌真香"));
        arrayList.add(new HomeBean("麻豆TV", R.mipmap.launcher_mdtv, 45, ""));
        arrayList.add(new HomeBean("91TV", R.mipmap.launcher_91tv, 48, ""));
        arrayList.add(new HomeBean("Lutube", R.mipmap.launcher_lutube, 9, "老牌看片，经典岛国大片"));
        arrayList.add(new HomeBean("Fulao2", R.mipmap.launcher_fl2, 12, "听说看多了弟弟需要用手扶"));
        arrayList.add(new HomeBean("INS社区", R.mipmap.launcher_ins, 47, ""));
        arrayList.add(new HomeBean("G點視頻", R.mipmap.launcher_gdian, 49, ""));
        arrayList.add(new HomeBean("水果派", R.mipmap.launcher_pie, 51, ""));
        arrayList.add(new HomeBean("全网吃瓜", R.mipmap.launcher_melon, 52, ""));
        arrayList.add(new HomeBean("芭乐视频", R.mipmap.launcher_bale, 27, "群友投稿要求添加的app"));
        arrayList.add(new HomeBean("草莓视频", R.mipmap.launcher_cm, 33, "群友投稿要求添加的app"));
        arrayList.add(new HomeBean("猫咪", R.mipmap.launcher_mm, 4, "宅男福利社区，老牌最稳定app"));
        arrayList.add(new HomeBean("JavDB", R.mipmap.launcher_jav, 38, "种子番号搜索"));
        arrayList.add(new HomeBean("聚合楼凤", R.mipmap.icon_launcher, 40, "全部楼凤聚合"));
        arrayList.add(new HomeBean("微杏楼凤", R.mipmap.launcher_wx, 7, "寂寞就来这里找妹子"));
        arrayList.add(new HomeBean("资源站", R.mipmap.launcher_lnkl, 43, "超级丰富的影视资源～"));
        arrayList.add(new HomeBean("电视直播", R.mipmap.launcher_tv_live, 53, "超级丰富的影视资源～"));
        arrayList.add(new HomeBean("迷妹漫画", R.mipmap.launcher_mimei, 30, "群友投稿要求添加的漫画app"));
        arrayList.add(new HomeBean("韩漫小说", R.mipmap.launcher_slf, 44, "群友投稿要求添加的漫画app"));
        arrayList.add(new HomeBean("小说", R.mipmap.launcher_dytb, 8, "专注岛国大片"));
        arrayList.add(new HomeBean("快猫", R.mipmap.ic_km, 3, "快猫app，记录你的美好回忆"));
        arrayList.add(new HomeBean("新版快猫", R.mipmap.ic_km, 21, "快猫app，记录你的美好回忆"));
        arrayList.add(new HomeBean("银杏 FM", R.mipmap.launcher_yx, 29, "很棒的有声小说资源"));
        arrayList.add(new HomeBean("分享", R.drawable.ic_set_share, 18, "好东西怎么可以一个人私藏"));
        arrayList.add(new HomeBean("我的收藏", R.drawable.ic_set_collet, PointerIconCompat.TYPE_CONTEXT_MENU, "好东西怎么可以一个人私藏"));
        arrayList.add(new HomeBean("缓存中心", R.drawable.ic_set_download, PointerIconCompat.TYPE_HAND, "好东西怎么可以一个人私藏"));
        arrayList.add(new HomeBean("常见问题", R.drawable.ic_set_question, PointerIconCompat.TYPE_HELP, "好东西怎么可以一个人私藏"));
        if (!TextUtils.isEmpty(Constant.f10964e0)) {
            extra.add(new HomeBean("apk合集", R.mipmap.icon_launcher, 42, "收藏网址永远不会迷路", Constant.f10964e0));
        }
        for (int i = 0; arrayList.size() > i && extra.size() > i; i++) {
            arrayList.add(i * 5, extra.get(i));
        }
        ConfigBean configBean2 = App.f286e;
        if (configBean2 != null && (task = configBean2.getTask()) != null && !m10442p(task.getPackageName())) {
            if (task.getLockType() != -1) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    HomeBean homeBean = (HomeBean) it.next();
                    if (homeBean.getType() == task.getLockType()) {
                        homeBean.setTask(task);
                    }
                }
            } else {
                try {
                    int[] iArr = this.f2769b[(int) (((((System.currentTimeMillis() / 1000) / 60) / 60) / 24) % 7)];
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        HomeBean homeBean2 = (HomeBean) it2.next();
                        if (homeBean2.getType() == iArr[0] || homeBean2.getType() == iArr[1] || homeBean2.getType() == iArr[2] || homeBean2.getType() == iArr[3]) {
                            homeBean2.setTask(task);
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        mainAdapter.mo9868b(arrayList, mainAdapter.f297b.size());
    }


    boolean isForce;
    AlertDialog create3;
    @Override
    public void mo8636e() {
        RenderScript create = RenderScript.create(this);
        Bitmap decodeResource = BitmapFactory.decodeResource(getResources(), R.drawable.bg_home1);
        Allocation createFromBitmap = Allocation.createFromBitmap(create, decodeResource);
        Allocation createTyped = Allocation.createTyped(create, createFromBitmap.getType());
        ScriptIntrinsicBlur create2 = ScriptIntrinsicBlur.create(create, Element.U8_4(create));
        create2.setInput(createFromBitmap);
        create2.forEach(createTyped);
        createTyped.copyTo(decodeResource);
        create.destroy();
        this.iv_bg.setImageBitmap(decodeResource);
        this.toolbar.setOnMenuItemClickListener(this);
        Toolbar toolbar = this.toolbar;
        toolbar.setTitle(getString(R.string.app_name) + " v" + m10507Q(this));
        TextView textView = this.tv_version;
        textView.setText(getString(R.string.app_name) + " v" + m10507Q(this));
        ConfigBean configBean = App.f286e;
        if (configBean != null && configBean.getBanner() != null) {
            this.banner.m8585a(App.f286e.getBanner(), new AdPagerAdapter.InterfaceC1878a() { // from class: g.e.a.j.c0.e
                @Override // com.comeback.data.widget.viewpager.AdPagerAdapter.InterfaceC1878a
                /* renamed from: a */
                public final void mo3534a(BannerInterface bannerInterface) {
                    m9066q(bannerInterface);
                }
            });
            this.banner.setVisibility(View.VISIBLE);
        }
        ConfigBean configBean2 = App.f286e;
        if (configBean2 != null) {
            if (m10509P(this) < configBean2.getVersionNo()) {
                String updateNotice = configBean2.getUpdateNotice();
                List<String> allUpdateUrl = configBean2.getAllUpdateUrl();
                isForce = configBean2.isForce();
                View inflate = View.inflate(this, R.layout.dialog_update2, null);
                create3 = new AlertDialog.Builder(this).setView(inflate).setCancelable(false).create();
                TextView textView2 = (TextView) inflate.findViewById(R.id.tv_title);
                TextView textView3 = (TextView) inflate.findViewById(R.id.tv_message);
                TextView textView4 = (TextView) inflate.findViewById(R.id.tv_confirm);
                TextView textView5 = (TextView) inflate.findViewById(R.id.tv_confirm2);
                TextView textView6 = (TextView) inflate.findViewById(R.id.tv_confirm3);
                TextView textView7 = (TextView) inflate.findViewById(R.id.tv_confirm4);
                int size = allUpdateUrl.size();
                if (size != 2) {
                    if (size != 3) {
                        if (size == 4) {
                            textView7.setTag(allUpdateUrl.get(3));
                            textView7.setVisibility(View.VISIBLE);
                        }
                        textView4.setTag(allUpdateUrl.get(0));
                        TextView textView8 = (TextView) inflate.findViewById(R.id.tv_cancel);
                        View findViewById = inflate.findViewById(R.id.view_divide);
                        textView4.setText("立即更新");
                        textView8.setText("下次再说");
                        textView8.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {
                                create3.dismiss();
                            }
                        });

                        textView4.setOnClickListener(this);
                        textView5.setOnClickListener(this);
                        textView6.setOnClickListener(this);
                        textView7.setOnClickListener(this);
                        findViewById.setVisibility(!isForce ? View.GONE : View.VISIBLE);
                        textView8.setVisibility(!isForce ? View.GONE : View.VISIBLE);
                        textView2.setText("检测到新版本");
                        textView3.setText(updateNotice);
                        create3.show();
                        this.tvNotice.setText(configBean2.getUpdateNotice());
                        this.llNotice.setVisibility(!TextUtils.isEmpty(configBean2.getUpdateNotice()) ? View.GONE : View.VISIBLE);
                    }
                    textView6.setTag(allUpdateUrl.get(2));
                    textView6.setVisibility(View.VISIBLE);
                }
                textView5.setTag(allUpdateUrl.get(1));
                textView5.setVisibility(View.VISIBLE);
                textView4.setTag(allUpdateUrl.get(0));
                TextView textView82 = (TextView) inflate.findViewById(R.id.tv_cancel);
                View findViewById2 = inflate.findViewById(R.id.view_divide);
                textView4.setText("立即更新");
                textView82.setText("下次再说");
                textView82.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        create3.dismiss();
                    }
                });

                textView4.setOnClickListener(this);
                textView5.setOnClickListener(this);
                textView6.setOnClickListener(this);
                textView7.setOnClickListener(this);
                findViewById2.setVisibility(!isForce ? View.GONE : View.VISIBLE);
                textView82.setVisibility(!isForce ? View.GONE : View.VISIBLE);
                textView2.setText("检测到新版本");
                textView3.setText(updateNotice);
                create3.show();
                this.tvNotice.setText(configBean2.getUpdateNotice());
                this.llNotice.setVisibility(!TextUtils.isEmpty(configBean2.getUpdateNotice()) ? View.GONE : View.VISIBLE);
            } else if (SPHelper.m3518b().f11014a.getInt("last_notice", -1) < configBean2.getNoticeNo()) {
                String notice = configBean2.getNotice();
                int noticeNo = configBean2.getNoticeNo();
                View inflate2 = View.inflate(this, R.layout.dialog_update, null);
                AlertDialog create4 = new AlertDialog.Builder(this).setView(inflate2).setCancelable(false).create();
                TextView textView9 = (TextView) inflate2.findViewById(R.id.tv_confirm);
                View findViewById3 = inflate2.findViewById(R.id.view_divide);
                textView9.setText("知道了");
                textView9.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        create4.dismiss();
                        SPHelper.m3518b().m3513g("last_notice", noticeNo);

                    }
                });
                findViewById3.setVisibility(View.GONE);
                ((TextView) inflate2.findViewById(R.id.tv_cancel)).setVisibility(View.GONE);
                ((TextView) inflate2.findViewById(R.id.tv_title)).setText("公告");
                ((TextView) inflate2.findViewById(R.id.tv_message)).setText(notice);
                create4.show();
                this.tvNotice.setText(configBean2.getNotice());
                this.llNotice.setVisibility(TextUtils.isEmpty(configBean2.getNotice()) ? View.GONE : View.VISIBLE);
            } else {
                this.tvNotice.setText(configBean2.getNotice());
                this.llNotice.setVisibility(TextUtils.isEmpty(configBean2.getNotice()) ? View.GONE : View.VISIBLE);
            }
            this.llNotice.setVisibility(View.GONE);
        }
        m9065r();
        if (!SPHelper.m3518b().f11014a.getBoolean("has_show_use", false)) {
            SPHelper.m3518b().m3514f("has_show_use", true);
            View inflate3 = View.inflate(this, R.layout.dialog_update, null);
            AlertDialog create5 = new AlertDialog.Builder(this).setView(inflate3).setCancelable(false).create();
            TextView textView10 = (TextView) inflate3.findViewById(R.id.tv_confirm);
            TextView textView11 = (TextView) inflate3.findViewById(R.id.tv_cancel);
            View findViewById4 = inflate3.findViewById(R.id.view_divide);
            textView10.setText("好的");
            textView11.setText("下次再说");
            textView11.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    create5.dismiss();
                    m10425u1("你可以在主页右上角从新阅读使用须知");
                }
            });
            textView10.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    create5.dismiss();
                    QuestionActivity.m9060l(MainActivity.this);
                }
            });
            findViewById4.setVisibility(View.VISIBLE);
            textView11.setVisibility(View.VISIBLE);
            ((TextView) inflate3.findViewById(R.id.tv_title)).setText("温馨提示");
            ((TextView) inflate3.findViewById(R.id.tv_message)).setText("为了更好的体验本app，请先阅读使用须知");
            create5.show();
        }
        this.toolbar.setBackgroundColor(getResources().getColor(R.color.bg_transparent100));
        m9872i();
    }

    @Override
    public void onClick(View v) {
        if (!this.isForce) {
            this.create3.dismiss();
        }
        Object tag = v.getTag();
        if (tag != null) {
            m9071l(this, (String) tag);
        } else {
            m10425u1("未知异常");
        }
    }



    public static void m10425u1(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Toast.makeText(App.f283b, str, Toast.LENGTH_LONG).show();
    }

    public static void m9071l(MainActivity mainActivity, String str) {
        if (mainActivity == null) {
            throw null;
        }

        AppActivity.m9085p(mainActivity, str, true);
    }




    public /* synthetic */ void m9067p(HomeBean homeBean) {
        Log.e("m9067p:", String.valueOf(homeBean.getType()));
        if (homeBean.getTask() != null && !m10442p(homeBean.getTask().getPackageName())) {
            if (homeBean.getTask().getLockType() == -1) {
                m9064s(homeBean.getTask());
                return;
            } else {
                m9063t(homeBean.getTask());
                return;
            }
        }
        int type = homeBean.getType();
        Log.e("type:", String.valueOf(type));
        if (type == 90) {
            H5Activity.m9850m(this, Constant.f10986p0, -2);
        } else if (type == 100) {
            m9068o(homeBean.getUrl());
        } else if (type == 101) {
            H5Activity.m9851l(this, homeBean.getUrl());
        } else {
            switch (type) {
                case 1:
//                    MyLiveActivity.m9366m(this);
                    return;
                case 2:
//                    VideoSearchActivity.m8899A(this);
                    return;
                case 3:
//                    KmLaunchActivity.m9197n(this);
                    return;
                case 4:
//                    MmLaunchActivity.m9030o(this);
                    return;
                case 5:
//                    XJLaunchActivity.m8633n(this);
                    return;
                case 6:
//                    DNActivity.m9613l(this);
                    return;
                case 7:
//                    LouFengActivity.m8817n(this);
                    return;
                case 8:
//                    Tv91LauncherActivity.m8723l(this);
                    return;
                case 9:
//                    LutubeLaunchActivity.m9123q(this);
                    return;
                case 10:
//                    IQYLaunchActivity.m9295m(this);
                    return;
                case 11:
//                    GkjLauncherActivity.m9425l(this);
                    return;
                case 12:
//                    FuLao2Launch2Activity.m9509m(this);
                    return;
                case 13:
//                    HGBrowseActivity.m9375l(this);
                    return;
                case 14:
//                    SlfLauncherActivity.m8767l(this);
                    return;
                case 15:
//                    XMLauncherActivity.m8683l(this);
                    return;
                case 16:
//                    CucumberLauncherActivity.m9674o(this);
                    return;
                case 17:
//                    MyFengliuActivity.m9551u(this);
                    return;
                case 18:
                    m9069n();
                    return;
                case 19:
//                    IsiyuLaunchActivity.m9271l(this);
                    return;
                case 20:
                    H5Activity.m9851l(this, "https://my7900.com/vod/1.html");
                    return;
                case 21:
//                    Km2LaunchActivity.m9165n(this);
                    return;
                case 22:
//                    BaLauncherActivity.m9773m(this);
                    return;
                case 23:
//                    XHLBrowseActivity.m8701l(this);
                    return;
                case 24:
//                    PicActivity.m9192n(this);
                    return;
                case 25:
                    H5Activity.m9850m(this, "http://dsmh2.xyz/", -2);
                    return;
                case 26:
//                    DsActivity.m9589m(this);
                    return;
                case 27:
//                    BaleActivity.m9753m(this);
                    return;
                case 28:
//                    AvboboLaunchActivity.m9824l(this);
                    return;
                case 29:
//                    YXActivity.m8815n(this);
                    return;
                case 30:
//                    MimeiLauncherActivity.m8935q(this);
                    return;
                case 31:
//                    XXBrowseActivity.m8658m(this);
                    return;
                case 32:
//                    LiveChanelActivity.m9142u(this);
                    return;
                case 33:
//                    CmActivity.m9722m(this);
                    return;
                case 34:
//                    HGDDBrowseActivity.m9371m(this);
                    return;
                case 35:
//                    NanaLaunchActivity.m8877q(this);
                    return;
                case 36:
//                    CucumberLauncherActivity.m9673p(this);
                    return;
                case 37:
                    H5Activity.m9851l(this, Constant.f10968g0);
                    return;
                case 38:
//                    JavActivity.m9243m(this);
                    return;
                case 39:
//                    AMJLauncherActivity.m9847n(this);
                    return;
                case 40:
//                    JHLFActivity.m9212n(this);
                    return;
                case 41:
//                    TomatoLaunchActivity.m8736l(this);
                    return;
                case 42:
                    AppActivity.m9086o(this, homeBean.getUrl());
                    return;
                case 43:
//                    ZYBrowseActivity.m8840l(this);
                    return;
                case 44:
//                    HmLauncherActivity.m9354m(this);
                    return;
                case 45:
                    MdActivity.m8982m(this);
                    return;
                case 46:
//                    Km2LaunchActivity.m9164o(this);
                    return;
                case 47:
//                    InsLaunchActivity.m9324o(this);
                    return;
                case 48:
//                    Md91Activity.m8968m(this);
                    return;
                case 49:
//                    GDianActivity.m9471m(this);
                    return;
                case 50:
//                    FengliuActivity.m9560w(this);
                    return;
                case 51:
//                    FruitLaunchActivity.m9542l(this);
                    return;
                case 52:
//                    MelonActivity.m8957m(this);
                    return;
                case 53:
//                    TvLiveActivity.m8703m(this);
                    return;
                default:
                    switch (type) {
                        case PointerIconCompat.TYPE_CONTEXT_MENU /* 1001 */:
//                            CollectActivity.m9084l(this);
                            return;
                        case PointerIconCompat.TYPE_HAND /* 1002 */:
//                            DownloadActivity.m9078q(this);
                            return;
                        case PointerIconCompat.TYPE_HELP /* 1003 */:
                            QuestionActivity.m9060l(this);
                            return;
                        default:
                            return;
                    }
            }
        }
    }

    public /* synthetic */ void m9066q(BannerInterface bannerInterface) {
        m9068o(bannerInterface.getId());
    }
    public final void m9068o(String str) {
        try {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public final void m9064s(InstallTask installTask) {
        AlertDialog.Builder title = new AlertDialog.Builder(this).setTitle("提示");
        title.setMessage("当前频道需要安装 " + installTask.getName() + " 才能使用\n如果下载不了请进用户群联系管理员\n温馨提示:不想下载可以等次日解锁")
                .setNeutralButton("明天再用", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
            }
        }).setNegativeButton("立即安装", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {

                dialog.dismiss();
                m9068o(installTask.getUrl());
                f2770c = true;
            }
        }).create().show();
    }

    /* renamed from: t */
    public final void m9063t(InstallTask installTask) {
        AlertDialog.Builder title = new AlertDialog.Builder(this).setTitle("提示");
        title.setMessage("本频道需要【安装】 " + installTask.getName() + " 才能使用\n如果下载不了请进用户群联系管理员")
                .setNeutralButton("以后再用", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.dismiss();
                    }
                })
                .setNegativeButton("立即安装", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.dismiss();
                        m9068o(installTask.getUrl());
                        f2770c = true;
                    }
                })
                .create().show();
    }


    @SuppressLint("WrongConstant")
    public final void m9069n() {
        ConfigBean configBean = App.f286e;
        if (configBean != null && !TextUtils.isEmpty(configBean.getShareText2())) {
            ((ClipboardManager) getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("Label", App.f286e.getShareText()));
            m10425u1("下载地址复制成功，快去分享给好朋友吧");
            return;
        }
        ClipboardManager clipboardManager = (ClipboardManager) getSystemService("clipboard");
        String m10463i = m10463i(App.f286e.getLanzou());
        ConfigBean configBean2 = App.f286e;
        if (configBean2 != null && !TextUtils.isEmpty(configBean2.getIosShare())) {
            StringBuilder m4432q = new StringBuilder(m10463i);
            m4432q.append(App.f286e.getIosShareText());
            m10463i = m4432q.toString();
        }
        clipboardManager.setPrimaryClip(ClipData.newPlainText("Label", m10463i));
        m10425u1("下载地址复制成功，快去分享给好朋友吧");
    }

    public static String m10463i(List<String> list) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i = calendar.get(6);
        int i2 = calendar.get(1);
        int i3 = i / 7;
        ArrayList arrayList = new ArrayList();
        if (list != null && list.size() != 0) {
            for (String str : list) {
                StringBuilder m4432q = new StringBuilder(str);
                m4432q.append("s");
                m4432q.append(String.valueOf(i2));
                int i4 = i3 * 2;
                m4432q.append(i4);
                arrayList.add(m4432q.toString());
                arrayList.add(str + "s" + String.valueOf(i2) + (i4 + 1));
            }
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append("https://xyz6969.lanzoui.com/s/s");
            sb.append(String.valueOf(i2));
            int i5 = i3 * 2;
            sb.append(i5);
            arrayList.add(sb.toString());
            arrayList.add("https://xyz6969.lanzoui.com/s/s" + String.valueOf(i2) + (i5 + 1));
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("老司机分享福利软件。不好用你打我");
        int i6 = 0;
        while (i6 < arrayList.size()) {
            stringBuffer.append("下载地址");
            int i7 = i6 + 1;
            stringBuffer.append(i7);
            stringBuffer.append("->");
            stringBuffer.append((String) arrayList.get(i6));
            stringBuffer.append("\n");
            i6 = i7;
        }
        return stringBuffer.toString();
    }















    public static boolean m10442p(String str) {
        PackageInfo packageInfo;
        try {
            packageInfo = App.f283b.getPackageManager().getPackageInfo(str, 0);
        } catch (Exception e) {
            e.printStackTrace();
            packageInfo = null;
        }
        return packageInfo != null;
    }

    public static String m10507Q(Context context) {
        Exception e;
        String str;
        try {
            str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (Exception e2) {
            e = e2;
            str = "";
        }
        if (str != null) {
            try {
            } catch (Exception e3) {
                e = e3;
                e.printStackTrace();
                return str;
            }
            if (str.length() > 0) {
                return str;
            }
        }
        return "";
    }
    public static int m10509P(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }



}