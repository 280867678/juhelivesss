package com.comeback.data.widget.viewpager;

import android.view.View;

import androidx.viewpager.widget.ViewPager;

public class ScaleTransformer implements ViewPager.PageTransformer {
    @Override // androidx.viewpager.widget.ViewPager.PageTransformer
    public void transformPage(View view, float f) {
        if (f < -1.0f || f > 1.0f) {
            view.setScaleX(0.97f);
            view.setScaleY(0.92f);
        } else if (f < 0.0f) {
            view.setScaleX((f * 0.029999971f) + 1.0f);
            view.setScaleY((0.07999998f * f) + 1.0f);
        } else {
            view.setScaleX(1.0f - (f * 0.029999971f));
            view.setScaleY(1.0f - (0.07999998f * f));
        }
    }
}
