package com.example.sex.base;

import com.example.sex.R;
import com.example.sex.widget.CustomViewPager;
import com.google.android.material.tabs.TabLayout;

import java.util.ArrayList;

import butterknife.BindView;

public abstract class BaseViewPagerFragment extends BaseFragment{
    @BindView(R.id.tab_layout)
    public TabLayout mTabLayout;
    @BindView(R.id.view_pager)
    public CustomViewPager mViewPager;
    /**
     * 由子类实现
     *
     * @return 返回子类的布局id
     */
    @Override
    public int getLayoutId() {
        return R.layout.fragment_viewpage;
    }
    @Override // com.comeback.data.base.BaseFragment
    /* renamed from: f */
    public void mo8768f() {
        ArrayList<BaseFragment> h = mo8801h();
        int i = 8;
        if (h.size() - 1 <= 8) {
            i = h.size() - 1;
        }
        this.mViewPager.setOffscreenPageLimit(i);
        this.mViewPager.setAdapter(new BaseViewPagerAdapter(getChildFragmentManager(), mo8802i(), h));
    }

    /* renamed from: h */
    public abstract ArrayList<BaseFragment> mo8801h();

    /* renamed from: i */
    public abstract String[] mo8802i();














}
