package com.comeback.data.ui.hgl.bean;

import com.comeback.data.ui.main.bean.BaseBean;

import java.util.List;

//import p090g.p135e.p136a.p137f.BaseBean;

///* renamed from: com.comeback.data.ui.hgl.bean.RoomList */
/* loaded from: classes.dex */
public class RoomList extends BaseBean {
    public List<ZhuboBean> zhubo;

    /* renamed from: com.comeback.data.ui.hgl.bean.RoomList$ZhuboBean */
    /* loaded from: classes.dex */
    public static class ZhuboBean {
        public String address;
        public String img;
        public String title;

        public String getAddress() {
            return this.address;
        }

        public String getImg() {
            return this.img;
        }

        public String getTitle() {
            return this.title;
        }

        public void setAddress(String str) {
            this.address = str;
        }

        public void setImg(String str) {
            this.img = str;
        }

        public void setTitle(String str) {
            this.title = str;
        }
    }

    public List<ZhuboBean> getZhubo() {
        return this.zhubo;
    }

    public void setZhubo(List<ZhuboBean> list) {
        this.zhubo = list;
    }
}
