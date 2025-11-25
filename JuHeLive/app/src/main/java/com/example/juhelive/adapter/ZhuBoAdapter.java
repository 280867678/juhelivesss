package com.example.juhelive.adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.RequiresApi;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.juhelive.API;
import com.example.juhelive.Bean.PingTaiBean;
import com.example.juhelive.Bean.ZhuBoBean;
import com.example.juhelive.LiveActivity;
import com.example.juhelive.PlayerActivity;
import com.example.juhelive.R;

import java.util.ArrayList;
import java.util.List;

public class ZhuBoAdapter extends RecyclerView.Adapter<ZhuBoAdapter.NormalHolder> {


    private List<ZhuBoBean> mList;
    private Context context;

    class NormalHolder extends RecyclerView.ViewHolder {
        ImageView post_img;
        TextView post_title;


        public NormalHolder(View view) {
            super(view);
            post_img = (ImageView) view.findViewById(R.id.post_img);
            post_title = (TextView) view.findViewById(R.id.post_title);
        }

    }

    public ZhuBoAdapter(Context context, List<ZhuBoBean> fruitList) {
        this.mList = fruitList;
        this.context = context;

    }

    @Override

    public ZhuBoAdapter.NormalHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_pingtai_cover, parent, false);
        ZhuBoAdapter.NormalHolder holder = new ZhuBoAdapter.NormalHolder(view);
        return holder;
    }

    @Override
    public void onBindViewHolder(ZhuBoAdapter.NormalHolder holder, @SuppressLint("RecyclerView") int position) {
//        ImageView img_avatar;
//        ImageView image_vip;
//        ImageView img_cover;
//        TextView tv_name;
//        TextView tv_play_num;
//        TextView tv_comment_num;
//        TextView tv_like_num;
//        TextView tv_duration;
//        TextView tv_title;

        ZhuBoBean zhuBo = mList.get(position);
        //holder.mImage.setImageResource(fruit.getPicUrl());
        //加载网络图片 需要导入Glide依赖库


        holder.post_title.setText(zhuBo.getTitle());
        Glide.with(context).load(zhuBo.getImg()).into(holder.post_img);

        holder.post_img.setOnClickListener(new View.OnClickListener() {
            @RequiresApi(api = Build.VERSION_CODES.N)
            @Override
            public void onClick(View view) {
                //Toast.makeText(blmvMainActivity,fruit.play_url,Toast.LENGTH_SHORT).show();

                Intent intent = new Intent(context, PlayerActivity.class);//启动播放页面
                intent.putExtra("zhubo", mList.get(position));
//                intent.putExtra("zhuboList", (Parcelable) mList);
//                intent.putExtra(PlayerActivity.TRANSITION, true);
                API.mList = mList;
                context.startActivity(intent);
            }
        });

    }

    @Override
    public int getItemCount() {
        return mList.size();
    }

    @Override
    public long getItemId(int position) {
        return position;
    }


    public void setData(List<ZhuBoBean> mList) {
        this.mList = mList;
        // 刷新数据
        notifyDataSetChanged();
    }

    //为相应逻辑添加数据
    public void addData(List<ZhuBoBean> mList) {
        if (mList == null) {
            mList = new ArrayList<>();
        }
        this.mList.addAll(mList);
//        notifyDataSetChanged();
        notifyItemRangeChanged(0, this.mList.size());
//        notifyItemRangeChanged();

    }
//————————————————
//    版权声明：本文为CSDN博主「奔跑中的小猿」的原创文章，遵循CC 4.0 BY-SA版权协议，转载请附上原文出处链接及本声明。
//    原文链接：https://blog.csdn.net/weixin_42230348/article/details/103069707
//
//
}
