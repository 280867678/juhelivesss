package com.comeback.data.ui.md.fragment;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.comeback.data.base.BaseFragment;
import com.comeback.data.base.BaseViewPagerFragment;
import com.sexy.hub.R;

import java.util.ArrayList;

public class HomeFragment extends BaseViewPagerFragment {
    @Override // com.comeback.data.base.BaseViewPagerFragment, com.comeback.data.base.BaseFragment
    /* renamed from: b */
    public int mo8601b() {
        return R.layout.fragment_md_home;
    }

    @Override // com.comeback.data.base.BaseFragment
    /* renamed from: e */
    public void mo8600e() {
    }

    @Override // com.comeback.data.base.BaseViewPagerFragment
    /* renamed from: h */
    public ArrayList<BaseFragment> mo8599h() {
        ArrayList<BaseFragment> arrayList = new ArrayList<>();
        arrayList.add(HomeTypeFragment.m8976o("21"));
        Bundle bundle = new Bundle();
        bundle.putString("channel", "");
        HomeTypeFragment homeTypeFragment = new HomeTypeFragment();
        homeTypeFragment.setArguments(bundle);
        arrayList.add(homeTypeFragment);
        return arrayList;
    }

    @Override // com.comeback.data.base.BaseViewPagerFragment
    /* renamed from: i */
    public String[] mo8598i() {
        return new String[]{"麻豆", "最新"};
    }
}
