package com.example.juhelive.Bean;

import java.io.Serializable;

public class PingTaiBean implements Serializable {
    private String address;
    private String xinimg;
    private String Number;
    private String title;

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getXinimg() {
        return xinimg;
    }

    public void setXinimg(String xinimg) {
        this.xinimg = xinimg;
    }

    public String getNumber() {
        return Number;
    }

    public void setNumber(String number) {
        Number = number;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}
