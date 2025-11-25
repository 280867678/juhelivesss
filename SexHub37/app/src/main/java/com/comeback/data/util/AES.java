package com.comeback.data.util;

import java.io.UnsupportedEncodingException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public class AES {


    public static String Decrypt(String str) {
        byte[] bArr;
        if(str.length() >= 2){
            String lowerCase = str.toLowerCase();
            int length = lowerCase.length() / 2;
            bArr = new byte[length];
            for (int i = 0; i < length; i++) {
                int i2 = i * 2;
                bArr[i] = (byte) (Integer.parseInt(lowerCase.substring(i2, i2 + 2), 16) & 255);
            }




            StringBuffer stringBufferkey = new StringBuffer(16);
            stringBufferkey.append("she9s1co3826dhs4");
            while (stringBufferkey.length() < 16) {
                stringBufferkey.append("0");
            }
            if (stringBufferkey.length() > 16) {
                stringBufferkey.setLength(16);
            }
            byte[] bArrkey;
            try {
                bArrkey = stringBufferkey.toString().getBytes("utf-8");
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
                bArrkey = null;
            }
            SecretKeySpec m10535C = new SecretKeySpec(bArrkey, "AES");;

            Cipher cipher = null;
            try {
                cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            } catch (NoSuchAlgorithmException e) {
                e.printStackTrace();
            } catch (NoSuchPaddingException e) {
                e.printStackTrace();
            }




            byte[] bArriv;
            StringBuffer stringBufferiv = new StringBuffer(16);
            stringBufferiv.append("83ks7v6ehs830kl2");
            while (stringBufferiv.length() < 16) {
                stringBufferiv.append("0");
            }
            if (stringBufferiv.length() > 16) {
                stringBufferiv.setLength(16);
            }
            try {
                bArriv = stringBufferiv.toString().getBytes("utf-8");
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
                bArriv = null;
            }
            IvParameterSpec iv= new IvParameterSpec(bArriv);


            try {
                cipher.init(2, m10535C, iv);
//                bArr2 = cipher.doFinal(bArr);
                return new String(cipher.doFinal(bArr), "UTF-8");
            } catch (InvalidAlgorithmParameterException e) {
                e.printStackTrace();
            } catch (InvalidKeyException e) {
                e.printStackTrace();
            } catch (BadPaddingException e) {
                e.printStackTrace();
            } catch (IllegalBlockSizeException e) {
                e.printStackTrace();
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }

        }
        return str;
    }
}
