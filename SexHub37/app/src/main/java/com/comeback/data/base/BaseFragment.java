package com.comeback.data.base;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import butterknife.ButterKnife;
import butterknife.Unbinder;

import rx.Observable;
import rx.Subscriber;
import rx.android.schedulers.AndroidSchedulers;
import rx.schedulers.Schedulers;
import rx.subscriptions.CompositeSubscription;

public abstract class BaseFragment extends Fragment {

    /* renamed from: a */
    public CompositeSubscription f300a = new CompositeSubscription();

    /* renamed from: b */
    public boolean f301b;

    /* renamed from: c */
    public boolean f302c;

    /* renamed from: d */
    public boolean f303d;

    /* renamed from: e */
    public View f304e;

    /* renamed from: f */
    public Unbinder f305f;

    public BaseFragment() {
        getClass().getSimpleName();
        this.f301b = false;
        this.f302c = false;
        this.f303d = false;
    }

    /* renamed from: a */
    public void mo8594a() {
    }

    /* renamed from: b */
    public abstract int mo8601b();

    /* renamed from: c */
    public void mo8597c() {
    }

    /* renamed from: d */
    public void mo8918d() {
        if (this.f302c && this.f303d && !this.f301b) {
            this.f301b = true;
            mo8600e();
        }
    }

    /* renamed from: e */
    public abstract void mo8600e();

    /* renamed from: f */
    public abstract void mo8593f();

    /* renamed from: g */
    public void m9869g(Observable observable, Subscriber subscriber) {
        observable.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(subscriber);
        this.f300a.add(subscriber);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        mo8594a();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        if (this.f304e == null) {
            this.f304e = layoutInflater.inflate(mo8601b(), viewGroup, false);
        }
        this.f305f = ButterKnife.bind(this, this.f304e);
        return this.f304e;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        Unbinder unbinder = this.f305f;
        if (unbinder != null) {
            unbinder.unbind();
        }
        this.f300a.unsubscribe();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        mo8593f();
        this.f302c = true;
        mo8918d();
    }

    @Override // androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (getUserVisibleHint()) {
            this.f303d = true;
            mo8918d();
            return;
        }
        this.f303d = false;
        mo8597c();
    }
}

