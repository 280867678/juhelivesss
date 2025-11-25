package com.comeback.data.util;

import android.util.Base64;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public class EncryptUtils {
    /* renamed from: a */
    public static byte[] m3532a(byte[] bArr, byte[] bArr2, String str, byte[] bArr3) {
        return m3528e(bArr, bArr2, "AES", str, bArr3, false);
    }

    /* renamed from: b */
    public static byte[] m3531b(byte[] bArr, byte[] bArr2, String str, byte[] bArr3) {
        return m3532a(Base64.decode(bArr, 2), bArr2, str, bArr3);
    }

    /* renamed from: c */
    public static byte[] m3530c(byte[] bArr, byte[] bArr2, String str, byte[] bArr3) {
        return Base64.encode(m3528e(bArr, bArr2, "AES", str, bArr3, true), 2);
    }

    /* renamed from: d */
    public static int m3529d(char c) {
        if (c < '0' || c > '9') {
            if (c < 'A' || c > 'F') {
                throw new IllegalArgumentException();
            }
            return (c - 'A') + 10;
        }
        return c - '0';
    }

    /* renamed from: e */
    public static byte[] m3528e(byte[] bArr, byte[] bArr2, String str, String str2, byte[] bArr3, boolean z) {
        SecretKey secretKeySpec;
        if (bArr != null && bArr.length != 0 && bArr2 != null && bArr2.length != 0) {
            try {
                if ("DES".equals(str)) {
                    secretKeySpec = SecretKeyFactory.getInstance(str).generateSecret(new DESKeySpec(bArr2));
                } else {
                    secretKeySpec = new SecretKeySpec(bArr2, str);
                }
                Cipher cipher = Cipher.getInstance(str2);
                int i = 1;
                if (bArr3 != null && bArr3.length != 0) {
                    IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr3);
                    if (!z) {
                        i = 2;
                    }
                    cipher.init(i, secretKeySpec, ivParameterSpec);
                    return cipher.doFinal(bArr);
                }
                i = 2;
                cipher.init(i, secretKeySpec);
                return cipher.doFinal(bArr);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return null;
    }
}

