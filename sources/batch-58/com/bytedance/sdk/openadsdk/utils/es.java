package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class es {
    private static List<String> MY() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("android.permission.INTERNET");
        arrayList.add("android.permission.ACCESS_NETWORK_STATE");
        arrayList.add("android.permission.WAKE_LOCK");
        return arrayList;
    }

    public static void IlO() {
        Context contextIlO = com.bytedance.sdk.openadsdk.core.cl.IlO();
        if (contextIlO == null || !com.bytedance.sdk.component.utils.ea.tV()) {
            return;
        }
        String packageName = contextIlO.getPackageName();
        int i = contextIlO.getApplicationInfo().targetSdkVersion;
        try {
            String[] strArr = contextIlO.getPackageManager().getPackageInfo(packageName, 4096).requestedPermissions;
            if (strArr != null && strArr.length > 0) {
                List<String> listMY = MY();
                for (String str : strArr) {
                    if (str != null) {
                        listMY.remove(str);
                    }
                }
                if (!listMY.isEmpty()) {
                    for (String str2 : listMY) {
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }
}
