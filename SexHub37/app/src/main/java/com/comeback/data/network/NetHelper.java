package com.comeback.data.network;



import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;

import com.comeback.data.App;
import com.comeback.data.Constant;

import java.io.File;
import java.io.IOException;
import java.net.Proxy;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

import okhttp3.Cache;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import retrofit2.CallAdapter;
import retrofit2.Converter;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava.RxJavaCallAdapterFactory;
import retrofit2.converter.gson.GsonConverterFactory;

public class NetHelper {

    public static volatile NetHelper f10611b;

    public final ApiService f10612a;

    public static String f10416c = Constant.f10988q0;

    public NetHelper() {
//        C5067d c5067d = new C5067d(new File(App.f283b.getCacheDir(), StringFog.m4028a("ehsgBQgbXA==")), 10485760);
        Cache  c5067d = new Cache(new File(App.f283b.getCacheDir(), "MyCache"), 10485760);

        OkHttpClient.Builder  c5063a = new OkHttpClient.Builder ();

        Interceptor cacheInterceptor = new Interceptor() {
            @Override
            public Response intercept(Chain chain) throws IOException {
//                Request request = chain.request();
//                if (!AppUtils.isNetworkReachable(AppAplication.getContext())) {
//                    request = request.newBuilder()
//                            .cacheControl(CacheControl.FORCE_CACHE)
//                            .build();
//                }
                Response response = chain.proceed(chain.request());
                if (m10456k0(App.f283b) && response != null) {
                    int maxAge = 20;

                    // 有网络时 设置缓存超时时间0个小时
                    response.newBuilder()
                            .header("Cache-Control", "public, max-age=" + maxAge)
                            .removeHeader("Pragma")// 清除头信息，因为服务器如果不支持，会返回一些干扰信息，不清除下面无法生效
                            .build();
                } else if (response != null) {
                    //无网络时，设置超时为4周
                    int maxStale = 2419200;//60 * 60 * 24 * 28;
                    response.newBuilder()
                            .header("Cache-Control", "public, only-if-cached, max-stale=" + maxStale)
                            .removeHeader("Pragma")
                            .build();
                }

                return response;
            }
        };

//        c5063a.addInterceptor(new Interceptor() {
//            @Override
//            public Response intercept(Chain chain) throws IOException {
//                String m4028a = "Cache-Control";
//                Response mo551c = chain.proceed(chain.request());
//                if (m10456k0(App.f283b)) {
//                    if (mo551c != null) {
//                        Response.Builder c5083a = new Response.Builder().cacheResponse(mo551c);
//                        c5083a.message("Pragma");
//                        c5083a.message(m4028a);
//                        c5083a.addHeader(m4028a, "public,max-age=" + 20);
//                        return c5083a.build();
//                    }
//                    throw null;
//                } else if (mo551c != null) {
//                    Response.Builder c5083a2 = new Response.Builder().cacheResponse(mo551c);
//                    c5083a2.message("Pragma");
//                    c5083a2.message(m4028a);
//                    c5083a2.addHeader(m4028a, "public,only-if-cached,max-stale=" + 2419200);
//                    return c5083a2.build();
//                } else {
//                    throw null;
//                }
//            }
//        });



        c5063a.callTimeout(15L, TimeUnit.SECONDS);
        c5063a.cache(c5067d).addInterceptor(cacheInterceptor);


        c5063a.proxy(Proxy.NO_PROXY)  ;
        OkHttpClient okHttpClient = c5063a.build();
//        Retrofit.Builder c5388b = new Retrofit.Builder();
//
//        c5388b.baseUrl("https://www.baidu.com");
//        c5388b.addConverterFactory(GsonConverterFactory.create());



        Retrofit.Builder mRetrofit = new Retrofit.Builder()
                .baseUrl("https://www.baidu.com")
                //设置Json转换器
                .addConverterFactory(GsonConverterFactory.create())
                //RxJava适配器
                .addCallAdapterFactory(RxJavaCallAdapterFactory.create())
                .client(okHttpClient)
                ;


//        c5388b.f18589d.add((Converter.AbstractC5394a) Objects.requireNonNull(GsonConverterFactory.m146c(), "factory == null"));
//        c5388b.m176a(StringFog.m4028a("XxYXFBhJFhYEBENfGgsKD0JMAAsG"));
//        c5388b.m174c(okHttpClient);
//        c5388b.f18590e.add((CallAdapter.AbstractC5380a) Objects.requireNonNull(RxJavaCallAdapterFactory.m148b(), "factory == null"));
//        this.f10612a =  c5388b.baseUrl("https://ahuab.s3.ap-northeast-3").build().create(ApiService.class);
        this.f10612a =  mRetrofit.build().create(ApiService.class);
    }


    public static synchronized ApiService m3766a() {
        ApiService interfaceC3935a;
        synchronized (NetHelper.class) {
            if (f10611b == null) {
                f10611b = new NetHelper();
            }
            interfaceC3935a = f10611b.f10612a;
        }
        return interfaceC3935a;
    }

    public static boolean m10456k0(Context context) {
        if (context != null) {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService(Context.CONNECTIVITY_SERVICE);
            for (Network network : connectivityManager.getAllNetworks()) {
                if (connectivityManager.getNetworkInfo(network).getState() == NetworkInfo.State.CONNECTED) {
                    return true;
                }
            }
        }
        return false;
    }



    public static synchronized void m3888a() {
        synchronized (NetHelper.class) {
            f10611b = null;
        }
    }

    public static synchronized ApiService m3887b() {
        ApiService interfaceC3832b;
        synchronized (NetHelper.class) {
            if (f10611b == null) {
                f10611b = new NetHelper();
            }
            interfaceC3832b = f10611b.f10612a;
        }
        return interfaceC3832b;
    }

}
