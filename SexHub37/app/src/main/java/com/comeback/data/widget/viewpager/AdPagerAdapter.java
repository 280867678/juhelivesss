package com.comeback.data.widget.viewpager;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;

import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;

import com.comeback.data.ui.main.bean.BannerInterface;
import com.sexy.hub.R;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.Unbinder;
//import p017c.p018a.p019a.p021b.p022g.PlaybackStateCompatApi21;
//import p084e.p085c.DebouncingOnClickListener;
//import p084e.p085c.Utils;
//import p090g.p135e.p136a.p138g.BannerInterface;

/* loaded from: classes.dex */
public class AdPagerAdapter extends BaseCardPagerAdapter<BannerInterface> {

    /* renamed from: e */
    public InterfaceC1878a f4228e;

    /* loaded from: classes.dex */
    public static class SpikePagerItemViewHolder {

        /* renamed from: a */
        public AdPagerAdapter f4229a;

        /* renamed from: b */
        public BannerInterface f4230b;
        @BindView(R.id.iv_img)
        public ImageView mIvImg;

        public SpikePagerItemViewHolder(View view, AdPagerAdapter adPagerAdapter) {
            ButterKnife.bind(this, view);
            this.f4229a = adPagerAdapter;
        }
    }


    /* renamed from: com.comeback.data.widget.viewpager.AdPagerAdapter$a */
    /* loaded from: classes.dex */
    public interface InterfaceC1878a {
        /* renamed from: a */
        void mo3534a(BannerInterface bannerInterface);
    }

    public AdPagerAdapter(Context context) {
        super(context);
    }
}
