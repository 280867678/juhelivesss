package com.comeback.data.ui.md.Util;

import android.util.Base64;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Map;
import java.util.TreeMap;

public class MdUtils {

    /* renamed from: a */
    public static String f10412a = "Vq234zBeSdGgYXzVTEfnnjjdmaTkk7A4";

    /* renamed from: b */
    public static String f10413b = "-p9B[~PnPs";

    /* renamed from: c */
    public static String f10414c = "AES/CBC/PKCS7Padding";

    /* renamed from: a */
    public static Map<String, String> m3890a(TreeMap<String, String> treeMap) {
        treeMap.put("timestamp", String.valueOf(System.currentTimeMillis()));
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> entry : treeMap.entrySet()) {
            sb.append("&");
            sb.append(entry.getKey());
            sb.append("=");
            sb.append((Object) entry.getValue());
        }
        String m4028a = "encode_sign";
        treeMap.put(m4028a, m10498U0(sb.toString().substring(1) + "&m}q%ea6:LDcmS?aK)CeF287bPvd99@E,9Up^"));
        return treeMap;
    }


    public static String m10498U0(String str) {
        try {
            String bigInteger = new BigInteger(1, MessageDigest.getInstance("md5").digest(str.getBytes())).toString(16);
            for (int i = 0; i < 32 - bigInteger.length(); i++) {
                bigInteger = "0" + bigInteger;
            }
            return bigInteger;
        } catch (NoSuchAlgorithmException unused) {
            throw new RuntimeException("没有这个md5算法！");
        }
    }
    /* renamed from: b */
    public static InputStream m3889b(InputStream inputStream) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                int read = inputStream.read(bArr, 0, 1024);
                if (read <= 0) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, read);
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            if (byteArray != null) {
                return new ByteArrayInputStream(Base64.decode(new String(byteArray).substring(22), 0));
            }
            return new ByteArrayInputStream(byteArray);
        } catch (Exception e) {
            e.printStackTrace();
            return inputStream;
        }
    }
}

