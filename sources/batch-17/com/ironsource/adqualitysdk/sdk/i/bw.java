package com.ironsource.adqualitysdk.sdk.i;

import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import jp.maio.sdk.android.AdFullscreenActivity;
import jp.maio.sdk.android.HtmlBasedAdActivity;
import jp.maio.sdk.android.MaioAds;
import jp.maio.sdk.android.MaioAdsInstance;
import jp.maio.sdk.android.MaioAdsListener;
import jp.maio.sdk.android.MaioAdsListenerInterface;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class bw extends bg {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f130 = 1;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f131;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static char[] f132 = {'H', 154, 168, 175, 155, 149, 174, ' ', 'R', 'U', ']', 'p', 'l', 'o', 'k', 'j', 'k', 'e', 'i', 'W', 'R', 'k', 'n', 'o', 'o', 'n', 'v', '1', 'R', 'W', 'i', 'e', 'k', 'j', 'k', 'o', 'l', 'p', ']', 'U', 'R', '7', 'I', 'f', 'l', 'p', 'k', 'i', 'g', 'G', 'L', 'g', 'k', 'P', 'N', 'l', 'e', 'g', 'M', 'O', 'm', 'q', 'v', 'n', 'o', 'o', 'n', 157, 311, 303, 304, 304, 303, 300, 275, 275, 275, 275, 293, 301, 299, 274, 280, 301, 305, 287, '<', 'v', 'n', 'o', 'o', 'n', 'k', 'R', 'R', 'R', 'R', 'd', 'l', 'j', 'Q', 'W', 'l', 'p', '^', ';', 'I', 'f', 'l', 'p', 'k', 'i', 'g', 'G', 'L', 'g', 'k', 'P', 'N', 'l', 'e', 'g', 'M', 'O', 'm', '2', 'd', 'h', 'g', 'j', 's', 'p', '[', '^', 'k', 'R', 'X', 'l', 'e', 'W', '2', 'k', '_', 'W', 'e', 'l', 'X', 'R', 'k', '_', 'Z', 'n', 's', 'l', 'i', '4', 'n', 's', 'l', 'i', 'i', 'k', ']', '[', 'q', 'l', 'k', 'l', 'c', 'b', 'd', 'Y', 'W', 'e', 'l', 'X', 'R', 'k', '_', '9', 'k', 'i', 'i', 'l', 's', 'n', 'Z', '_', 'k', 'R', 'X', 'l', 'e', 'W', '`', 'l', 'l'};

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static /* synthetic */ void m298(MaioAdsListenerInterface maioAdsListenerInterface) {
        int i = f130 + 81;
        f131 = i % 128;
        int i2 = i % 2;
        m299(maioAdsListenerInterface);
        int i3 = f131 + 97;
        f130 = i3 % 128;
        if ((i3 % 2 == 0 ? ',' : ')') != ',') {
            return;
        }
        int i4 = 71 / 0;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final Class m301(String str) {
        byte b = -1;
        switch (str.hashCode()) {
            case -1799290762:
                if ((str.equals(m297(false, new int[]{0, 7, 67, 0}, "\u0000\u0000\u0000\u0000\u0000\u0001\u0001").intern()) ? '\b' : '7') != '7') {
                    b = 0;
                }
                break;
            case -1455130644:
                if (str.equals(m297(true, new int[]{27, 40, 0, 34}, "\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001").intern())) {
                    int i = f131 + 27;
                    f130 = i % 128;
                    int i2 = i % 2;
                    b = 2;
                }
                break;
            case -1303622385:
                if (str.equals(m297(false, new int[]{155, 24, 0, 16}, "\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0001\u0001").intern())) {
                    int i3 = f131 + 9;
                    f130 = i3 % 128;
                    b = i3 % 2 != 0 ? (byte) 7 : (byte) 72;
                }
                break;
            case -1069735125:
                if (str.equals(m297(true, new int[]{125, 15, 0, 0}, "\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0000\u0000").intern())) {
                    b = 5;
                }
                break;
            case -278703286:
                if (str.equals(m297(false, new int[]{140, 15, 0, 2}, "\u0001\u0001\u0001\u0000\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001").intern())) {
                    b = 6;
                    int i4 = f131 + 7;
                    f130 = i4 % 128;
                    int i5 = i4 % 2;
                }
                break;
            case 357386522:
                if (str.equals(m297(true, new int[]{67, 19, 193, 0}, "\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0000").intern())) {
                    int i6 = f131 + 61;
                    f130 = i6 % 128;
                    int i7 = i6 % 2;
                    b = 3;
                }
                break;
            case 1819361677:
                if (str.equals(m297(false, new int[]{7, 20, 0, 0}, "\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001").intern())) {
                    b = 1;
                }
                break;
            case 1914325723:
                if (str.equals(m297(true, new int[]{86, 39, 0, 0}, "\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0000\u0000").intern())) {
                    int i8 = f131 + 121;
                    f130 = i8 % 128;
                    int i9 = i8 % 2;
                    b = 4;
                }
                break;
        }
        switch (b) {
            case 0:
                return MaioAds.class;
            case 1:
            case 2:
                return AdFullscreenActivity.class;
            case 3:
            case 4:
                return HtmlBasedAdActivity.class;
            case 5:
                return MaioAdsInstance.class;
            case 6:
                return MaioAdsListener.class;
            case 7:
                return MaioAdsListenerInterface.class;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final String m302() {
        int i = f130 + 5;
        f131 = i % 128;
        int i2 = i % 2;
        String sdkVersion = MaioAds.getSdkVersion();
        int i3 = f131 + 35;
        f130 = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        return sdkVersion;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static void m299(MaioAdsListenerInterface maioAdsListenerInterface) {
        int i = f130 + 15;
        f131 = i % 128;
        int i2 = i % 2;
        MaioAds.setMaioAdsListener(maioAdsListenerInterface);
        int i3 = f130 + 21;
        f131 = i3 % 128;
        if ((i3 % 2 != 0 ? '6' : 'V') != '6') {
            return;
        }
        int i4 = 45 / 0;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final Map<String, bg.b> m300() {
        HashMap map = new HashMap();
        map.put(m297(true, new int[]{179, 18, 0, 0}, "\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0000\u0001\u0001\u0000").intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bw.4
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m303(List<Object> list, ch chVar) {
                bw.m298((MaioAdsListenerInterface) list.get(0));
                return null;
            }
        });
        int i = f130 + 59;
        f131 = i % 128;
        int i2 = i % 2;
        return map;
    }

    public bw(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m297(boolean z, int[] iArr, String str) throws UnsupportedEncodingException {
        String str2;
        Object bytes = str;
        if (str != null) {
            bytes = str.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        synchronized (h.ﾒ) {
            int i = iArr[0];
            int i2 = iArr[1];
            int i3 = iArr[2];
            int i4 = iArr[3];
            char[] cArr = new char[i2];
            System.arraycopy(f132, i, cArr, 0, i2);
            if (bArr != null) {
                char[] cArr2 = new char[i2];
                h.ﾇ = 0;
                char c = 0;
                while (true) {
                    int i5 = h.ﾇ;
                    if (i5 >= i2) {
                        break;
                    }
                    if (bArr[i5] == 1) {
                        cArr2[i5] = (char) (((cArr[i5] << 1) + 1) - c);
                    } else {
                        cArr2[i5] = (char) ((cArr[i5] << 1) - c);
                    }
                    c = cArr2[i5];
                    h.ﾇ = i5 + 1;
                }
                cArr = cArr2;
            }
            if (i4 > 0) {
                char[] cArr3 = new char[i2];
                System.arraycopy(cArr, 0, cArr3, 0, i2);
                int i6 = i2 - i4;
                System.arraycopy(cArr3, 0, cArr, i6, i4);
                System.arraycopy(cArr3, i4, cArr, 0, i6);
            }
            if (z) {
                char[] cArr4 = new char[i2];
                h.ﾇ = 0;
                while (true) {
                    int i7 = h.ﾇ;
                    if (i7 >= i2) {
                        break;
                    }
                    cArr4[i7] = cArr[(i2 - i7) - 1];
                    h.ﾇ = i7 + 1;
                }
                cArr = cArr4;
            }
            if (i3 > 0) {
                h.ﾇ = 0;
                while (true) {
                    int i8 = h.ﾇ;
                    if (i8 >= i2) {
                        break;
                    }
                    cArr[i8] = (char) (cArr[i8] - iArr[2]);
                    h.ﾇ = i8 + 1;
                }
            }
            str2 = new String(cArr);
        }
        return str2;
    }
}
