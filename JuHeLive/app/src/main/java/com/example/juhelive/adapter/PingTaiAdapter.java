package com.example.juhelive.adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.RequiresApi;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.juhelive.Bean.PingTaiBean;
import com.example.juhelive.LiveActivity;
import com.example.juhelive.R;

import java.util.ArrayList;
import java.util.List;

public class PingTaiAdapter extends RecyclerView.Adapter<PingTaiAdapter.NormalHolder> {


    private List<PingTaiBean> mList;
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

    public PingTaiAdapter(Context context, List<PingTaiBean> fruitList) {
        this.mList = fruitList;
        this.context = context;

    }

    @Override

    public NormalHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_pingtai_cover, parent, false);
        NormalHolder holder = new NormalHolder(view);
        return holder;
    }

    @Override
    public void onBindViewHolder(NormalHolder holder, @SuppressLint("RecyclerView") int position) {
//        ImageView img_avatar;
//        ImageView image_vip;
//        ImageView img_cover;
//        TextView tv_name;
//        TextView tv_play_num;
//        TextView tv_comment_num;
//        TextView tv_like_num;
//        TextView tv_duration;
//        TextView tv_title;

        PingTaiBean pingTai = mList.get(position);
        //holder.mImage.setImageResource(fruit.getPicUrl());
        //加载网络图片 需要导入Glide依赖库


        holder.post_title.setText(pingTai.getTitle());
        Glide.with(context).load(pingTai.getXinimg()).into(holder.post_img);

        holder.post_img.setOnClickListener(new View.OnClickListener() {
            @RequiresApi(api = Build.VERSION_CODES.N)
            @Override
            public void onClick(View view) {
                //Toast.makeText(blmvMainActivity,fruit.play_url,Toast.LENGTH_SHORT).show();

                Intent intent = new Intent(context, LiveActivity.class);//启动播放页面
                intent.putExtra("liveInfo", mList.get(position));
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


    public void setData(List<PingTaiBean> mList) {
        this.mList = mList;
        // 刷新数据
        notifyDataSetChanged();
    }

    //为相应逻辑添加数据
    public void addData(List<PingTaiBean> mList) {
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
