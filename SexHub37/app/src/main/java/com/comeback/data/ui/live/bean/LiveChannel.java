package com.comeback.data.ui.live.bean;

import com.comeback.data.ui.main.bean.BaseBean;

import java.util.List;

//import p090g.p135e.p136a.p137f.BaseBean;

/* renamed from: com.comeback.data.ui.live.bean.LiveChannel */
/* loaded from: classes.dex */
public class LiveChannel extends BaseBean {
    public DataBean data;

    /* renamed from: com.comeback.data.ui.live.bean.LiveChannel$DataBean */
    /* loaded from: classes.dex */
    public class DataBean {
        public List<ListBean> lists;
        public final LiveChannel this$0;

        /* renamed from: com.comeback.data.ui.live.bean.LiveChannel$DataBean$ListBean */
        /* loaded from: classes.dex */
        public class ListBean {
            public String img;
            public String name;
            public String number;
            public final DataBean this$1;
            public String title;

            public ListBean(DataBean dataBean) {
                this.this$1 = dataBean;
            }

            public String getImage() {
                return this.img;
            }

            public String getName() {
                return this.name;
            }

            public String getNumber() {
                return this.number;
            }

            public String getTitle() {
                return this.title;
            }

            public void setImage(String str) {
                this.img = str;
            }

            public void setName(String str) {
                this.name = str;
            }

            public void setNumber(String str) {
                this.number = str;
            }

            public void setTitle(String str) {
                this.title = str;
            }
        }

        public DataBean(LiveChannel liveChannel) {
            this.this$0 = liveChannel;
        }

        public List<ListBean> getLists() {
            return this.lists;
        }

        public void setLists(List<ListBean> list) {
            this.lists = list;
        }
    }

    public DataBean getData() {
        return this.data;
    }

    public void setData(DataBean dataBean) {
        this.data = dataBean;
    }
}
