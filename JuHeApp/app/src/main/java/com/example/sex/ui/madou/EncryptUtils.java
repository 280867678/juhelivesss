package com.example.sex.ui.madou;

import android.util.Base64;
import android.util.Log;

import com.example.sex.util.StringFog;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public class EncryptUtils {
    public static String m8900a(String str) {
//        Log.e("EncryptUtils m8900a ",StringFog.m8199a("BlAAAA4VXlIRBVACHg1SWQ=="));
//        Log.e("EncryptUtils m8900a0 ",StringFog.m8199a("dicwSy4wexwjLXc0TzoCD1MLDQM="));
        byte[] c = EncryptUtils.m9064c(str.getBytes(), StringFog.m8199a("BlAAAA4VXlIRBVACHg1SWQ==").getBytes(), "AES/CBC/PKCS7Padding", null);

        return c != null ? new String(c) : "";
    }
    //jiemi
    public static byte[] m9062a(byte[] bArr, byte[] bArr2, String str, byte[] bArr3) {
        return m9066e(bArr, bArr2, StringFog.m8199a("dicw"), str, bArr3, false);
    }

    public static byte[] m9064c(byte[] bArr, byte[] bArr2, String str, byte[] bArr3) {
//        Log.e("加密0000:", Base64.encodeToString(m9066e(bArr, bArr2, StringFog.m8199a("dicw"), str, bArr3, true),2));
        return Base64.encode(m9066e(bArr, bArr2, StringFog.m8199a("dicw"), str, bArr3, true), 2);
    }

    public static byte[] m9066e(byte[] bArr, byte[] bArr2, String str, String str2, byte[] bArr3, boolean z) {
        SecretKey secretKey;
        if (!(bArr == null || bArr.length == 0 || bArr2 == null || bArr2.length == 0)) {
            try {
                if (StringFog.m8199a("cycw").equals(str)) {
                    secretKey = SecretKeyFactory.getInstance(str).generateSecret(new DESKeySpec(bArr2));
                } else {
                    secretKey = new SecretKeySpec(bArr2, str);
                }
                Cipher instance = Cipher.getInstance(str2);
                int i = 1;
                if (bArr3 != null) {
                    if (bArr3.length != 0) {
                        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr3);
                        if (!z) {
                            i = 2;
                        }
                        instance.init(i, secretKey, ivParameterSpec);
                        return instance.doFinal(bArr);
                    }
                }
                if (!z) {
                    i = 2;
                }
                instance.init(i, secretKey);
                return instance.doFinal(bArr);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return null;
    }


}
