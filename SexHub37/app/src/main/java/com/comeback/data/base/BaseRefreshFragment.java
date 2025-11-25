package com.comeback.data.base;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;


import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnLoadMoreListener;
import com.scwang.smartrefresh.layout.listener.OnRefreshListener;
import com.sexy.hub.R;

import butterknife.BindView;
import rx.Producer;
import rx.Subscriber;

public abstract class BaseRefreshFragment extends BaseFragment {

    /* renamed from: g */
    public int f314g = 0;

    /* renamed from: h */
    public BaseAbstractAdapter f315h;
    @BindView(R.id.rv_list)
    public RecyclerView mRvList;
    @BindView(R.id.refreshLayout)
    public SmartRefreshLayout refreshLayout;

    /* renamed from: com.comeback.data.base.BaseRefreshFragment$a */
    /* loaded from: classes.dex */
    public abstract class AbstractC0786a<T> extends Subscriber<T> {

        /* renamed from: e */
        public final BaseRefreshFragment f316e;

        public AbstractC0786a(BaseRefreshFragment baseRefreshFragment) {
            this.f316e = baseRefreshFragment;
        }






        @Override // p479n.Subscriber
        /* renamed from: d */
        public void onStart() {
            this.f316e.refreshLayout.finishRefresh(true);
            this.f316e.refreshLayout.finishLoadMore(true);
        }



        @Override // p479n.Subscriber
        /* renamed from: e */
        public void onError(Throwable th) {
            th.getMessage();

            this.f316e.refreshLayout.finishRefresh(false);
            this.f316e.refreshLayout.finishLoadMore(false);
        }
    }

    @Override // com.comeback.data.base.BaseFragment
    /* renamed from: b */
    public int mo8601b() {
        return R.layout.base_refresh_recycler;
    }

    @Override // com.comeback.data.base.BaseFragment
    /* renamed from: e */
    public void mo8600e() {
        this.refreshLayout.closeHeaderOrFooter();
    }

    @Override // com.comeback.data.base.BaseFragment
    /* renamed from: f */
    public void mo8593f() {
        this.refreshLayout.setOnRefreshListener(new OnRefreshListener() {
            @Override
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                m9861j(refreshLayout);
            }
        });

//                = new OnRefreshListener() { // from class: g.e.a.f.d
//            @Override // p090g.p364k.p365a.p366a.p373l.OnRefreshListener
//            /* renamed from: c */
//            public final void onRefresh(RefreshLayout refreshLayout) {
//                m9861j(refreshLayout);
//            }
//        };
        this.refreshLayout.setOnLoadMoreListener(new OnLoadMoreListener() { // from class: g.e.a.f.e
            @Override // p090g.p364k.p365a.p366a.p373l.OnLoadMoreListener
            /* renamed from: b */
            public final void onLoadMore(RefreshLayout refreshLayout) {
                m9860k(refreshLayout);
            }
        });
        this.mRvList.setLayoutManager(mo8591i());
        BaseAbstractAdapter mo8592h = mo8592h();
        this.f315h = mo8592h;
        this.mRvList.setAdapter(mo8592h);
    }

    /* renamed from: h */
    public abstract BaseAbstractAdapter mo8592h();

    /* renamed from: i */
    public RecyclerView.LayoutManager mo8591i() {
        return new LinearLayoutManager(getContext());
    }

    /* renamed from: j */
    public /* synthetic */ void m9861j(RefreshLayout refreshLayout) {
        this.f314g = 0;
        this.f314g = 1;
        mo8590l(1);
    }

    /* renamed from: k */
    public /* synthetic */ void m9860k(RefreshLayout refreshLayout) {
        int i = this.f314g + 1;
        this.f314g = i;
        mo8590l(i);
    }

    /* renamed from: l */
    public abstract void mo8590l(int i);
}

