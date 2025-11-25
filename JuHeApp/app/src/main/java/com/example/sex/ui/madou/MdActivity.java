package com.example.sex.ui.madou;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import android.os.Bundle;
import android.view.MenuItem;

import com.example.sex.R;
import com.example.sex.base.BaseFragment;
import com.example.sex.base.BaseViewPagerAdapter;
import com.example.sex.ui.madou.fragment.HomeFragment;
import com.example.sex.widget.CustomViewPager;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.ArrayList;

import butterknife.BindView;
import butterknife.ButterKnife;

public class MdActivity extends AppCompatActivity {
    /* renamed from: b */
    public ArrayList<BaseFragment> f2976b;

    /* renamed from: c */
    public BottomNavigationView.OnNavigationItemSelectedListener f2977c = new C2444b(this);
    @BindView(R.id.navigation)
    public BottomNavigationView navigation;
    @BindView(R.id.view_pager)
    public CustomViewPager viewPager;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_md);
        ButterKnife.bind(this);

        ArrayList<BaseFragment> arrayList = new ArrayList<>();
        this.f2976b = arrayList;
        arrayList.add(new HomeFragment());
//        this.f2976b.add(new ChanelFragment());
//        this.f2976b.add(new SearchFragment());
//        outline.m7294D(this.f2976b, -1, this.viewPager);
        this.viewPager.setOffscreenPageLimit(this.f2976b.size() + -1);


        this.viewPager.setAdapter(new BaseViewPagerAdapter(getSupportFragmentManager(), null, this.f2976b));
        this.viewPager.setScrollable(false);
        this.navigation.setSelectedItemId(R.id.navigation_home);
        this.navigation.setOnNavigationItemSelectedListener(this.f2977c);

    }




    public /* synthetic */ boolean mo16357l(MenuItem menuItem) {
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

    class C2444b implements BottomNavigationView.OnNavigationItemSelectedListener {

        /* renamed from: a */
        public final /* synthetic */ MdActivity f7704a;

        public /* synthetic */ C2444b(MdActivity mdActivity) {
            this.f7704a = mdActivity;
        }

        @Override // com.google.android.material.bottomnavigation.BottomNavigationView.OnNavigationItemSelectedListener
        public final boolean onNavigationItemSelected(MenuItem menuItem) {
            return this.f7704a.mo16357l(menuItem);
        }
    }



}