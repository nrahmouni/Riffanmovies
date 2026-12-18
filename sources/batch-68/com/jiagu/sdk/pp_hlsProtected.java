package com.jiagu.sdk;

import android.app.Application;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class pp_hlsProtected {
    public static Map<Integer, String> a;

    static {
        System.loadLibrary("jiagu_sdk_pp_hlsProtected");
        a = new ConcurrentHashMap();
    }

    public static String a(int i) {
        String str = a.get(Integer.valueOf(i));
        if (str != null) {
            return str;
        }
        String strInterface14 = interface14(i);
        a.put(Integer.valueOf(i), strInterface14);
        return strInterface14;
    }

    public static void b(Application application) {
    }

    public static native String interface14(int i);
}
