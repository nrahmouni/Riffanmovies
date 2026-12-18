package com.bytedance.sdk.openadsdk.utils;

import android.text.TextUtils;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class vCE {
    public static String IlO(String str) {
        if (!com.bytedance.sdk.component.utils.ea.tV() || TextUtils.isEmpty(str)) {
            return str;
        }
        com.bytedance.sdk.openadsdk.core.model.lEW lew = new com.bytedance.sdk.openadsdk.core.model.lEW(com.bytedance.sdk.openadsdk.core.DmF.MY().ea());
        StringBuilder sb = new StringBuilder(str);
        Iterator it = lew.MY().iterator();
        while (it.hasNext()) {
            if (sb.toString().contains((String) it.next())) {
                if (sb.toString().contains("?")) {
                    sb.append("&");
                    sb.append(lew.IlO());
                } else {
                    sb.append("?");
                    sb.append(lew.IlO());
                }
            }
        }
        return sb.toString();
    }
}
