package com.example.sex.ui.madou.bean;

import android.util.Base64;

import com.example.sex.bean.BaseBean;
import com.example.sex.ui.madou.EncryptUtils;
import com.example.sex.util.StringFog;

//import p035f.p040b.p041a.p042a.outline;
//import p035f.p080e.p081a.p082f.BaseBean;
//import p035f.p080e.p081a.p091j.p116e0.p118d.MdUtils;
//import p035f.p080e.p081a.p214k.EncryptUtils;
//import p035f.p080e.p081a.p214k.LogUtils;

/* renamed from: com.comeback.data.ui.md.bean.MdBean */
public class MdBean extends BaseBean {
    public String data;
    public String suffix;

    public String getData() {
        return this.data;
    }

    public String getDecryptData() {
        String str = this.data;
        String l = m7313l(new StringBuilder(), StringFog.m8199a("GhJaJjANaV0jFQ=="), this.suffix);
        byte[] bytes = str.getBytes();
        String str2 = new String(EncryptUtils.m9062a(Base64.decode(bytes, 2), StringFog.m8199a("YRNRV18Je1YgAnMAITIZPWMnBQoFGVNXHgdgDBNdIl8=").getBytes(), StringFog.m8199a("dicwSygxehwjLXc0TzoCD1MLDQM="), l.getBytes()));
//        LogUtils.m9067a();
        return str2;
    }

    public static String m7313l(StringBuilder sb, String str, String str2) {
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
