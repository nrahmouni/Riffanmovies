package com.mbridge.msdk.tracker.network.toolbox;

import android.text.TextUtils;
import com.mbridge.msdk.tracker.network.t;
import com.opensource.svgaplayer.proto.ShapeEntity;

/* JADX INFO: compiled from: Common.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class d {
    public static String a(String str, t<?> tVar) {
        if (!TextUtils.isEmpty(str) && tVar != null) {
            byte[] bArrB = tVar.b();
            if (bArrB != null && bArrB.length != 0) {
                if (str.endsWith("?")) {
                    return str + new String(bArrB);
                }
                return str + "?" + new String(bArrB);
            }
            return str;
        }
        return ShapeEntity.ShapeArgs.DEFAULT_D;
    }
}
