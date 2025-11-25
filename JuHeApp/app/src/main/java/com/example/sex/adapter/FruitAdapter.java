package com.example.sex.adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.core.view.PointerIconCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.sex.R;
import com.example.sex.bean.HomeBean;
import com.example.sex.ui.madou.MdActivity;

import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;

public class FruitAdapter extends RecyclerView.Adapter<FruitAdapter.ViewHolder> {
    private List<HomeBean> mFruitList;  //数据源，在new此类的时候传入
    private Context mContext;

    //静态内部类， 每个条目对应的布局
    static class ViewHolder extends RecyclerView.ViewHolder {
        @BindView(R.id.iv_head)
        public ImageView ivHead;
        @BindView(R.id.tv_title)
        public TextView tvTitle;

        public ViewHolder(View view) {
            super(view);
            ButterKnife.bind(this, view);//此处进行绑定
        }

    }

    //FruitAdapter的构造方法，加入了数据源参数，在构造的时候赋值给mFruitList
    public FruitAdapter(Context context, List<HomeBean> fruitList) {
        mContext = context;
        mFruitList = fruitList;
    }

    //用于创建ViewHolder实例,并把加载的布局传入到ViewHolder的构造函数去
    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_home_main, parent, false);
        ViewHolder holder = new ViewHolder(view);
        return holder;
    }

    //是用于对子项的数据进行赋值,会在每个子项被滚动到屏幕内时执行。position得到当前项的Fruit实例
    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {

        HomeBean fruit = mFruitList.get(position);
//        holder.fruitImage.setImageResource(fruit.getImageId());
//        holder.fruitName.setText(fruit.getName());
//        holder.ivHead.setImageResource(fruit.getRes());
        holder.tvTitle.setText(fruit.getName());
        Glide.with(mContext).load(fruit.getRes()).into(holder.ivHead);

        holder.ivHead.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("ResourceType")
            @Override
            public void onClick(View view) {
                int type = fruit.getType();
                Toast.makeText(holder.ivHead.getContext(), type + "k", Toast.LENGTH_LONG).show();
                switch (type) {
                    case 1:
//                        MyLiveActivity.m2270m(this);
                        return;
                    case 2:
//                        VideoSearchActivity.m3814A(this);
                        return;
                    case 3:
//                        KmLaunchActivity.m2864n(this);
                        return;
                    case 4:
//                        MmLaunchActivity.m3415o(this);
                        return;
                    case 5:
//                        XJLaunchActivity.m4746n(this);
                        return;
                    case 6:
//                        DNActivity.m1234l(this);
                        return;
                    case 7:
//                        LouFengActivity.m4099n(this);
                        return;
                    case 8:
//                        Tv91LauncherActivity.m4457l(this);
                        return;
                    case 9:
//                        LutubeLaunchActivity.m3114q(this);
                        return;
                    case 10:
//                        IQYLaunchActivity.m2493m(this);
                        return;
                    case 11:
//                        GkjLauncherActivity.m2044l(this);
                        return;
                    case 12:
//                        FuLao2Launch2Activity.m1656m(this);
                        return;
                    case 13:
//                        HGBrowseActivity.m2238l(this);
                        return;
                    case 14:
//                        SlfLauncherActivity.m4258l(this);
                        return;
                    case 15:
//                        XMLauncherActivity.m4596l(this);
                        return;
                    case 16:
//                        CucumberLauncherActivity.m998o(this);
                        return;
                    case 17:
//                        MyFengliuActivity.m1473u(this);
                        return;
                    case 18:
//                        mo15647n();
                        return;
                    case 19:
//                        IsiyuLaunchActivity.m2587l(this);
                        return;
                    case 20:
//                        H5Activity.m345l(this, StringFog.m8199a("XxYXFBhJFhweHwNeSFpNCFgPTBIEFxYCXQ5AChQ="));
                        return;
                    case 21:
//                        Km2LaunchActivity.m2967n(this);
                        return;
                    case 22:
//                        BaLauncherActivity.m576m(this);
                        return;
                    case 23:
//                        XHLBrowseActivity.m4535l(this);
                        return;
                    case 24:
//                        PicActivity.m2884n(this);
                        return;
                    case 25:
//                        H5Activity.m346m(this, StringFog.m8199a("XxYXFFFcFlcAC1xVVhIaERg="), -2);
                        return;
                    case 26:
//                        DsActivity.m1330m(this);
                        return;
                    case 27:
//                        BaleActivity.m665m(this);
                        return;
                    case 28:
//                        AvboboLaunchActivity.m428l(this);
                        return;
                    case 29:
//                        YXActivity.m4112n(this);
                        return;
                    case 30:
//                        MimeiLauncherActivity.m3676q(this);
                        return;
                    case 31:
//                        XXBrowseActivity.m4690m(this);
                        return;
                    case 32:
//                        LiveChanelActivity.m3048u(this);
                        return;
                    case 33:
//                        CmActivity.m800m(this);
                        return;
                    case 34:
//                        HGDDBrowseActivity.m2253m(this);
                        return;
                    case 35:
//                        NanaLaunchActivity.m3868q(this);
                        return;
                    case 36:
//                        CucumberLauncherActivity.m999p(this);
                        return;
                    case 37:
//                        H5Activity.m345l(this, Constant.f8222f0);
                        return;
                    case 38:
//                        JavActivity.m2694m(this);
                        return;
                    case 39:
//                        AMJLauncherActivity.m353n(this);
                        return;
                    case 40:
//                        JHLFActivity.m2809n(this);
                        return;
                    case 41:
//                        TomatoLaunchActivity.m4410l(this);
                        return;
                    case 42:
//                        AppActivity.m3272o(this, homeBean.getUrl());
                        return;
                    case 43:
//                        ZYBrowseActivity.m4015l(this);
                        return;
                    case 44:
//                        HmLauncherActivity.m2314m(this);
                        return;
                    case 45:
//                        MdActivity.m3604m(this);
                        mContext.startActivity(new Intent(mContext.getApplicationContext(),MdActivity.class));
                        return;
                    case 46:
//                        Km2LaunchActivity.m2968o(this);
                        return;
                    case 47:
//                        InsLaunchActivity.m2393o(this);
                        return;
                    case 48:
//                        MdActivity.m3605n(this);
                        return;
                    case 49:
//                        GDianActivity.m1867m(this);
                        return;
                    case 50:
//                        FengliuActivity.m1431w(this);
                        return;
                    case 51:
//                        FruitActivity.m1512l(this);
                        return;
                    default:
                        switch (type) {
                            case PointerIconCompat.TYPE_CONTEXT_MENU:
//                                CollectActivity.m3279l(this);
                                return;
                            case PointerIconCompat.TYPE_HAND:
//                                DownloadActivity.m3284q(this);
                                return;
                            case PointerIconCompat.TYPE_HELP:
//                                QuestionActivity.m3324l(this);
                                return;
                            default:
                                return;
                        }
                }


            }
        });

    }

    //返回RecyclerView的子项数目
    @Override
    public int getItemCount() {
        return mFruitList.size();
    }


}