package com.comeback.data.base;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.comeback.data.widget.CustomViewPager;
import com.google.android.material.tabs.TabLayout;
import com.sexy.hub.R;

import java.lang.reflect.Field;
import java.util.ArrayList;

import butterknife.BindView;

public abstract class BaseViewPagerFragment extends BaseFragment {
    @BindView(R.id.tab_layout)
    public TabLayout mTabLayout;
    @BindView(R.id.view_pager)
    public CustomViewPager mViewPager;

    @Override // com.comeback.data.base.BaseFragment
    /* renamed from: b */
    public int mo8601b() {
        return R.layout.fragment_viewpage;
    }

    @Override // com.comeback.data.base.BaseFragment
    /* renamed from: f */
    public void mo8593f() {
        ArrayList<BaseFragment> mo8599h = mo8599h();
        this.mViewPager.setOffscreenPageLimit(mo8599h.size() + (-1) <= 8 ? mo8599h.size() - 1 : 8);
        this.mViewPager.setAdapter(new BaseViewPagerAdapter(getChildFragmentManager(), mo8598i(), mo8599h));
    }

    /* renamed from: h */
    public abstract ArrayList<BaseFragment> mo8599h();

    /* renamed from: i */
    public abstract String[] mo8598i();

    /* renamed from: j */
    public /* synthetic */ void m9853j(int i) {
        int i2 = 0;
        try {
            LinearLayout linearLayout = (LinearLayout) this.mTabLayout.getChildAt(0);
            while (true) {
                int i3 = i2;
                if (i3 >= linearLayout.getChildCount()) {
                    return;
                }
                View childAt = linearLayout.getChildAt(i3);
                Field declaredField = childAt.getClass().getDeclaredField("textView");
                declaredField.setAccessible(true);
                TextView textView = (TextView) declaredField.get(childAt);
                childAt.setPadding(0, 0, 0, 0);
                int width = textView.getWidth();
                if (width == 0) {
                    textView.measure(0, 0);
                    width = textView.getMeasuredWidth();
                }
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
                layoutParams.width = width;
                layoutParams.leftMargin = i;
                layoutParams.rightMargin = i;
                childAt.setLayoutParams(layoutParams);
                childAt.invalidate();
                i2 = i3 + 1;
            }
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        } catch (NoSuchFieldException e2) {
            e2.printStackTrace();
        }
    }
}

