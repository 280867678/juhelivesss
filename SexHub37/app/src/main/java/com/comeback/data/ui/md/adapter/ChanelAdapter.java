package com.comeback.data.ui.md.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.UiThread;

import com.comeback.data.App;
import com.comeback.data.base.BaseAbstractAdapter;
import com.comeback.data.base.BaseViewHolder;
import com.comeback.data.ui.md.ChanelActivity;
import com.comeback.data.ui.md.bean.ChanelList;
import com.comeback.data.util.GlideUtil;
import com.sexy.hub.R;

import butterknife.BindView;
import butterknife.Unbinder;
import butterknife.internal.Utils;

public class ChanelAdapter extends BaseAbstractAdapter<ChanelList.DataEntity> {

    /* renamed from: com.comeback.data.ui.md.adapter.ChanelAdapter$Holder */
    /* loaded from: classes.dex */
    public static class Holder extends BaseViewHolder<ChanelList.DataEntity> {

        /* renamed from: a */
        public ChanelAdapter f3039a;

        /* renamed from: b */
        public ChanelList.DataEntity f3040b;
        @BindView(R.id.iv_img)
        public ImageView ivImg;
        @BindView(R.id.tv_desc)
        public TextView tvDesc;
        @BindView(R.id.tv_title)
        public TextView tvTitle;
        @BindView(R.id.tv_total)
        public TextView tvTotal;

        public Holder(View view, ChanelAdapter chanelAdapter) {
            super(view);
            this.f3039a = chanelAdapter;
            View m4516b = Utils.findRequiredView(view, R.id.card_view, "method 'onClick'");
            m4516b.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    ChanelActivity.m8984t(f3039a.f296a, f3040b.getName(), String.valueOf(f3040b.getId()));
                }
            });
        }

        @Override // com.comeback.data.base.BaseViewHolder
        /* renamed from: a */
        public void mo8609a(ChanelList.DataEntity dataEntity) {
            ChanelList.DataEntity dataEntity2 = dataEntity;
            this.f3040b = dataEntity2;
            GlideUtil.m10429t0(dataEntity2.getImage(), this.ivImg);
            this.tvTitle.setText(dataEntity2.getName());
            TextView textView = this.tvTotal;
            textView.setText(dataEntity2.getTotal() + "个片儿");
            this.tvDesc.setText(dataEntity2.getDesc());
        }
    }



    public ChanelAdapter(Context context) {
        super(context);
    }

    @NonNull
    /* renamed from: f */
    public BaseViewHolder m8981f(@NonNull ViewGroup viewGroup) {
        return new Holder(this.f298c.inflate(R.layout.item_md_chanel, viewGroup, false), this);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public /* bridge */ /* synthetic */ BaseViewHolder<ChanelList.DataEntity> onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return m8981f(viewGroup);
    }
}

