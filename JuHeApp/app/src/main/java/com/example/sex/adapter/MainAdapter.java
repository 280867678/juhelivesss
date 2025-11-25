package com.example.sex.adapter;



import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.bumptech.glide.Glide;
import com.bumptech.glide.request.RequestOptions;
import com.example.sex.R;
import com.example.sex.bean.HomeBean;
import com.example.sex.util.StringFog;

import butterknife.BindView;
import butterknife.OnClick;
//import com.comeback.data.base.BaseAbstractAdapter;
//import com.comeback.data.base.BaseViewHolder;
//import com.comeback.data.p013ui.main.bean.HomeBean;
//import com.comeback.data.p385new.R;
//import com.comeback.data.widget.RatioImageView;
//import p006c.p007a.p008a.p010b.p011g.PlaybackStateCompatApi21;
//import p029d.p030c.DebouncingOnClickListener;
//import p029d.p030c.Utils;
//import p035f.p049d.p050a.Glide;
//import p035f.p049d.p050a.p074s.RequestOptions;
//import p035f.p080e.p081a.StringFog;
//import p035f.p080e.p081a.p087i.p090c.GrayscaleTransformation;

/* renamed from: com.comeback.data.ui.main.adapter.MainAdapter */
public class MainAdapter extends BaseAbstractAdapter<HomeBean> {

    /* renamed from: d */
    public MainAdapter.MainAdapterOnClick f2750d;

    /* renamed from: com.comeback.data.ui.main.adapter.MainAdapter$Holder */
    public static class Holder extends BaseViewHolder<HomeBean> {

        /* renamed from: a */
        public HomeBean f2751a;

        /* renamed from: b */
        public MainAdapter f2752b;
        @BindView(R.id.iv_head)
        public ImageView ivHead;
        @BindView(R.id.tv_title)
        public TextView tvTitle;

        public Holder(View view, MainAdapter mainAdapter) {
            super(view);
            this.f2752b = mainAdapter;


        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.comeback.data.base.BaseViewHolder
        /* renamed from: a */
        public void mo8798a(HomeBean homeBean) {
            HomeBean homeBean2 = homeBean;
            this.f2751a = homeBean2;
//            if (!TextUtils.isEmpty(homeBean2.getIconUrl())) {
//                StringFog.m182u0(homeBean2.getIconUrl(), this.ivHead);
//            } else if (homeBean2.getTask() == null) {
//                this.ivHead.setImageResource(homeBean2.getRes());
//            } else {
//                Glide.with(this.f2752b.f261a).load(Integer.valueOf(homeBean2.getRes())).into(RequestOptions.m8101B(new GrayscaleTransformation())).mo24688G(this.ivHead);
//            }
            Glide.with(this.f2752b.f261a).load(Integer.valueOf(homeBean2.getRes())).into(this.ivHead);
//            Log.e("MainAdapter:",homeBean2.getName());
            this.tvTitle.setText(homeBean2.getName());
//            this.ivHead.setOnClickListener(f2752b.f2750d.onClick(homeBean));
            MainAdapterOnClick aVar = f2752b.f2750d;
            if (aVar != null) {
                aVar.onClick(f2751a);
            }

        }
    }



    /* renamed from: com.comeback.data.ui.main.adapter.MainAdapter$a */
    public interface MainAdapterOnClick {
        /* renamed from: a */

        void onClick(HomeBean homeBean);
    }

    public MainAdapter(Context context) {
        super(context);
    }

    /* JADX WARN: Incorrect args count in method signature: (Landroid/view/ViewGroup;I)Lcom/comeback/data/base/BaseViewHolder<Lcom/comeback/data/ui/main/bean/HomeBean;>; */
    @NonNull
    /* renamed from: f */
    public BaseViewHolder mo15674f(@NonNull ViewGroup viewGroup) {
        return new Holder(this.f263c.inflate(R.layout.item_home_main, viewGroup, false), this);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public /* bridge */ /* synthetic */ BaseViewHolder<HomeBean> onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return mo15674f(viewGroup);
    }
}

