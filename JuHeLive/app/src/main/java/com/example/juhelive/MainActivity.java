package com.example.juhelive;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.widget.Toast;

import com.example.juhelive.Bean.PingTaiBean;
import com.example.juhelive.adapter.PingTaiAdapter;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.footer.ClassicsFooter;
import com.scwang.smartrefresh.layout.header.ClassicsHeader;
import com.scwang.smartrefresh.layout.listener.OnLoadMoreListener;
import com.scwang.smartrefresh.layout.listener.OnRefreshListener;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.FormBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;


//备用域名：api.maiyoux.com:81
//        最新域名获取地址：https://www.ebay.com/usr/xiar279
public class MainActivity extends AppCompatActivity {
    public List<PingTaiBean> list = new ArrayList<>();
    RecyclerView recyclerView;
    GridLayoutManager layoutManager;
    PingTaiAdapter adapter;
    private SmartRefreshLayout refreshLayout;//刷新布局
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        refreshLayout = findViewById(R.id.refreshLayout);
        recyclerView = (RecyclerView)findViewById(R.id.rv);
        //LayoutManager用于指定RecyclerView的布局方式。LinearLayoutManager指的是线性布局。
        //LinearLayoutManager layoutManager = new LinearLayoutManager(this);
        layoutManager = new GridLayoutManager(MainActivity.this, 3);
        recyclerView.setLayoutManager(layoutManager);
        getAllLiveInfo();


        //下拉刷新
        refreshLayout.setRefreshHeader(new ClassicsHeader(MainActivity.this));
        //上拉加载
        refreshLayout.setRefreshFooter(new ClassicsFooter(MainActivity.this));
        //为下来刷新添加事件
        refreshLayout.setOnRefreshListener(new OnRefreshListener() {
            @Override
            public void onRefresh(RefreshLayout refreshlayout) {
//                initData();
                adapter.notifyDataSetChanged();
                refreshlayout.finishRefresh(2000/*,false*/);//传入false表示刷新失败
            }
        });
        //为上拉下载添加事件
        refreshLayout.setOnLoadMoreListener(new OnLoadMoreListener() {
            @Override
            public void onLoadMore(RefreshLayout refreshlayout) {
                Toast.makeText(MainActivity.this,"到底啦！！！",Toast.LENGTH_LONG).show();
                refreshlayout.finishLoadMore(2000/*,false*/);//传入false表示加载失败
            }
        });

    }


    private void getAllLiveInfo() {
//        Map form = new HashMap();
//        form.put("bundle_id", "com.doecn.blmv");
//        form.put("token", "3b7a439549a63153594b5a14724400a6");
//        form.put("oauth_id", "b2c305bf92a9dc90af3eae369764e54a");
//        form.put("oauth_type", "android");
//        form.put("version", "3.1.5");
//        form.put("new_player", "fx");
//
//        JSONObject jsonObject = new JSONObject(form);//转换成JSON格式
//        String jsonStr = jsonObject.toString();
//        System.out.println("FFFFFFFFFFFFFFFFFFFform:" + form.toString());
//        System.out.println("FFFFFFFFFFFFFFFFFFFjsonStr:" + jsonStr);


        //第一步创建OKHttpClient
        OkHttpClient client = new OkHttpClient.Builder()
                .build();
//        long currentTimeMillis = System.currentTimeMillis() / 1000;
//        String datajia = DataJiaJieMi.m15641b("ljhlksslgkjfhlksuo8472rju6p2od03", jsonStr);
//        String sign = MD5Util.m15777a(DataJiaJieMi.m15636a("data=" + datajia + "&timestamp=" + currentTimeMillis + "kihfks3kjdhfksjh3kdjfs745dkslfh4"));
//        ////默认普通提交表单MediaType.parse("application/x-www-form-urlencoded")
//        RequestBody requestBody = new FormBody.Builder()
//                .add("timestamp", String.valueOf(currentTimeMillis))
//                .add("data", datajia)
//                .add("sign", sign)
//                .build();


        String UserAgentHUAWEI = "Mozilla/5.0 (Linux; U; Android 8.0.0; zh-CN; HUAWEI NXT-TL00 Build/HUAWEINXT-TL00) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/57.0.2987.108 UCBrowser/12.1.4.994 Mobile Safari/537.36";

        //第三步创建Rquest
        Request request = new Request.Builder()
                .url("http://api.hclyz.com:81/mf/json.txt")
//                .addHeader("Accept-Encoding", "gzip")
//                .addHeader("Accept-Language", "zh-CN,zh;q=0.8")
//                .addHeader("User-Agent", "okhttp-okgo/jeasonlzy")
                .get()
                .build();
        //第四步创建call回调对象
        final Call call = client.newCall(request);
        //第五步发起请求
        call.enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                Log.e("onFailure", e.getMessage());
            }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                final String result = response.body().string();
//                Log.e("返回数据：",result);


                try {
                    JSONObject jsonOb = new JSONObject(result);
                    String pingtai = jsonOb.optString("pingtai", null);
                    JSONArray jsonArray = new JSONArray(pingtai);
                    for (int i = 0; i < jsonArray.length(); i++) {
                        PingTaiBean p = new PingTaiBean();
                        // JSON数组里面的具体-JSON对象
                        JSONObject items = jsonArray.getJSONObject(i);
                        String address = items.optString("address", null);
                        String xinimg = items.optString("xinimg", null);
                        String number = items.optString("Number", null);
                        String title = items.optString("title", null);
                        p.setAddress(address);
                        p.setNumber(number);
                        p.setTitle(title);
                        p.setXinimg(xinimg);
                        list.add(p);
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }


//                JsonParser jsonParser = new JsonParser();
//                JsonObject jsonObjects = jsonParser.parse(result).getAsJsonObject();
//                Gson gson = new GsonBuilder().setPrettyPrinting().create();
//                String str = gson.toJson(jsonObjects);
//                Log.e("返回数据：", str);


                Message message = new Message();
                message.what = 1;
                message.obj = list;
                handler.sendMessage(message);

            }
        });
    }



    Handler handler = new Handler() {
        @SuppressLint("HandlerLeak")
        @Override
        public void handleMessage(@NonNull Message msg) {
            super.handleMessage(msg);
            if (msg.what == 1) {

                adapter = new PingTaiAdapter(MainActivity.this, list);
                recyclerView.setAdapter(adapter);
                adapter.notifyDataSetChanged();
//                Toast.makeText(getContext(), textView6.getText() + "首次加载", Toast.LENGTH_SHORT).show();
            }
        }
    };





}