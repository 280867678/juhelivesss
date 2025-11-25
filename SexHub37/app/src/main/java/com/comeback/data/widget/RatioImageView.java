package com.comeback.data.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;

import androidx.appcompat.widget.AppCompatImageView;

import com.sexy.hub.R;

//import p090g.p135e.p136a.C3730d;

/* loaded from: classes.dex */
public class RatioImageView extends AppCompatImageView {

    /* renamed from: a */
    public float f4214a;

    /* renamed from: b */
    public Path f4215b;

    /* renamed from: c */
    public float f4216c;

    public RatioImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Path path = new Path();
        this.f4215b = path;
        this.f4215b = path;
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.RatioImageView, R.attr.ratio, 0);
        try {
            this.f4214a = obtainStyledAttributes.getFloat(2, 1.0f);
            this.f4216c = obtainStyledAttributes.getDimension(1, 0.0f);
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        if (this.f4216c > 0.0f) {
            canvas.clipPath(this.f4215b);
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onDrawForeground(Canvas canvas) {
        if (this.f4216c > 0.0f) {
            canvas.clipPath(this.f4215b);
        }
        super.onDrawForeground(canvas);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i, int i2) {
        int size = MeasureSpec.getSize(i);
        setMeasuredDimension(size, (int) (size * this.f4214a));
        if (this.f4216c > 0.0f) {
            this.f4215b.reset();
            Path path = this.f4215b;
            RectF rectF = new RectF(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            float f = this.f4216c;
            path.addRoundRect(rectF, f, f, Path.Direction.CCW);
        }
    }

    public void setRatio(float f) {
        this.f4214a = f;
        postInvalidate();
    }
}
