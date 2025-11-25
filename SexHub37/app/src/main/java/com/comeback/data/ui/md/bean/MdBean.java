package com.comeback.data.ui.md.bean;

//import p090g.p095b.p096a.p097a.outline;
//import p090g.p135e.p136a.p137f.BaseBean;
//import p090g.p135e.p136a.p146j.p171e0.p172b.MdUtils;
//import p090g.p135e.p136a.p277k.EncryptUtils;
//import p090g.p135e.p136a.p277k.LogUtils;

import com.comeback.data.ui.main.bean.BaseBean;
import com.comeback.data.ui.md.Util.MdUtils;
import com.comeback.data.util.EncryptUtils;

/* renamed from: com.comeback.data.ui.md.bean.MdBean */
/* loaded from: classes.dex */
public class MdBean extends BaseBean {
    public String data;
    public String suffix;

    public String getData() {
        return this.data;
    }

    public String getDecryptData() {
        String str = new String(EncryptUtils.m3531b(this.data.getBytes(), MdUtils.f10412a.getBytes(), MdUtils.f10414c, m4435n(new StringBuilder(), MdUtils.f10413b, this.suffix).getBytes()));
//        LogUtils.m3527a();
        return str;
    }

    public static String m4435n(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append(str2);
        return sb.toString();
    }

    public String getSuffix() {
        return this.suffix;
    }

    public void setData(String str) {
        this.data = str;
    }

    public void setSuffix(String str) {
        this.suffix = str;
    }
}
