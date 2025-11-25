package com.comeback.data.ui.md.fragment;

import android.os.Bundle;
import android.text.TextUtils;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.comeback.data.base.BaseAbstractAdapter;
import com.comeback.data.base.BaseRefreshFragment;

import com.comeback.data.ui.md.Util.MdUtils;
import com.comeback.data.ui.md.adapter.VideoAdapter;
import com.comeback.data.ui.md.bean.VideoList2;
import com.comeback.data.ui.md.network.C3833e;
import com.comeback.data.ui.md.network.InterfaceC3832b;

import java.util.TreeMap;

public class HomeTypeFragment extends BaseRefreshFragment {

    /* renamed from: i */
    public String f3053i;

    /* renamed from: com.comeback.data.ui.md.fragment.HomeTypeFragment$a */
    /* loaded from: classes.dex */
    public class C1547a extends BaseRefreshFragment.AbstractC0786a<VideoList2> {

        /* renamed from: f */
        public final int f3054f;

        /* renamed from: g */
        public final HomeTypeFragment f3055g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1547a(HomeTypeFragment homeTypeFragment, int i) {
            super(homeTypeFragment);
            this.f3055g = homeTypeFragment;
            this.f3054f = i;
        }

        @Override // p479n.Subscriber
        /* renamed from: f */
        public void onNext(VideoList2 videoList2) {

            if (this.f3054f == 1) {
                this.f3055g.f315h.mo9867c();
            }
            this.f3055g.f315h.mo8706a(videoList2.getData().getData());
        }


        @Override
        public void onCompleted() {

        }


    }

    /* renamed from: o */
    public static HomeTypeFragment m8976o(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("channel", str);
        HomeTypeFragment homeTypeFragment = new HomeTypeFragment();
        homeTypeFragment.setArguments(bundle);
        return homeTypeFragment;
    }

    @Override // com.comeback.data.base.BaseFragment
    /* renamed from: a */
    public void mo8594a() {
        this.f3053i = getArguments().getString("channel");
    }

    @Override // com.comeback.data.base.BaseRefreshFragment
    /* renamed from: h */
    public BaseAbstractAdapter mo8592h() {
        return new VideoAdapter(getContext());
    }

    @Override // com.comeback.data.base.BaseRefreshFragment
    /* renamed from: i */
    public RecyclerView.LayoutManager mo8591i() {
        return new GridLayoutManager(getContext(), 2);
    }

    @Override // com.comeback.data.base.BaseRefreshFragment
    /* renamed from: l */
    public void mo8590l(int i) {
        TreeMap treeMap = new TreeMap();
        treeMap.put("page", String.valueOf(i));
        if (!TextUtils.isEmpty(this.f3053i)) {
            treeMap.put("channel", this.f3053i);
        }
        treeMap.put(m4439j("BlJT", treeMap, "list_row", "QxsTAQ=="), "2");
        InterfaceC3832b m3887b = C3833e.m3887b();
        MdUtils.m3890a(treeMap);
        m9869g(m3887b.m3891d(treeMap), new C1547a(this, i));
    }

    public static String m4439j(String str, TreeMap treeMap, String str2, String str3) {
        treeMap.put(str2, str);
        return str3;
    }
}

