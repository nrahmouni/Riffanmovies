package com.bytedance.adsdk.IlO.MY.EO.IlO;

import com.bytedance.adsdk.IlO.MY.MY.IlO.zPa;
import java.util.Deque;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class lEW extends vCE {
    public int IlO(String str, int i, Deque<com.bytedance.adsdk.IlO.MY.MY.IlO> deque, com.bytedance.adsdk.IlO.MY.EO.IlO ilO) {
        if (!com.bytedance.adsdk.IlO.MY.Cc.IlO.tV(IlO(i, str))) {
            return ilO.IlO(str, i, deque);
        }
        int i2 = i + 1;
        String str2 = new String(new char[]{IlO(i, str), IlO(i2, str)});
        if (com.bytedance.adsdk.IlO.MY.tV.EO.IlO(str2) != null) {
            deque.push(new zPa(com.bytedance.adsdk.IlO.MY.tV.EO.IlO(str2)));
            return i + 2;
        }
        String strValueOf = String.valueOf(IlO(i, str));
        if (com.bytedance.adsdk.IlO.MY.tV.EO.IlO(strValueOf) != null) {
            deque.push(new zPa(com.bytedance.adsdk.IlO.MY.tV.EO.IlO(strValueOf)));
            return i2;
        }
        throw new IllegalArgumentException("Unrecognized:" + strValueOf + "examine:" + str.substring(0, i));
    }
}
