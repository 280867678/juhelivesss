package com.comeback.data.widget.viewpager;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.widget.FrameLayout;

import androidx.viewpager.widget.ViewPager;

import com.comeback.data.ui.main.bean.BannerInterface;
import com.comeback.data.ui.main.bean.C1480AD;
import com.sexy.hub.R;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Random;

import butterknife.BindView;
import butterknife.ButterKnife;


/* loaded from: classes.dex */
public class PageView extends FrameLayout {

    /* renamed from: a */
    public AdPagerAdapter f4237a;
    @SuppressLint({"HandlerLeak"})

    /* renamed from: b */
    public Handler f4238b;

    /* renamed from: c */
    public final Runnable f4239c;

    /* renamed from: d */
    public boolean f4240d;
    @BindView(R.id.view_pager)
    public ViewPager mViewPager;

    /* renamed from: com.comeback.data.widget.viewpager.PageView$a */
    /* loaded from: classes.dex */
    public class HandlerC1879a extends Handler {

        /* renamed from: a */
        public final PageView f4241a;

        public HandlerC1879a(PageView pageView) {
            this.f4241a = pageView;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            this.f4241a.f4238b.removeCallbacksAndMessages(null);
            this.f4241a.f4238b.sendEmptyMessageDelayed(0, 6000L);
            ViewPager viewPager = this.f4241a.mViewPager;
            viewPager.setCurrentItem(viewPager.getCurrentItem() + 1);
        }
    }

    /* renamed from: com.comeback.data.widget.viewpager.PageView$b */
    /* loaded from: classes.dex */
    public class RunnableC1880b implements Runnable {

        /* renamed from: a */
        public final PageView f4242a;

        public RunnableC1880b(PageView pageView) {
            this.f4242a = pageView;
        }

        @Override // java.lang.Runnable
        public void run() {
            PageView pageView = this.f4242a;
            if (pageView.f4240d) {
                ViewPager viewPager = pageView.mViewPager;
                viewPager.setCurrentItem(viewPager.getCurrentItem() + 1, true);
                PageView pageView2 = this.f4242a;
                pageView2.f4238b.postDelayed(pageView2.f4239c, 6000L);
            }
        }
    }

    public PageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f4238b = new HandlerC1879a(this);
        this.f4239c = new RunnableC1880b(this);
        setClipChildren(false);
        ButterKnife.bind(this, LayoutInflater.from(getContext()).inflate(R.layout.widget_spike_pager_view, (ViewGroup) this, true));
        this.f4237a = new AdPagerAdapter(getContext());
        this.mViewPager.setOffscreenPageLimit(2);
        this.mViewPager.setPageTransformer(false, new ScaleTransformer());
        this.mViewPager.setAdapter(this.f4237a);
        try {
            Field declaredField = ViewPager.class.getDeclaredField("mScroller");
            declaredField.setAccessible(true);
            declaredField.set(this.mViewPager, new ViewPagerScroller(this.mViewPager.getContext(), new AccelerateInterpolator()));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public void m8585a(List<C1480AD> list, AdPagerAdapter.InterfaceC1878a interfaceC1878a) {
        if (list != null && list.size() != 0) {
            AdPagerAdapter adPagerAdapter = this.f4237a;
            adPagerAdapter.f4228e = interfaceC1878a;
            adPagerAdapter.f4235c.clear();
            if (list.size() > 0) {
                adPagerAdapter.f4235c.addAll(list);
            }
            adPagerAdapter.notifyDataSetChanged();
            this.mViewPager.setCurrentItem(new Random().nextInt(list.size()) + (this.f4237a.getCount() / 2));
        }
        this.f4240d = true;
        this.f4238b.postDelayed(this.f4239c, 6000L);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.f4240d) {
            int action = motionEvent.getAction();
            if (action == 1 || action == 3 || action == 4) {
                this.f4238b.removeCallbacks(this.f4239c);
                this.f4238b.postDelayed(this.f4239c, 6000L);
            } else if (action == 0) {
                this.f4238b.removeCallbacks(this.f4239c);
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        this.f4240d = false;
        this.f4238b.removeCallbacksAndMessages(null);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDisplayHint(int i) {
        super.onDisplayHint(i);
//        LogUtils.m3527a();
    }
}
