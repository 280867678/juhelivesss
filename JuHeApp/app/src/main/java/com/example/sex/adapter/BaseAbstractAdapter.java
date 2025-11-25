package com.example.sex.adapter;



import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

import butterknife.ButterKnife;

public abstract class BaseAbstractAdapter<T> extends RecyclerView.Adapter<BaseViewHolder<T>> {

    /* renamed from: a */
    public final Context f261a;

    /* renamed from: b */
    public List<T> f262b = new ArrayList();

    /* renamed from: c */
    public final LayoutInflater f263c;

    public BaseAbstractAdapter(Context context) {
        getClass().getSimpleName();
        this.f261a = context;
        this.f263c = LayoutInflater.from(context);
    }

    /* renamed from: a */
    public void mo8750a(List<T> list) {
        mo8751b(list, this.f262b.size());
    }

    /* renamed from: b */
    public void mo8751b(List<T> list, int i) {
        if (i >= 0 && i <= this.f262b.size() && list != null && list.size() > 0) {
//            Log.e("BaseAbstractAdapter ","mo8751bmo8751bmo8751bmo8751bmo8751b");
            this.f262b.addAll(i, list);
            notifyItemRangeChanged(i, list.size());
        }
    }

    /* renamed from: c */
    public void mo8752c() {
        int size = this.f262b.size();
        if (size > 0) {
            this.f262b.clear();
            notifyItemRangeRemoved(0, size);
        }
    }

    /* renamed from: d */
    public T mo8753d(int i) {
        if (i < 0 || i >= this.f262b.size()) {
            return null;
        }
        return this.f262b.get(i);
    }

    /* renamed from: e */
    public void onBindViewHolder(@NonNull BaseViewHolder<T> baseViewHolder, int i) {
        baseViewHolder.mo8798a(mo8753d(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<T> list = this.f262b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }



}

