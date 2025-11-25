package com.example.sex;

import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.PointerIconCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.example.sex.adapter.FruitAdapter;
import com.example.sex.adapter.MainAdapter;
import com.example.sex.bean.HomeBean;
import com.example.sex.bean.InstallTask;
import com.example.sex.test.GridRecyclerViewAdapter;
import com.example.sex.ui.madou.EncryptUtils;
import com.example.sex.util.StringFog;
import com.example.sex.widget.MarqueeTextView;
import com.youth.banner.Banner;

import java.io.UnsupportedEncodingException;
import java.util.ArrayList;


import java.util.Iterator;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;

public class MainActivity extends AppCompatActivity implements Toolbar.OnMenuItemClickListener {
    /* renamed from: b */
    public int[][] f2709b = {new int[]{16, 20, 21, 7}, new int[]{4, 1, 10, 15}, new int[]{5, 2, 14, 23}, new int[]{8, 7, 25, 3}, new int[]{12, 17, 26, 16}, new int[]{9, 23, 24, 4}, new int[]{15, 3, 5, 17}};
    @BindView(R.id.banner)
    public Banner banner;

    /* renamed from: c */
    public boolean f2710c;

    /* renamed from: d */
    public MainAdapter.MainAdapterOnClick f2711d = new MainonClick(this);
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


    @RequiresApi(api = Build.VERSION_CODES.O)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Log.e("ddd:", StringFog.m8199a("VhIIgfv70Kj1"));
        ButterKnife.bind(this);
        Bitmap decodeResource = BitmapFactory.decodeResource(getResources(), R.drawable.bg_home1);
        this.iv_bg.setImageBitmap(decodeResource);
        this.toolbar.setOnMenuItemClickListener(this);
        this.toolbar.setTitle(getString(R.string.app_name) + StringFog.m8199a("FxQ=") + StringFog.m105S(this));
        this.tv_version.setText(getString(R.string.app_name) + StringFog.m8199a("FxQ=") + StringFog.m105S(this));
        Log.e("URL:",StringFog.m8199a("XxYXFBhJFhwSFl1JFQsHBEJQUkofBQ=="));
        Log.e("URL:",StringFog.m8199a("XxYXFBhJFhwHEEJJAgASDVYQF0oIHQ=="));

        Log.e("剪切板：",getClipContent(this));
        Log.e("加密秘钥",StringFog.m8199a("YRNRV18Je1YgAnMAITIZPWMnBQoFGVNXHgdgDBNdIl8="));
        Log.e("算法类型",StringFog.m8199a("dicwSygxehwjLXc0TzoCD1MLDQM="));
        Log.e("333",StringFog.m8199a("GhJaJjANaV0jFQ=="));
        String j = ("{\"channel\":\"1\",\"encode_sign\":\"be9941a8a27eea695b17089fc09acadb\",\"list_row\":\"20\",\"page\":\"1\",\"timestamp\":\"1675070914709\",\"type\":\"2\"}");
        String ba="4dEDR6QfDrT4+U8k8Hd1BiKyloDombSTQnDu8Vy3VKd46iD2dfEkGLD5+fdI6Uv1qwd/cmr/Zickc2yYcI8ZKjMPaRQT3P0wbOL5PBc2KA/TrCPeuvngrvb8qqtgoEOE6LKYcBfRwOsvgQnewF0IcOVrN7HmBViZLgCoCxBDi7o6xdlS948ZxQ1bEpuB58lN";
                StringBuilder sb=new StringBuilder();
        sb.append(StringFog.m8199a("GhJaJjANaV0jFQ=="));
        Log.e("555",String.valueOf(System.currentTimeMillis()));
//        Log.e("666",StringFog.m104R0(String.valueOf(System.currentTimeMillis())).substring(0, 6));

        sb.append(StringFog.m104R0(String.valueOf(System.currentTimeMillis())).substring(0, 6));
        Log.e("加密Iv",sb.toString());
        String str = new String(EncryptUtils.m9064c(j.getBytes(), StringFog.m8199a("YRNRV18Je1YgAnMAITIZPWMnBQoFGVNXHgdgDBNdIl8=").getBytes(), StringFog.m8199a("dicwSygxehwjLXc0TzoCD1MLDQM="), sb.toString().getBytes()));
        Log.e("加密:", str);
        if(ba.equals(str)){
            Log.e("","OOOOOOOOOKKKKKKKKKKKKKKKKKKKKKKKKK");
        }




