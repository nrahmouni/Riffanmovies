package com.bytedance.adsdk.IlO.MY.EO.IlO;

import java.util.Deque;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class Cc extends vCE {
    public int IlO(String str, int i, Deque<com.bytedance.adsdk.IlO.MY.MY.IlO> deque, com.bytedance.adsdk.IlO.MY.EO.IlO ilO) {
        char cIlO;
        int i2 = i;
        while (true) {
            cIlO = IlO(i2, str);
            if (!com.bytedance.adsdk.IlO.MY.Cc.IlO.MY(cIlO) && !com.bytedance.adsdk.IlO.MY.Cc.IlO.EO(cIlO)) {
                break;
            }
            i2++;
        }
        if (cIlO != '(') {
            return ilO.IlO(str, i, deque);
        }
        deque.push(new com.bytedance.adsdk.IlO.MY.MY.IlO.NV(str.substring(i, i2)));
        return i2 + 1;
    }
}
