package com.comeback.data.ui.md.bean;

import com.comeback.data.ui.main.bean.BaseBean;

import java.util.List;

//import p090g.p135e.p136a.p137f.BaseBean;

/* renamed from: com.comeback.data.ui.md.bean.ChanelList */
/* loaded from: classes.dex */
public class ChanelList extends BaseBean {
    public int code;
    public List<DataEntity> data;
    public String msg;

    /* renamed from: com.comeback.data.ui.md.bean.ChanelList$DataEntity */
    /* loaded from: classes.dex */
    public class DataEntity {
        public String desc;

        /* renamed from: id */
        public int f3049id;
        public String image;
        public String name;
        public final ChanelList this$0;
        public int total;
        public String url;

        public DataEntity(ChanelList chanelList) {
            this.this$0 = chanelList;
        }

        public String getDesc() {
            return this.desc;
        }

        public int getId() {
            return this.f3049id;
        }

        public String getImage() {
            return this.image;
        }

        public String getName() {
            return this.name;
        }

        public int getTotal() {
            return this.total;
        }

        public String getUrl() {
            return this.url;
        }

        public void setDesc(String str) {
            this.desc = str;
        }

        public void setId(int i) {
            this.f3049id = i;
        }

        public void setImage(String str) {
            this.image = str;
        }

        public void setName(String str) {
            this.name = str;
        }

        public void setTotal(int i) {
            this.total = i;
        }

        public void setUrl(String str) {
            this.url = str;
        }
    }

    public int getCode() {
        return this.code;
    }

    public List<DataEntity> getData() {
        return this.data;
    }

    public String getMsg() {
        return this.msg;
    }

    public void setCode(int i) {
        this.code = i;
    }

    public void setData(List<DataEntity> list) {
        this.data = list;
    }

    public void setMsg(String str) {
        this.msg = str;
    }
}
