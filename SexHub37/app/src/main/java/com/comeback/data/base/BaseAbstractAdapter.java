package com.comeback.data.base;

import android.content.Context;
import android.view.LayoutInflater;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public abstract class BaseAbstractAdapter<T> extends RecyclerView.Adapter<BaseViewHolder<T>> {

    /* renamed from: a */
    public final Context f296a;

    /* renamed from: b */
    public List<T> f297b;

    /* renamed from: c */
    public final LayoutInflater f298c;

    public BaseAbstractAdapter(Context context) {
        getClass().getSimpleName();
        this.f297b = new ArrayList();
        this.f296a = context;
        this.f298c = LayoutInflater.from(context);
    }

    /* renamed from: a */
    public void mo8706a(List<T> list) {
        mo9868b(list, this.f297b.size());
    }

    /* renamed from: b */
    public void mo9868b(List<T> list, int i) {
        if (i < 0 || i > this.f297b.size() || list == null || list.size() <= 0) {
            return;
        }
        this.f297b.addAll(i, list);
        notifyItemRangeChanged(i, list.size());
    }

    /* renamed from: c */
    public void mo9867c() {
        int size = this.f297b.size();
        if (size > 0) {
            this.f297b.clear();
            notifyItemRangeRemoved(0, size);
        }
    }

    /* renamed from: d */
    public T mo9866d(int i) {
        if (i < 0 || i >= this.f297b.size()) {
            return null;
        }
        return this.f297b.get(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: e */
    public void onBindViewHolder(@NonNull BaseViewHolder<T> baseViewHolder, int i) {
        baseViewHolder.mo8609a(mo9866d(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<T> list = this.f297b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }
}
