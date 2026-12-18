package com.bytedance.adsdk.IlO.MY.EO.IlO;

import com.bytedance.adsdk.IlO.MY.MY.IlO.AXM;
import java.util.Deque;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class MY extends vCE {
    public int IlO(String str, int i, Deque<com.bytedance.adsdk.IlO.MY.MY.IlO> deque, com.bytedance.adsdk.IlO.MY.EO.IlO ilO) {
        if ('\'' != IlO(i, str)) {
            return ilO.IlO(str, i, deque);
        }
        int i2 = i + 1;
        int length = str.length();
        int i3 = i2;
        while (i3 < length && IlO(i3, str) != '\'') {
            i3++;
        }
        if (IlO(i3, str) == '\'') {
            deque.push(new AXM(str.substring(i2, i3)));
            return i3 + 1;
        }
        throw new com.bytedance.adsdk.IlO.IlO.IlO("String expression not surrounded by '", str.substring(i2 - 1));
    }
}
