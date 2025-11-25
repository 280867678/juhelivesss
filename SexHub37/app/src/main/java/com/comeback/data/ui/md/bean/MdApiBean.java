package com.comeback.data.ui.md.bean;

//import p090g.p135e.p136a.p137f.BaseBean;

import com.comeback.data.ui.main.bean.BaseBean;

/* renamed from: com.comeback.data.ui.md.bean.MdApiBean */
/* loaded from: classes.dex */
public class MdApiBean extends BaseBean {
    public int code;
    public DataEntity data;
    public String msg;

    /* renamed from: com.comeback.data.ui.md.bean.MdApiBean$DataEntity */
    /* loaded from: classes.dex */
    public class DataEntity {
        public String file_name;
        public final MdApiBean this$0;

        public DataEntity(MdApiBean mdApiBean) {
            this.this$0 = mdApiBean;
        }

        public String getFile_name() {
            return this.file_name;
        }

        public void setFile_name(String str) {
            this.file_name = str;
        }
    }

    public int getCode() {
        return this.code;
    }

    public DataEntity getData() {
        return this.data;
    }

    public String getMsg() {
        return this.msg;
    }

    public void setCode(int i) {
        this.code = i;
    }

    public void setData(DataEntity dataEntity) {
        this.data = dataEntity;
    }

    public void setMsg(String str) {
        this.msg = str;
    }
}
