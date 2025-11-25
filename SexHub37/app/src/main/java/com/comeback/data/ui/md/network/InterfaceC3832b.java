package com.comeback.data.ui.md.network;

import com.comeback.data.ui.md.bean.ChanelList;
import com.comeback.data.ui.md.bean.SearchBean;
import com.comeback.data.ui.md.bean.VideoList2;

import java.util.Map;

import retrofit2.http.FieldMap;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;
import rx.Observable;

public interface InterfaceC3832b {
    @FormUrlEncoded
    @POST("/video/list")
        /* renamed from: a */
    Observable<SearchBean> m3893a(@FieldMap Map<String, String> map);

    @FormUrlEncoded
    @POST("/video/channel")
        /* renamed from: c */
    Observable<ChanelList> m3892c(@FieldMap Map<String, String> map);

    @FormUrlEncoded
    @POST("/video/listcache")
        /* renamed from: d */
    Observable<VideoList2> m3891d(@FieldMap Map<String, String> map);
}
