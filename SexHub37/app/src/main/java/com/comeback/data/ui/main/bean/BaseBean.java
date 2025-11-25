package com.comeback.data.ui.main.bean;

import com.google.gson.Gson;

public class BaseBean {
    public String toJson() {
        return new Gson().toJson(this);
    }
}
