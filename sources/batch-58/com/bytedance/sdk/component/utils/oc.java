package com.bytedance.sdk.component.utils;

import android.text.TextUtils;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class oc {
    public static Method IlO(String str, String str2, Class<?>... clsArr) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        try {
            Class<?> clsIlO = IlO(str);
            if (clsIlO != null) {
                return clsIlO.getMethod(str2, clsArr);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static Class<?> IlO(String str) {
        try {
            return Class.forName(str, true, IlO());
        } catch (ClassNotFoundException unused) {
            try {
                return Class.forName(str, true, oc.class.getClassLoader());
            } catch (ClassNotFoundException unused2) {
                try {
                    return Class.forName(str);
                } catch (ClassNotFoundException unused3) {
                    return null;
                }
            }
        }
    }

    private static ClassLoader IlO() {
        ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
        return contextClassLoader == null ? oc.class.getClassLoader() : contextClassLoader;
    }
}
