package com.comeback.data.widget.viewpager;

import android.content.Context;
import android.view.animation.Interpolator;
import android.widget.Scroller;

public class ViewPagerScroller extends Scroller {
    /* renamed from: a */
    public int f11029a;

    public ViewPagerScroller(Context context, Interpolator interpolator) {
        super(context, interpolator);
        this.f11029a = 500;
    }

    @Override // android.widget.Scroller
    public void startScroll(int i, int i2, int i3, int i4, int i5) {
        super.startScroll(i, i2, i3, i4, this.f11029a);
    }

    @Override // android.widget.Scroller
    public void startScroll(int i, int i2, int i3, int i4) {
        super.startScroll(i, i2, i3, i4, this.f11029a);
    }
}
