package com.example.sex.ui.madou.fragment;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.sex.R;
import com.example.sex.base.BaseFragment;
import com.example.sex.base.BaseViewPagerFragment;
import com.example.sex.util.StringFog;
import com.example.sex.widget.CustomViewPager;
import com.google.android.material.tabs.TabLayout;

import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

import butterknife.BindView;


public class HomeFragment extends BaseViewPagerFragment {
    @BindView(R.id.tab_layout)
    public TabLayout mTabLayout;
    @BindView(R.id.view_pager)
    public CustomViewPager mViewPager;


    /**
     * 加载数据的方法，由子类实现
     */
    @Override
    public void initData() {
        String md5="be9941a8a27eea695b17089fc09acadb";
        String f2993i = StringFog.m8199a("Bg==");//getArguments().getString(StringFog.m8199a("VAoCCgUWVQ=="));
        TreeMap treeMap = new TreeMap();
        treeMap.put(StringFog.m8199a("RwMEAQ=="), String.valueOf(1));
        if (!TextUtils.isEmpty(f2993i)) {
            treeMap.put(StringFog.m8199a("VAoCCgUWVQ=="), f2993i);
        }
        treeMap.put(StringFog.m8199a("WwsQEDQBVkQ="), StringFog.m8199a("BVI="));
        treeMap.put(StringFog.m8199a("QxsTAQ=="), StringFog.m8199a("BQ=="));
//        AbstractC2447b b = C2448e.m8459b();
        treeMap.put(StringFog.m8199a("QwsOARgHWF4D"), String.valueOf(System.currentTimeMillis()));
        StringBuilder sb = new StringBuilder();
        Set<Map.Entry<String,String>> entrySet = treeMap.entrySet();
        for (Map.Entry<String, String> entry : entrySet) {
            sb.append(StringFog.m8199a("EQ=="));
            sb.append(entry.getKey());
            sb.append(StringFog.m8199a("Cg=="));
            sb.append((Object) entry.getValue());
        }
        String a = StringFog.m8199a("UgwACw8WZkAaAVo=");
        treeMap.put(a, StringFog.m104R0(sb.toString().substring(1) + StringFog.m8199a("EQ8eFU4WWAVJKnAEFTlcCnxLIAEtQQEEETZCA0FTIy4bWzYUNQ==")));
        Log.e("Sign:",treeMap.toString());


    }

    @Override
    protected void initView() {

    }

    @Override
    public void mo8767e() {

    }

    @Override
    public ArrayList<BaseFragment> mo8801h() {
        ArrayList<BaseFragment> arrayList = new ArrayList<>();
//        arrayList.add(HomeTypeFragment.m3629p(StringFog.m8199a("Bg==")));
//        Bundle bundle = new Bundle();
//        bundle.putString(StringFog.m8199a("VAoCCgUWVQ=="), "");
//        HomeTypeFragment homeTypeFragment = new HomeTypeFragment();
//        homeTypeFragment.setArguments(bundle);
//        arrayList.add(homeTypeFragment);
        return arrayList;
    }

    @Override
    public String[] mo8802i() {
//        if (C2448e.f7711c.equals(Constant.f8242p0)) {
//            return new String[]{StringFog.m8199a("3tjYjNr1"), StringFog.m8199a("0f7jgv3D")};
//        }
        return new String[]{StringFog.m8199a("DlM3Mg=="), StringFog.m8199a("0f7jgv3D")};
    }

    @Override
    public int getLayoutId() {
        return R.layout.fragment_md_home;
    }

}