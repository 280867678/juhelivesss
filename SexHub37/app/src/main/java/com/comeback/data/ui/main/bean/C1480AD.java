package com.comeback.data.ui.main.bean;

import android.os.Parcel;
import android.os.Parcelable;



/* renamed from: com.comeback.data.ui.main.bean.AD */
/* loaded from: classes.dex */
public class C1480AD extends BaseBean implements Parcelable, BannerInterface {
    public static final Creator<C1480AD> CREATOR = new C1481a();
    public String image;
    public String name;
    public String targetUrl;

    /* renamed from: com.comeback.data.ui.main.bean.AD$a */
    /* loaded from: classes.dex */
    public static final class C1481a implements Creator<C1480AD> {
        @Override // android.os.Parcelable.Creator
        public C1480AD createFromParcel(Parcel parcel) {
            return new C1480AD(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        public C1480AD[] newArray(int i) {
            return new C1480AD[i];
        }
    }

    public C1480AD() {
    }

    public C1480AD(Parcel parcel) {
        this.targetUrl = parcel.readString();
        this.image = parcel.readString();
        this.name = parcel.readString();
    }

    public /* synthetic */ C1480AD(Parcel parcel, C1481a c1481a) {
        this(parcel);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // p090g.p135e.p136a.p138g.BannerInterface
    public String getCover() {
        return this.image;
    }

    @Override // p090g.p135e.p136a.p138g.BannerInterface
    public String getId() {
        return this.targetUrl;
    }

    public String getImage() {
        return this.image;
    }

    public String getName() {
        return this.name;
    }

    public String getTargetUrl() {
        return this.targetUrl;
    }

    @Override // p090g.p135e.p136a.p138g.BannerInterface
    public String getTitle() {
        return this.name;
    }

    public void setImage(String str) {
        this.image = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setTargetUrl(String str) {
        this.targetUrl = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.targetUrl);
        parcel.writeString(this.image);
        parcel.writeString(this.name);
    }
}
