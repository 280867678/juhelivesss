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
import rx.Subscriber;

public abstract class BaseRefreshActivity extends BaseActivity {

    /* renamed from: b */
    public int f310b = 1;

    /* renamed from: c */
    public BaseAbstractAdapter f311c;
    @BindView(R.id.rv_list)
    public RecyclerView mRvList;
    @BindView(R.id.refreshLayout)
    public SmartRefreshLayout refreshLayout;

    /* renamed from: com.comeback.data.base.BaseRefreshActivity$a */
    /* loaded from: classes.dex */
    public abstract class AbstractC0785a<T> extends Subscriber<T> {

        /* renamed from: e */
        public final BaseRefreshActivity f312e;

        public AbstractC0785a(BaseRefreshActivity baseRefreshActivity) {
            this.f312e = baseRefreshActivity;
        }

        @Override // p479n.Subscriber
        /* renamed from: d */
        public void onStart() {
            this.f312e.refreshLayout.finishLoadMore(true);
            this.f312e.refreshLayout.finishRefresh(true);
        }

        @Override // p479n.Subscriber
        /* renamed from: e */
        public void onError(Throwable th) {
            th.getMessage();

            this.f312e.refreshLayout.finishLoadMore(false);
            this.f312e.refreshLayout.finishRefresh(false);
        }
    }

    @Override // com.comeback.data.base.BaseActivity
    /* renamed from: d */
    public int mo8637d() {
        return R.layout.base_refresh_recycler;
    }

    @Override // com.comeback.data.base.BaseActivity
    /* renamed from: e */
    public void mo8636e() {
//        this.refreshLayout.f6997e0 = new OnRefreshListener() { // from class: g.e.a.f.c
//            @Override // p090g.p364k.p365a.p366a.p373l.OnRefreshListener
//            /* renamed from: c */
//            public final void mo1713c(RefreshLayout refreshLayout) {
//                BaseRefreshActivity.this.m9864n(refreshLayout);
//            }
//        };
        this.refreshLayout.setOnRefreshListener(new OnRefreshListener() {
            @Override
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                m9864n(refreshLayout);
            }
        });

        this.refreshLayout.setOnLoadMoreListener(new OnLoadMoreListener() { // from class: g.e.a.f.b
            @Override // p090g.p364k.p365a.p366a.p373l.OnLoadMoreListener
            /* renamed from: b */
            public final void onLoadMore(RefreshLayout refreshLayout) {
                m9863o(refreshLayout);
            }
        });
        this.mRvList.setLayoutManager(mo8653m());
        BaseAbstractAdapter mo8654l = mo8654l();
        this.f311c = mo8654l;
        this.mRvList.setAdapter(mo8654l);
        this.refreshLayout.autoRefresh();
    }

    /* renamed from: l */
    public abstract BaseAbstractAdapter mo8654l();

    /* renamed from: m */
    public RecyclerView.LayoutManager mo8653m() {
        return new LinearLayoutManager(this);
    }

    /* renamed from: n */
    public /* synthetic */ void m9864n(RefreshLayout refreshLayout) {
        this.f310b = 0;
        this.f310b = 1;
        mo8642p(1);
    }

    /* renamed from: o */
    public /* synthetic */ void m9863o(RefreshLayout refreshLayout) {
        int i = this.f310b + 1;
        this.f310b = i;
        mo8642p(i);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
//        C3965d.m3727c(this);
    }

    /* renamed from: p */
    public abstract void mo8642p(int i);

    /* renamed from: q */
//    public void m9862q(boolean z) {
//        SmartRefreshLayout smartRefreshLayout = this.refreshLayout;
//        smartRefreshLayout.f6954A = z;
//        smartRefreshLayout.f6991b0 = true;
//        smartRefreshLayout.f6956B = z;
//    }
}

