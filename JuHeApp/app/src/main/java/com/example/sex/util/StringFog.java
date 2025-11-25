package com.example.sex.util;

import android.content.Context;
import android.util.Base64;
import android.util.Log;
import android.widget.ImageView;

import com.example.sex.R;

import java.io.UnsupportedEncodingException;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public final class StringFog {

    public static String m105S(Context context) {
        String str;
        Exception e;
        try {
            str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            if (str != null) {
                try {
                    if (str.length() <= 0) {
                        return "";
                    }
                    return str;
                } catch (Exception e2) {
                    e = e2;
                    e.printStackTrace();
                    return str;
                }
            }
            return "";
        } catch (Exception e3) {
            e = e3;
            str = "";
            e.printStackTrace();
            return str;
        }
    }


    /* renamed from: a */
    public static String m8199a(String str) {
        try {
            byte[] E = Base64.decode(str,2);//m77E(str, 2);
            m9103a(E, "7bcdks93sf4gxjck");
            return new String(E, "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            byte[] E2 = Base64.decode(str, 2);
            m9103a(E2, "7bcdks93sf4gxjck");
            return new String(E2);
        }
    }

    public static String m104R0(String str) {
        try {
            Log.e("m104R0:",StringFog.m8199a("WgZW"));
            String bigInteger = new BigInteger(1, MessageDigest.getInstance(StringFog.m8199a("WgZW")).digest(str.getBytes())).toString(16);
            for (int i = 0; i < 32 - bigInteger.length(); i++) {
                bigInteger = StringFog.m8199a("Bw==") + bigInteger;
            }
            return bigInteger;
        } catch (NoSuchAlgorithmException unused) {
            throw new RuntimeException(StringFog.m8199a("0dDCgvf60YzqgozNFQ5WjJn1hdf+nIWy"));
        }
    }


    public static byte[] m9103a(byte[] bArr, String str) {
        int length = bArr.length;
        int length2 = str.length();
        int i = 0;
        int i2 = 0;
        while (i < length) {
            if (i2 >= length2) {
                i2 = 0;
            }
            bArr[i] = (byte) (bArr[i] ^ str.charAt(i2));
            i++;
            i2++;
        }
        return bArr;
    }


    public static final int[] f8311a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
    public static final int[] f8312b = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, 63, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
//    public static byte[] m77E(String str, int i) {
//        boolean z;
//        byte[] bytes = str.getBytes();
//        int length = bytes.length;
//        int i2 = (length * 3) / 4;
//        byte[] bArr = new byte[i2];
//        int[] iArr = (i & 8) == 0 ? f8311a : f8312b;
//        int i3 = length + 0;
//        int i4 = 0;
//        int i5 = 0;
//        int i6 = 0;
//        int i7 = 0;
//        while (true) {
//            z = true;
//            if (i4 >= i3) {
//                break;
//            }
//            if (i5 == 0) {
//                while (true) {
//                    int i8 = i4 + 4;
//                    if (i8 > i3 || (i6 = (iArr[bytes[i4] & 255] << 18) | (iArr[bytes[i4 + 1] & 255] << 12) | (iArr[bytes[i4 + 2] & 255] << 6) | iArr[bytes[i4 + 3] & 255]) < 0) {
//                        break;
//                    }
//                    bArr[i7 + 2] = (byte) i6;
//                    bArr[i7 + 1] = (byte) (i6 >> 8);
//                    bArr[i7] = (byte) (i6 >> 16);
//                    i7 += 3;
//                    i4 = i8;
//                }
//                if (i4 >= i3) {
//                    break;
//                }
//            }
//            int i9 = i4 + 1;
//            int i10 = iArr[bytes[i4] & 255];
//            if (i5 != 0) {
//                if (i5 != 1) {
//                    if (i5 == 2) {
//                        if (i10 < 0) {
//                            if (i10 == -2) {
//                                bArr[i7] = (byte) (i6 >> 4);
//                                i7++;
//                                i5 = 4;
//                            } else if (i10 != -1) {
//                                break;
//                            }
//                        }
//                        i10 |= i6 << 6;
//                        i5++;
//                        i6 = i10;
//                    } else if (i5 != 3) {
//                        if (i5 != 4) {
//                            if (i5 == 5 && i10 != -1) {
//                                break;
//                            }
//                        } else if (i10 == -2) {
//                            i5++;
//                        } else if (i10 != -1) {
//                            break;
//                        }
//                    } else if (i10 >= 0) {
//                        int i11 = (i6 << 6) | i10;
//                        bArr[i7 + 2] = (byte) i11;
//                        bArr[i7 + 1] = (byte) (i11 >> 8);
//                        bArr[i7] = (byte) (i11 >> 16);
//                        i7 += 3;
//                        i6 = i11;
//                        i5 = 0;
//                    } else if (i10 == -2) {
//                        bArr[i7 + 1] = (byte) (i6 >> 2);
//                        bArr[i7] = (byte) (i6 >> 10);
//                        i7 += 2;
//                        i5 = 5;
//                    } else if (i10 != -1) {
//                        break;
//                    }
//                    if (!z) {
//                        throw new IllegalArgumentException("bad base-64");
//                    }
//                    if (i7 == i2) {
//                        return bArr;
//                    }
//                    byte[] bArr2 = new byte[i7];
//                    System.arraycopy(bArr, 0, bArr2, 0, i7);
//                    return bArr2;
//                }
//                if (i10 < 0) {
//                    if (i10 != -1) {
//                        break;
//                    }
//                }
//                i10 |= i6 << 6;
//                i5++;
//                i6 = i10;
//                i4 = i9;
//            } else {
//                if (i10 < 0) {
//                    if (i10 != -1) {
//                        break;
//                    }
//                    i4 = i9;
//                }
//                i5++;
//                i6 = i10;
//                i4 = i9;
//            }
//        }
//        if (i5 != 1) {
//            if (i5 == 2) {
//                bArr[i7] = (byte) (i6 >> 4);
//                i7++;
//            } else if (i5 == 3) {
//                int i12 = i7 + 1;
//                bArr[i7] = (byte) (i6 >> 10);
//                i7 = i12 + 1;
//                bArr[i12] = (byte) (i6 >> 2);
//            }
//
//        }
//
//        return bArr;
//    }





    public static void m182u0(String str, ImageView imageView) {
//        m179t0(App.f248b, str, imageView, R.drawable.default_img_bg, null);
    }



}
