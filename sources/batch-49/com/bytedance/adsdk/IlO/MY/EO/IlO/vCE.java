package com.bytedance.adsdk.IlO.MY.EO.IlO;

import java.util.Deque;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class vCE {
    public abstract int IlO(String str, int i, Deque<com.bytedance.adsdk.IlO.MY.MY.IlO> deque, com.bytedance.adsdk.IlO.MY.EO.IlO ilO);

    public char IlO(int i, String str) {
        if (i >= str.length()) {
            return (char) 26;
        }
        return str.charAt(i);
    }

    public int MY(int i, String str) {
        while (com.bytedance.adsdk.IlO.MY.Cc.IlO.IlO(IlO(i, str))) {
            i++;
        }
        return i;
    }
}
