package com.comeback.data.network;

import java.util.Map;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;
import retrofit2.http.QueryMap;
import retrofit2.http.Url;
import rx.Observable;

import com.comeback.data.ui.hgl.bean.ChannelList;
import com.comeback.data.ui.hgl.bean.ListBean;
import com.comeback.data.ui.hgl.bean.RoomList;
import com.comeback.data.ui.live.bean.LiveChannel;
import com.comeback.data.ui.live.bean.LiveRoomList;


public interface ApiService {
    @GET("http://api.vipmisss.com:81/xcdsw/{name}")
        /* renamed from: a */
    Observable<RoomList> m3777a(@Path("name") String str);

    @GET
        /* renamed from: b */
    Call<ResponseBody> m3776b(@Url String str, @Query("Cookie") String str2, @Query("user-agent") String str3);

    @GET
        /* renamed from: c */
    Call<ResponseBody> m3775c(@Url String str);

    @GET
        /* renamed from: d */
    Call<ResponseBody> m3774d(@Url String str, @Query("code") int i);

    @GET("http://l.lzpeng.com/api/public/?service=Home.getHot")
        /* renamed from: e */
    Observable<ListBean> m3773e();

    @FormUrlEncoded
    @POST("http://xiuxiuba.vip:82/mobile/live/index")
        /* renamed from: f */
    Observable<LiveChannel> m3772f(@Field("id") String str);

    @FormUrlEncoded
    @POST("http://xiuxiuba.vip:82/mobile/live/anchors")
        /* renamed from: g */
    Observable<LiveRoomList> m3771g(@Query("token") String str, @Field("id") String str2, @Field("name") String str3);

    @GET
        /* renamed from: h */
    Call<ResponseBody> m3770h(@Url String str, @Query("Cookie") String str2);

    @GET("http://api.maiyoux.com:81/mf/json.txt")
        /* renamed from: i */
    Observable<ChannelList> m3769i();

    @GET("http://api.maiyoux.com:81/mf/{name}")
        /* renamed from: j */
    Observable<RoomList> m3768j(@Path("name") String str);

    @GET("http://api.vipmisss.com:81/xcdsw/json.txt")
        /* renamed from: k */
    Observable<ChannelList> m3767k();
}
