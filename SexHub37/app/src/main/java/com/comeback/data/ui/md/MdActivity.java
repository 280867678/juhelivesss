package com.comeback.data.ui.md;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;

import com.comeback.data.Constant;
import com.comeback.data.base.BaseActivity;
import com.comeback.data.base.BaseFragment;
import com.comeback.data.base.BaseViewPagerAdapter;
import com.comeback.data.network.NetHelper;
import com.comeback.data.ui.md.fragment.HomeFragment;
import com.comeback.data.widget.CustomViewPager;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.sexy.hub.R;

import java.util.ArrayList;

import butterknife.BindView;

public class MdActivity extends BaseActivity {


    /* renamed from: b */
    public ArrayList<BaseFragment> f3036b;

    /* renamed from: c */
    public BottomNavigationView.OnNavigationItemSelectedListener f3037c = new BottomNavigationView.OnNavigationItemSelectedListener() { // from class: g.e.a.j.e0.a
        @Override // com.google.android.material.bottomnavigation.BottomNavigationView.OnNavigationItemSelectedListener
        public final boolean onNavigationItemSelected(MenuItem menuItem) {
            return m8983l(menuItem);
        }
    };
    @BindView(R.id.navigation)
    public BottomNavigationView navigation;
    @BindView(R.id.view_pager)
    public CustomViewPager viewPager;

    /* renamed from: m */
    public static void m8982m(Context context) {
        NetHelper.f10416c = Constant.f10988q0;
        m4426w(context, MdActivity.class);
    }
    public static void m4426w(Context context, Class cls) {
        context.startActivity(new Intent(context, cls));
    }

    @Override
    public int mo8637d() {
        return R.layout.activity_md_main;
    }

    @Override
    public void mo8636e() {
        m9871j(-1);
        ArrayList<BaseFragment> arrayList = new ArrayList<>();
        this.f3036b = arrayList;
        arrayList.add(new HomeFragment());
//        this.f3036b.add(new ChanelFragment());
//        this.f3036b.add(new SearchFragment());
        m4455J(this.f3036b, -1, this.viewPager);
        this.viewPager.setAdapter(new BaseViewPagerAdapter(getSupportFragmentManager(), null, this.f3036b));
        this.viewPager.setScrollable(false);
        this.navigation.setSelectedItemId(R.id.navigation_home);
        this.navigation.setOnNavigationItemSelectedListener(this.f3037c);
    }
    public static void m4455J(ArrayList arrayList, int i, CustomViewPager customViewPager) {
        customViewPager.setOffscreenPageLimit(arrayList.size() + i);
    }

    public /* synthetic */ boolean m8983l(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == R.id.navigation_dashboard) {
            this.viewPager.setCurrentItem(1, false);
            return true;
        } else if (itemId == R.id.navigation_home) {
            this.viewPager.setCurrentItem(0, false);
            return true;
        } else if (itemId != R.id.navigation_search) {
            return false;
        } else {
            this.viewPager.setCurrentItem(2, false);
            return true;
        }
    }

    @Override // com.comeback.data.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        NetHelper.m3888a();
    }
}