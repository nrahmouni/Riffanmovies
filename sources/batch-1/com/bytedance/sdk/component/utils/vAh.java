package com.bytedance.sdk.component.utils;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import androidx.work.impl.utils.b;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class vAh {
    private static String IlO;

    public static boolean IlO(Context context) {
        if (context == null || context.getApplicationContext() == null) {
            return false;
        }
        return TextUtils.equals(context.getApplicationContext().getPackageName(), MY(context));
    }

    public static String MY(Context context) {
        if (!TextUtils.isEmpty(IlO)) {
            return IlO;
        }
        String strIlO = IlO();
        IlO = strIlO;
        if (!TextUtils.isEmpty(strIlO)) {
            return IlO;
        }
        String strMY = MY();
        IlO = strMY;
        return !TextUtils.isEmpty(strMY) ? IlO : IlO;
    }

    private static String IlO() {
        if (Build.VERSION.SDK_INT < 28) {
            return null;
        }
        try {
            return b.a();
        } catch (Exception unused) {
            return null;
        }
    }

    private static String MY() {
        try {
            Method declaredMethod = Class.forName("android.app.ActivityThread", false, Application.class.getClassLoader()).getDeclaredMethod("currentProcessName", new Class[0]);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(null, new Object[0]);
            if (objInvoke instanceof String) {
                return (String) objInvoke;
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }
}
