package com.comeback.data.ui.md.bean;

import com.comeback.data.ui.main.bean.BaseBean;

public class VideoList2 extends BaseBean {
    public int code;
    public VideoList data;
    public String msg;

    public int getCode() {
        return this.code;
    }

    public VideoList getData() {
        return this.data;
    }

    public String getMsg() {
        return this.msg;
    }

    public void setCode(int i) {
        this.code = i;
    }

    public void setData(VideoList videoList) {
        this.data = videoList;
    }

    public void setMsg(String str) {
        this.msg = str;
    }
}