        mo15651r();
        this.toolbar.setBackgroundColor(getResources().getColor(R.color.bg_transparent100));
        mo8760i();

    }

    public void mo8760i() {
        getWindow().getDecorView().setSystemUiVisibility(1280);
        getWindow().setStatusBarColor(0);
    }


    public final void mo15651r() {
//        InstallTask task;
//        MainAdapter mainAdapter = new MainAdapter(this);
        this.rvList.setLayoutManager(new GridLayoutManager(this, 5));
//        this.rvList.setAdapter(mainAdapter);
//        mainAdapter.f2750d = this.f2711d;
        ArrayList arrayList = new ArrayList();
        List<HomeBean> arrayList2 = new ArrayList<>();


//        ConfigBean configBean = App.f251e;
//        if (!(configBean == null || configBean.getExtra() == null)) {
//            arrayList2 = App.f251e.getExtra();
//        }
        arrayList.add(new HomeBean(StringFog.m8199a("3+P5gfv73qjHgKbK"), R.mipmap.icon_launcher, 1, StringFog.m8199a("0PnXgvne0bLpg6Tvl9bvj4rChePplKO3")));
        arrayList.add(new HomeBean(StringFog.m8199a("3sT6jP760ZT1j5b2"), R.mipmap.launcher_xj, 5, StringFog.m8199a("x/3u6IzvptrV/w==")));
        arrayList.add(new HomeBean(StringFog.m8199a("0ej1jfPH3LzDgb3v"), R.mipmap.launcher_dytb, 8, StringFog.m8199a("09rwgtjb3IHog6/anc7EjL7l")));
        arrayList.add(new HomeBean(StringFog.m8199a("3tjYjNr1bWU="), R.mipmap.launcher_mdtv, 45, ""));
        arrayList.add(new HomeBean(StringFog.m8199a("DlM3Mg=="), R.mipmap.launcher_91tv, 48, ""));
        arrayList.add(new HomeBean(StringFog.m8199a("excXEQkW"), R.mipmap.launcher_lutube, 9, StringFog.m8199a("3+Lig+L/3q/4gb3gl9bvjIzthuHTlouolv2JgtzNhOKw")));
        arrayList.add(new HomeBean(StringFog.m8199a("cRcPBQRB"), R.mipmap.launcher_fl2, 12, StringFog.m8199a("0vLPjMTH3q/4g5D9nNDljov9htj0mqWzm8C1gOzCheK8hOrS")));
        arrayList.add(new HomeBean(StringFog.m8199a("fiwwg8/N3L/J"), R.mipmap.launcher_ins, 47, ""));
        arrayList.add(new HomeBean(StringFog.m8199a("cIvY+oPVr9rT3Q=="), R.mipmap.launcher_gdian, 49, ""));
        arrayList.add(new HomeBean(StringFog.m8199a("0dLXgvXv34fN"), R.mipmap.launcher_pie, 51, ""));
        arrayList.add(new HomeBean(StringFog.m8199a("3+jOgNLj0ZT1j5b2"), R.mipmap.launcher_bale, 27, StringFog.m8199a("0NzHgeT437nmgZzYkMzijYbghdPQlrOTlPywBgga")));
        arrayList.add(new HomeBean(StringFog.m8199a("3+/qjOXg0ZT1j5b2"), R.mipmap.launcher_cm, 33, StringFog.m8199a("0NzHgeT437nmgZzYkMzijYbghdPQlrOTlPywBgga")));
        arrayList.add(new HomeBean(StringFog.m8199a("0O7IgfnZ"), R.mipmap.launcher_mm, 4, StringFog.m8199a("0szmg//E3pX8g7zOn87djrvYjNjnm7mylO+4geTqhMOEh83+CgNJ")));
        arrayList.add(new HomeBean(StringFog.m8199a("fQMVICk="), R.mipmap.launcher_jav, 38, StringFog.m8199a("0MXugcbj3qbZg7vQnvr/jIPA")));
        arrayList.add(new HomeBean(StringFog.m8199a("3+P5gfv735bPg7PD"), R.mipmap.icon_launcher, 40, StringFog.m8199a("0ufLjejb35bPg7PDkOv5jqfq")));
        arrayList.add(new HomeBean(StringFog.m8199a("AlOKx+WVjLI="), R.mipmap.launcher_fl, 50, StringFog.m8199a("0ufLjejb35bPg7PDkOv5jqfq")));
        arrayList.add(new HomeBean(StringFog.m8199a("0tzNgvb835bPg7PD"), R.mipmap.launcher_wx, 7, StringFog.m8199a("0s3hgcTt3IPCgKnCkNX6grDuhe3Vlp+Klsuk")));
        arrayList.add(new HomeBean(StringFog.m8199a("39fngtHj3pjq"), R.mipmap.launcher_lnkl, 43, StringFog.m8199a("39Tmg9HU3YvDg5vrn/DnjorTi8Ptm4y3ldykiMX0")));
        arrayList.add(new HomeBean(StringFog.m8199a("393Ugc3K34/YgaDc"), R.mipmap.launcher_mimei, 30, StringFog.m8199a("0NzHgeT437nmgZzYkMzijYbghdPQlrOTlPywgcTBhP+MAxMU")));
        arrayList.add(new HomeBean(StringFog.m8199a("3v3KgtfY3IP8jpvT"), R.mipmap.launcher_slf, 44, StringFog.m8199a("0NzHgeT437nmgZzYkMzijYbghdPQlrOTlPywgcTBhP+MAxMU")));
        arrayList.add(new HomeBean(StringFog.m8199a("0t3Ig+fY"), R.mipmap.ic_km, 3, StringFog.m8199a("0t3Ig+fYWEMDiYjrkMTTjor3h9nLlKO3lNi6gt3XhvCph9zi")));
        arrayList.add(new HomeBean(StringFog.m8199a("0fTTg+L73IzYgbjM"), R.mipmap.ic_km, 21, StringFog.m8199a("0t3Ig+fYWEMDiYjrkMTTjor3h9nLlKO3lNi6gt3XhvCph9zi")));
        arrayList.add(new HomeBean(StringFog.m8199a("0f7qge7n3IP8jpvT"), R.mipmap.launcher_youtu, 37, StringFog.m8199a("39Tmg9HU3YvDg5vrn/Dnjofti8vfm4y3ldykiMX0")));
        arrayList.add(new HomeBean(StringFog.m8199a("3vHVgvb8GXU+"), R.mipmap.launcher_yx, 29, StringFog.m8199a("0tzrgsjh3qn3gKjuncnTjofti8vfm4y3ldyk")));
        arrayList.add(new HomeBean(StringFog.m8199a("0urlgNHY"), R.drawable.ic_set_share, 18, StringFog.m8199a("0sfegNPv0ZbMgLTpnNPrjrjNh9/Ol4Gzl96eg8LQhMy2ivTr")));
        arrayList.add(new HomeBean(StringFog.m8199a("0eryg/H336fFjqPo"), R.drawable.ic_set_collet, PointerIconCompat.TYPE_CONTEXT_MENU, StringFog.m8199a("0sfegNPv0ZbMgLTpnNPrjrjNh9/Ol4Gzl96eg8LQhMy2ivTr")));
        arrayList.add(new HomeBean(StringFog.m8199a("0N7wgcbr3Yveg4vk"), R.drawable.ic_set_download, PointerIconCompat.TYPE_HAND, StringFog.m8199a("0sfegNPv0ZbMgLTpnNPrjrjNh9/Ol4Gzl96eg8LQhMy2ivTr")));
        arrayList.add(new HomeBean(StringFog.m8199a("0trbjMzy0KTdj5b/"), R.drawable.ic_set_question, PointerIconCompat.TYPE_HELP, StringFog.m8199a("0sfegNPv0ZbMgLTpnNPrjrjNh9/Ol4Gzl96eg8LQhMy2ivTr")));
//        if (!TextUtils.isEmpty(Constant.f8218d0)) {
        arrayList2.add(new HomeBean(StringFog.m8199a("VhIIgfv70Kj1"), R.mipmap.icon_launcher, 42, StringFog.m8199a("0fbVjPz83o7ig6nnntrbg4j+h9zml4Wpm9mDj8/F"), "Constant.f8218d0"));
//        }
//        int i = 0;
//        while (arrayList.size() > i && arrayList2.size() > i) {
//            arrayList.add(i * 5, arrayList2.get(i));
//            i++;
//        }
//        ConfigBean configBean2 = App.f251e;
//        if (!(configBean2 == null || (task = configBean2.getTask()) == null || PlaybackStateCompatApi21.m172r(task.getPackageName()))) {
//            if (task.getLockType() != -1) {
//                Iterator it = arrayList.iterator();
//                while (it.hasNext()) {
//                    HomeBean homeBean = (HomeBean) it.next();
//                    if (homeBean.getType() == task.getLockType()) {
//                        homeBean.setTask(task);
//                    }
//                }
//            } else {
//                try {
//                    int[] iArr = this.f2709b[(int) (((((System.currentTimeMillis() / 1000) / 60) / 60) / 24) % 7)];
//                    Iterator it2 = arrayList.iterator();
//                    while (it2.hasNext()) {
//                        HomeBean homeBean2 = (HomeBean) it2.next();
//                        if (homeBean2.getType() == iArr[0] || homeBean2.getType() == iArr[1] || homeBean2.getType() == iArr[2] || homeBean2.getType() == iArr[3]) {
////                            homeBean2.setTask(task);
//                        }
//                    }
//                } catch (Exception e) {
//                    e.printStackTrace();
//                }
//            }
//        }
//        mainAdapter.mo8751b(arrayList, mainAdapter.f262b.size());

        FruitAdapter adapter = new FruitAdapter(this,arrayList);
        rvList.setAdapter(adapter);
//        mainAdapter.notifyDataSetChanged();

//        this.rvList.setAdapter(new GridRecyclerViewAdapter(MainActivity.this,arrayList));


    }


    public void mo15649p(HomeBean homeBean) {
        if (homeBean.getTask() == null ) {
            int type = homeBean.getType();
            if (type == 90) {
//                H5Activity.m346m(this, Constant.f8240o0, -2);
            } else if (type == 100) {
                mo15648o(homeBean.getUrl());
            } else if (type != 101) {
                Toast.makeText(this, type + "k", Toast.LENGTH_LONG).show();
                switch (type) {
                    case 1:
//                        MyLiveActivity.m2270m(this);
                        return;
                    case 2:
//                        VideoSearchActivity.m3814A(this);
                        return;
                    case 3:
//                        KmLaunchActivity.m2864n(this);
                        return;
                    case 4:
//                        MmLaunchActivity.m3415o(this);
                        return;
                    case 5:
//                        XJLaunchActivity.m4746n(this);
                        return;
                    case 6:
//                        DNActivity.m1234l(this);
                        return;
                    case 7:
//                        LouFengActivity.m4099n(this);
                        return;
                    case 8:
//                        Tv91LauncherActivity.m4457l(this);
                        return;
                    case 9:
//                        LutubeLaunchActivity.m3114q(this);
                        return;
                    case 10:
//                        IQYLaunchActivity.m2493m(this);
                        return;
                    case 11:
//                        GkjLauncherActivity.m2044l(this);
                        return;
                    case 12:
//                        FuLao2Launch2Activity.m1656m(this);
                        return;
                    case 13:
//                        HGBrowseActivity.m2238l(this);
                        return;
                    case 14:
//                        SlfLauncherActivity.m4258l(this);
                        return;
                    case 15:
//                        XMLauncherActivity.m4596l(this);
                        return;
                    case 16:
//                        CucumberLauncherActivity.m998o(this);
                        return;
                    case 17:
//                        MyFengliuActivity.m1473u(this);
                        return;
                    case 18:
//                        mo15647n();
                        return;
                    case 19:
//                        IsiyuLaunchActivity.m2587l(this);
                        return;
                    case 20:
//                        H5Activity.m345l(this, StringFog.m8199a("XxYXFBhJFhweHwNeSFpNCFgPTBIEFxYCXQ5AChQ="));
                        return;
                    case 21:
//                        Km2LaunchActivity.m2967n(this);
                        return;
                    case 22:
//                        BaLauncherActivity.m576m(this);
                        return;
                    case 23:
//                        XHLBrowseActivity.m4535l(this);
                        return;
                    case 24:
//                        PicActivity.m2884n(this);
                        return;
                    case 25:
//                        H5Activity.m346m(this, StringFog.m8199a("XxYXFFFcFlcAC1xVVhIaERg="), -2);
                        return;
                    case 26:
//                        DsActivity.m1330m(this);
                        return;
                    case 27:
//                        BaleActivity.m665m(this);
                        return;
                    case 28:
//                        AvboboLaunchActivity.m428l(this);
                        return;
                    case 29:
//                        YXActivity.m4112n(this);
                        return;
                    case 30:
//                        MimeiLauncherActivity.m3676q(this);
                        return;
                    case 31:
//                        XXBrowseActivity.m4690m(this);
                        return;
                    case 32:
//                        LiveChanelActivity.m3048u(this);
                        return;
                    case 33:
//                        CmActivity.m800m(this);
                        return;
                    case 34:
//                        HGDDBrowseActivity.m2253m(this);
                        return;
                    case 35:
//                        NanaLaunchActivity.m3868q(this);
                        return;
                    case 36:
//                        CucumberLauncherActivity.m999p(this);
                        return;
                    case 37:
//                        H5Activity.m345l(this, Constant.f8222f0);
                        return;
                    case 38:
//                        JavActivity.m2694m(this);
                        return;
                    case 39:
//                        AMJLauncherActivity.m353n(this);
                        return;
                    case 40:
//                        JHLFActivity.m2809n(this);
                        return;
                    case 41:
//                        TomatoLaunchActivity.m4410l(this);
                        return;
                    case 42:
//                        AppActivity.m3272o(this, homeBean.getUrl());
                        return;
                    case 43:
//                        ZYBrowseActivity.m4015l(this);
                        return;
                    case 44:
//                        HmLauncherActivity.m2314m(this);
                        return;
                    case 45:
//                        MdActivity.m3604m(this);
                        return;
                    case 46:
//                        Km2LaunchActivity.m2968o(this);
                        return;
                    case 47:
//                        InsLaunchActivity.m2393o(this);
                        return;
                    case 48:
//                        MdActivity.m3605n(this);
                        return;
                    case 49:
//                        GDianActivity.m1867m(this);
                        return;
                    case 50:
//                        FengliuActivity.m1431w(this);
                        return;
                    case 51:
//                        FruitActivity.m1512l(this);
                        return;
                    default:
                        switch (type) {
                            case PointerIconCompat.TYPE_CONTEXT_MENU:
//                                CollectActivity.m3279l(this);
                                return;
                            case PointerIconCompat.TYPE_HAND:
//                                DownloadActivity.m3284q(this);
                                return;
                            case PointerIconCompat.TYPE_HELP:
//                                QuestionActivity.m3324l(this);
                                return;
                            default:
                                return;
                        }
                }
            } else {
//                H5Activity.m345l(this, homeBean.getUrl());
            }
        } else if (homeBean.getTask().getLockType() == -1) {
            mo15652s(homeBean.getTask());
        } else {
            mo15653t(homeBean.getTask());
        }
    }

    public final void mo15648o(String str) {
        Log.e("mo15652s:",StringFog.m8199a("VgwHFgQaXR0aCEACFh5NClQWCgsFXW96NjE="));
    }
    public final void mo15652s(InstallTask installTask) {
        Log.e("mo15652s:",StringFog.m8199a("0e3zg8/J"));
        Log.e("mo15652s:",StringFog.m8199a("0t/wgeL+0JHij7X0kfbjg5Hjhsrim5q2Uw=="));
        Log.e("mo15652s:",StringFog.m8199a("F4Tq6YPwhNfO2dPz0GCGzbWE/fiPy7LbztvQ3/WO2e3fzdSM1Ojep9uAvNCf1MeDtvaE19CUl5KU9rKC6fJpjY/LisLDlbajlMKOXZzS7o200Yfc4JuEjpbpm4PDz4TGvoTPxY3knNvUxd3z+Q=="));
//        AlertDialog.Builder title = new AlertDialog.Builder(this).setTitle(StringFog.m8199a("0e3zg8/J"));
//        title.setMessage(StringFog.m8199a("0t/wgeL+0JHij7X0kfbjg5Hjhsrim5q2Uw==") + installTask.getName() + StringFog.m8199a("F4Tq6YPwhNfO2dPz0GCGzbWE/fiPy7LbztvQ3/WO2e3fzdSM1Ojep9uAvNCf1MeDtvaE19CUl5KU9rKC6fJpjY/LisLDlbajlMKOXZzS7o200Yfc4JuEjpbpm4PDz4TGvoTPxY3knNvUxd3z+Q==")).setNeutralButton(StringFog.m8199a("0frtgc/a3LX+gaDP"), new DialogInterface$OnClickListenerC1264d(this)).setNegativeButton(StringFog.m8199a("0MnogebA3J36jpfi"), new DialogInterface$OnClickListenerC1263c(installTask)).create().show();
    }

    /* renamed from: t */
    public final void mo15653t(InstallTask installTask) {
        Log.e("mo15653t:",StringFog.m8199a("0f7Pjcni0LLgj6jnkMziiLfyhsrim5q2kOalRw=="));
        Log.e("mo15653t:",StringFog.m8199a("F4Tq6YPwhNfO2dPz0GCGzbWE/fiPy7LbztvQ3/WO2e3fzdSM1Ojep9uAvNCf1MeDtvaE19CUl5KU9rKC6fI="));
        Log.e("mo15653t:","");
//        AlertDialog.Builder title = new AlertDialog.Builder(this).setTitle(StringFog.m8199a("0e3zg8/J"));
//        title.setMessage(StringFog.m8199a("0f7Pjcni0LLgj6jnkMziiLfyhsrim5q2kOalRw==") + installTask.getName() + StringFog.m8199a("F4Tq6YPwhNfO2dPz0GCGzbWE/fiPy7LbztvQ3/WO2e3fzdSM1Ojep9uAvNCf1MeDtvaE19CUl5KU9rKC6fI=")).setNeutralButton(StringFog.m8199a("09nGgfv93LX+gaDP"), new DialogInterface$OnClickListenerC1262b(this)).setNegativeButton(StringFog.m8199a("0MnogebA3J36jpfi"), new DialogInterface$OnClickListenerC1261a(installTask)).create().show();
    }



    /**
     * This method will be invoked when a menu item is clicked if the item itself did
     * not already handle the event.
     *
     * @param menuItem {@link MenuItem} that was clicked
     * @return <code>true</code> if the event was handled, <code>false</code> otherwise.
     */
    @Override
    public boolean onMenuItemClick(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == R.id.navigation_collect) {
            Toast.makeText(this, "CollectActivity", Toast.LENGTH_LONG).show();
//            CollectActivity.m3279l(this);
            return true;
        } else if (itemId == R.id.navigation_down) {
            Toast.makeText(this, "DownloadActivity", Toast.LENGTH_LONG).show();
//            DownloadActivity.m3284q(this);
            return true;
        } else if (itemId != R.id.navigation_question) {
            return false;
        } else {
//            QuestionActivity.m3324l(this);
            Toast.makeText(this, "QuestionActivity", Toast.LENGTH_LONG).show();
            return true;
        }
    }


    class MainonClick implements MainAdapter.MainAdapterOnClick {

        /* renamed from: a */
        public final MainActivity f7635a;

        public MainonClick(MainActivity mainActivity) {
            this.f7635a = mainActivity;
        }

//        @Override // com.comeback.data.p013ui.main.adapter.MainAdapter.AbstractC1278a
//        /* renamed from: a */
//        public final void mo15675a(HomeBean homeBean) {
//
//        }

        @Override
        public void onClick(HomeBean homeBean) {
//            Log.e("ee", "rtgddxv");
            this.f7635a.mo15649p(homeBean);
        }
    }


    /**
     * 获取系统剪贴板内容
     */
    public static String getClipContent(Context context) {
        ClipboardManager manager = (ClipboardManager) context.getSystemService(Context.CLIPBOARD_SERVICE);
        if (manager != null) {
            if (manager.hasPrimaryClip() && manager.getPrimaryClip().getItemCount() > 0) {
                CharSequence addedText = manager.getPrimaryClip().getItemAt(0).getText();
                String addedTextString = String.valueOf(addedText);
                if (!TextUtils.isEmpty(addedTextString)) {
                    return addedTextString;
                }
            }
        }
        return "";
    }
}