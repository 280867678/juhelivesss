package com.comeback.data.widget.viewpager;

import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;

import androidx.viewpager.widget.PagerAdapter;

import com.bumptech.glide.Glide;
import com.comeback.data.App;
import com.comeback.data.ui.main.bean.BannerInterface;
import com.sexy.hub.R;

//import p017c.p018a.p019a.p021b.p022g.PlaybackStateCompatApi21;
//import p090g.p135e.p136a.p138g.BannerInterface;
//import p090g.p135e.p136a.p279m.p280b.C4140a;

/* loaded from: classes.dex */
public abstract class RecyclingPagerAdapter extends PagerAdapter {

    /* renamed from: a */
    public final RecycleBin f4244a;

    public RecyclingPagerAdapter() {
        RecycleBin c4140a = new RecycleBin();
        this.f4244a = c4140a;
        SparseArray<View>[] sparseArrayArr = new SparseArray[1];
        for (int i = 0; i < 1; i++) {
            sparseArrayArr[i] = new SparseArray<>();
        }
        c4140a.viewTypeCount = 1;
        c4140a.currentScrapViews = sparseArrayArr[0];
        c4140a.scrapViews = sparseArrayArr;
    }

    /* renamed from: a */
    public int m8584a() {
        return 0;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        View view = (View) obj;
        viewGroup.removeView(view);
        int m8584a = m8584a();
        if (m8584a != -1) {
            RecycleBin c4140a = this.f4244a;
            if (c4140a.viewTypeCount == 1) {
                c4140a.currentScrapViews.put(i, view);
            } else {
                c4140a.scrapViews[m8584a].put(i, view);
            }
            view.setAccessibilityDelegate(null);
        }
    }

