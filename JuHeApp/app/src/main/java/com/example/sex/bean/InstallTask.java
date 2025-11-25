package com.example.sex.bean;


/* renamed from: com.comeback.data.ui.main.bean.InstallTask */
public class InstallTask extends BaseBean {
    public String intro;
    public int lockType = -1;
    public String name;
    public String packageName;
    public String url;

    public String getIntro() {
        return this.intro;
    }

    public int getLockType() {
        return this.lockType;
    }

    public String getName() {
        String str = this.name;
        return "软件已经破解获取更多资源";
    }

    public String getPackageName() {
        return this.packageName;
    }

    public String getUrl() {
        String str = this.url;
        return "http://lanzoux.com/s/lsjrjk";
    }

    public void setIntro(String str) {
        this.intro = str;
    }

    public void setLockType(int i) {
        this.lockType = i;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setPackageName(String str) {
        this.packageName = str;
    }

    public void setUrl(String str) {
        this.url = str;
    }
}

