package com.comeback.data.ui.md.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;

import com.bumptech.glide.Glide;
import com.comeback.data.App;
import com.comeback.data.base.BaseAbstractAdapter;
import com.comeback.data.base.BaseViewHolder;
import com.comeback.data.ui.commom.PlayActivity;
import com.comeback.data.ui.md.Util.MdImageLoad;
import com.comeback.data.ui.md.bean.VideoList;
import com.sexy.hub.R;

import butterknife.BindView;
import butterknife.internal.Utils;

public class VideoAdapter extends BaseAbstractAdapter<VideoList.DataEntity> {

    /* renamed from: com.comeback.data.ui.md.adapter.VideoAdapter$Holder */
    /* loaded from: classes.dex */
    public static class Holder extends BaseViewHolder<VideoList.DataEntity> {

        /* renamed from: a */
        public VideoAdapter f3044a;

        /* renamed from: b */
        public VideoList.DataEntity f3045b;
        @BindView(R.id.iv_img)
        public ImageView ivImg;

        public Holder(View view, VideoAdapter videoAdapter) {
            super(view);
            this.f3044a = videoAdapter;

            View m4516b = Utils.findRequiredView(view, R.id.iv_img, "field 'ivImg' and method 'onClick'");
//            holder.ivImg = (ImageView) Utils.m4517a(m4516b, R.id.iv_img, "field 'ivImg'", ImageView.class);
//            this.f3047c = m4516b;
            m4516b.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    PlayActivity.m9693m(f3044a.f296a, f3045b.getVideo_url(), f3045b.getTitle());
                }
            });

        }

        @Override // com.comeback.data.base.BaseViewHolder
        /* renamed from: a */
        public void mo8609a(VideoList.DataEntity dataEntity) {
            VideoList.DataEntity dataEntity2 = dataEntity;
            this.f3045b = dataEntity2;
            String thumb = dataEntity2.getThumb();
            ImageView imageView = this.ivImg;
            if (TextUtils.isEmpty(thumb)) {
                return;
            }
            Glide.with(App.f283b).load(new MdImageLoad(thumb)).error(R.drawable.default_img_bg).into(imageView);
        }
    }


    public VideoAdapter(Context context) {
        super(context);
    }

    @NonNull
    /* renamed from: f */
    public BaseViewHolder m8980f(@NonNull ViewGroup viewGroup) {
        return new Holder(this.f298c.inflate(R.layout.item_md_video, viewGroup, false), this);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public /* bridge */ /* synthetic */ BaseViewHolder<VideoList.DataEntity> onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return m8980f(viewGroup);
    }
}