    @Override
    public final Object instantiateItem(ViewGroup viewGroup, int i) {
        int viewType = getItemViewType(i);
        View view = null;
        if (viewType != AdapterView.ITEM_VIEW_TYPE_IGNORE) {
            view = f4244a.getScrapView(i, viewType);
        }
//        view = getView(i, view, viewGroup);

        AdPagerAdapter.SpikePagerItemViewHolder holder;
        AdPagerAdapter adPagerAdapter = (AdPagerAdapter) this;
        if (view != null) {
            holder = (AdPagerAdapter.SpikePagerItemViewHolder) view.getTag();

        } else {
            view = adPagerAdapter.f4236d.inflate(R.layout.item_spike_view, viewGroup, false);
            ;
            holder = new AdPagerAdapter.SpikePagerItemViewHolder(view, adPagerAdapter);
            view.setTag(holder);
        }

        if (adPagerAdapter.f4234b) {
            i %= adPagerAdapter.m8586b();
        }
        if (adPagerAdapter.f4234b) {
            i %= adPagerAdapter.m8586b();
        }
        holder.f4230b = (BannerInterface) (i >= 0 ? i >= adPagerAdapter.f4235c.size() ? null : adPagerAdapter.f4235c.get(i) : null);
//            spikePagerItemViewHolder.f4230b = bannerInterface;


        Glide.with(App.f283b).load(holder.f4230b.getCover()).into(holder.mIvImg);

        viewGroup.addView(view);
        return view;
    }
    /* JADX WARN: Removed duplicated region for block: B:12:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001a  */
//    @Override // androidx.viewpager.widget.PagerAdapter
//    /*
//        Code decompiled incorrectly, please refer to instructions dump.
//    */
//    public final Object instantiateItem(ViewGroup viewGroup, int i) {
//
//        View view =null;
//        AdPagerAdapter adPagerAdapter = null;
//        AdPagerAdapter.SpikePagerItemViewHolder spikePagerItemViewHolder = null;
//        int m8584a = m8584a();
//        if (m8584a != -1) {
//
//            if (f4244a.viewTypeCount == 1) {
//                view = RecycleBin.retrieveFromScrap(f4244a.currentScrapViews, i);
//            } else if (m8584a >= 0) {
//                SparseArray<View>[] sparseArrayArr = f4244a.scrapViews;
//                if (m8584a < sparseArrayArr.length) {
//                    view = RecycleBin.retrieveFromScrap(sparseArrayArr[m8584a], i);
//                }
//            }
//            adPagerAdapter = (AdPagerAdapter) this;
//            if (view == null) {
////                spikePagerItemViewHolder = (AdPagerAdapter.SpikePagerItemViewHolder) view.getTag();
//                view = adPagerAdapter.f4236d.inflate(R.layout.item_spike_view, viewGroup, false);
//                AdPagerAdapter.SpikePagerItemViewHolder spikePagerItemViewHolder2 = new AdPagerAdapter.SpikePagerItemViewHolder(view, adPagerAdapter);
//                view.setTag(spikePagerItemViewHolder2);
//                spikePagerItemViewHolder = spikePagerItemViewHolder2;
//
//
//            } else {
////                view = adPagerAdapter.f4236d.inflate(R.layout.item_spike_view, viewGroup, false);
////                AdPagerAdapter.SpikePagerItemViewHolder spikePagerItemViewHolder2 = new AdPagerAdapter.SpikePagerItemViewHolder(view, adPagerAdapter);
////                view.setTag(spikePagerItemViewHolder2);
////                spikePagerItemViewHolder = spikePagerItemViewHolder2;
//
//
//                spikePagerItemViewHolder = (AdPagerAdapter.SpikePagerItemViewHolder) view.getTag();
//            }
//            if (adPagerAdapter.f4234b) {
//                i %= adPagerAdapter.m8586b();
//            }
//            if (adPagerAdapter.f4234b) {
//                i %= adPagerAdapter.m8586b();
//            }
//
//            Log.e("adPagerAdapter.f4234b::", String.valueOf(adPagerAdapter.f4234b));
//            Log.e("adPagerAdapter.m8586b()::", String.valueOf(adPagerAdapter.m8586b()));
//            Log.e("i::", String.valueOf(i));
//            Log.e("i %= adPagerAdapter.m8586b()::", String.valueOf(i %= adPagerAdapter.m8586b()));
//            Log.e("adPagerAdapter.f4235c.size()::", String.valueOf(adPagerAdapter.f4235c.size()));
//            BannerInterface bannerInterface = null;//(BannerInterface) (i < 0 ? i >= adPagerAdapter.f4235c.size() ? null : adPagerAdapter.f4235c.get(i) : null);
//            spikePagerItemViewHolder.f4230b = bannerInterface;
//
//            if(i >= 0){
//                if(i < adPagerAdapter.f4235c.size()){
//                    bannerInterface = adPagerAdapter.f4235c.get(i);
//                    //            PlaybackStateCompatApi21.m10429t0(bannerInterface.getCover(), spikePagerItemViewHolder.mIvImg);
//                    Log.e("bannerInterface.getCover():::",bannerInterface.getCover());
//            Glide.with(App.f283b).load(bannerInterface.getCover()).into(spikePagerItemViewHolder.mIvImg);
//                }
//            }
//
//
//            viewGroup.addView(view);
//            return view;
//        }
//        BannerInterface bannerInterface2 = null;//(BannerInterface) (i < 0 ? i >= adPagerAdapter.f4235c.size() ? null : adPagerAdapter.f4235c.get(i) : null);
//
////        PlaybackStateCompatApi21.m10429t0(bannerInterface2.getCover(), spikePagerItemViewHolder.mIvImg);
////        m10432s0(App.f283b, str, imageView, R.drawable.default_img_bg, null);
//
//        if(i < 0){
//            if(i < adPagerAdapter.f4235c.size()){
//                bannerInterface2 = adPagerAdapter.f4235c.get(i);
//                Glide.with(App.f283b).load(bannerInterface2.getCover()).into(spikePagerItemViewHolder.mIvImg);
//            }
//        }
//
//
//        viewGroup.addView(view);
//
//
//
//
//
//
//
//
////        int viewType = getItemViewType(i);
////        View view = null;
////        if(viewType != AdapterView.ITEM_VIEW_TYPE_IGNORE) {
////            view = f4244a.getScrapView(i, viewType);
////        }
////        view = getView(i, view, viewGroup);
////        viewGroup.addView(view);
//
//
//        return view;
//    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final boolean isViewFromObject(View view, Object obj) {
        return view == obj;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void notifyDataSetChanged() {
        RecycleBin c4140a = this.f4244a;
        View[] viewArr = c4140a.activeViews;
        int[] iArr = c4140a.activeViewTypes;
        boolean z = c4140a.viewTypeCount > 1;
        SparseArray<View> sparseArray = c4140a.currentScrapViews;
        SparseArray<View> sparseArray2 = sparseArray;
        for (int length = viewArr.length - 1; length >= 0; length--) {
            View view = viewArr[length];
            if (view != null) {
                int i = iArr[length];
                viewArr[length] = null;
                iArr[length] = -1;
                if (i >= 0) {
                    if (z) {
                        sparseArray2 = c4140a.scrapViews[i];
                    }
                    sparseArray2.put(length, view);
                    view.setAccessibilityDelegate(null);
                }
            }
        }
        int length2 = c4140a.activeViews.length;
        int i2 = c4140a.viewTypeCount;
        SparseArray<View>[] sparseArrayArr = c4140a.scrapViews;
        for (int i3 = 0; i3 < i2; i3++) {
            SparseArray<View> sparseArray3 = sparseArrayArr[i3];
            int size = sparseArray3.size();
            int i4 = size - 1;
            int i5 = 0;
            while (i5 < size - length2) {
                sparseArray3.remove(sparseArray3.keyAt(i4));
                i5++;
                i4--;
            }
        }
        super.notifyDataSetChanged();
    }

    @SuppressWarnings("UnusedParameters") // Argument potentially used by subclasses.
    public int getItemViewType(int position) {
        return 0;
    }

//    public final View getView(int position, View convertView, ViewGroup parent) {
//        AdPagerAdapter.SpikePagerItemViewHolder spikePagerItemViewHolder;
//        int itemViewType = getItemViewType(position);
//        if(convertView == null) {
//            spikePagerItemViewHolder = (AdPagerAdapter.SpikePagerItemViewHolder) convertView.getTag();
////            spikePagerItemViewHolder.itemView.setTag(viewHolder);
//        } else {
//            convertView = this.f4236d.inflate(R.layout.item_spike_view, parent, false);
//            spikePagerItemViewHolder = new AdPagerAdapter.SpikePagerItemViewHolder(convertView, adPagerAdapter);
//        }
//        onBindViewHolder(viewHolder, position, itemViewType);
//        return spikePagerItemViewHolder.itemView;
//    }
}
