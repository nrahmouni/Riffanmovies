package com.pgl.ssdk;

import android.text.TextUtils;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class i0 {
    public static String a(String str) {
        String[] strArrB = b(str);
        ArrayList arrayList = new ArrayList();
        if (strArrB != null && strArrB.length > 0) {
            for (String str2 : strArrB) {
                try {
                    Class.forName(str2);
                    arrayList.add(str2);
                } catch (ClassNotFoundException unused) {
                }
            }
        }
        if (!arrayList.isEmpty()) {
            return arrayList.toString();
        }
        return null;
    }

    public static String[] b(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str.split("//");
        }
        return null;
    }
}
