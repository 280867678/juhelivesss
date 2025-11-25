package com.comeback.data.ui.main.adapter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.request.RequestOptions;
import com.comeback.data.App;
import com.comeback.data.base.BaseAbstractAdapter;
import com.comeback.data.base.BaseViewHolder;
import com.comeback.data.ui.main.bean.HomeBean;
import com.comeback.data.util.GlideUtil;
import com.comeback.data.util.GrayscaleTransformation;
import com.comeback.data.widget.RatioImageView;
import com.sexy.hub.R;

import butterknife.BindView;
import butterknife.OnClick;
import butterknife.Unbinder;
import butterknife.internal.Utils;
//import p017c.p018a.p019a.p021b.p022g.PlaybackStateCompatApi21;
//import p084e.p085c.DebouncingOnClickListener;
//import p084e.p085c.Utils;
//import p090g.p104d.p105a.Glide;
//import p090g.p104d.p105a.p129s.RequestOptions;
//import p090g.p135e.p136a.p142i.p145c.GrayscaleTransformation;

/* renamed from: com.comeback.data.ui.main.adapter.MainAdapter */
/* loaded from: classes.dex */
public class MainAdapter extends BaseAbstractAdapter<HomeBean> {

    /* renamed from: d */
    public static InterfaceC1478a f2810d;

    /* renamed from: com.comeback.data.ui.main.adapter.MainAdapter$Holder */
    /* loaded from: classes.dex */
    public static class Holder extends BaseViewHolder<HomeBean> {

        /* renamed from: a */
        public HomeBean f2811a;

        /* renamed from: b */
        public MainAdapter f2812b;
        @BindView(R.id.iv_head)
        public RatioImageView ivHead;
        @BindView(R.id.tv_title)
        public TextView tvTitle;

        public Holder(View view, MainAdapter mainAdapter) {
            super(view);
            this.f2812b = mainAdapter;

            View m4516b = Utils.findRequiredView(view, R.id.ll_root, "method 'play'");
//            this.f2814c = m4516b;
            m4516b.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
//                    Holder holder = this.f2815c;
//                    InterfaceC1478a interfaceC1478a = this.f2812b.f2810d;
                    if (f2810d != null) {
                        f2810d.mo3937a(f2811a);
                    }
                }
            });
        }

        @Override // com.comeback.data.base.BaseViewHolder
        /* renamed from: a */
        public void mo8609a(HomeBean homeBean) {
            HomeBean homeBean2 = homeBean;
            this.f2811a = homeBean2;
            if (!TextUtils.isEmpty(homeBean2.getIconUrl())) {
                GlideUtil.m10429t0(homeBean2.getIconUrl(), this.ivHead);

            } else if (homeBean2.getTask() == null) {
                this.ivHead.setImageResource(homeBean2.getRes());
            } else {
                Glide.with(this.f2812b.f296a).load(Integer.valueOf(homeBean2.getRes())).apply(RequestOptions.bitmapTransform(new GrayscaleTransformation())).into(this.ivHead);
            }
            this.tvTitle.setText(homeBean2.getName());
        }


    }



    /* renamed from: com.comeback.data.ui.main.adapter.MainAdapter$a */
    /* loaded from: classes.dex */
    public interface InterfaceC1478a {
        /* renamed from: a */
        void mo3937a(HomeBean homeBean);
    }

    public MainAdapter(Context context) {
        super(context);
    }

    @NonNull
    /* renamed from: f */
    public BaseViewHolder m9045f(@NonNull ViewGroup viewGroup) {
        return new Holder(this.f298c.inflate(R.layout.item_home_main, viewGroup, false), this);
    }

//    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
//    @NonNull
//    public /* bridge */ /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
//        return m9045f(viewGroup);
//    }


    @NonNull
    @Override
    public BaseViewHolder<HomeBean> onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return m9045f(parent);
    }




}
