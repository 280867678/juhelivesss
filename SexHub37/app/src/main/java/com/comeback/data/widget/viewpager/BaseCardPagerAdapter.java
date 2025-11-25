package com.comeback.data.widget.viewpager;

import android.content.Context;
import android.view.LayoutInflater;

import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class BaseCardPagerAdapter<T> extends RecyclingPagerAdapter {

    /* renamed from: b */
    public boolean f4234b = true;

    /* renamed from: c */
    public ArrayList<T> f4235c = new ArrayList<>();

    /* renamed from: d */
    public LayoutInflater f4236d;

    public BaseCardPagerAdapter(Context context) {
        this.f4236d = LayoutInflater.from(context);
    }

    /* renamed from: b */
    public int m8586b() {
        return this.f4235c.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.f4234b ? m8586b() * 10000 : m8586b();
    }
}
