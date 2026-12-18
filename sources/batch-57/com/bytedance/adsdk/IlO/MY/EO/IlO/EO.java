package com.bytedance.adsdk.IlO.MY.EO.IlO;

import com.bytedance.adsdk.IlO.MY.MY.IlO.vAh;
import java.util.Deque;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class EO extends vCE {
    public int IlO(String str, int i, Deque<com.bytedance.adsdk.IlO.MY.MY.IlO> deque, com.bytedance.adsdk.IlO.MY.EO.IlO ilO) {
        char cIlO = IlO(i, str);
        return (com.bytedance.adsdk.IlO.MY.Cc.IlO.MY(cIlO) || cIlO == '$') ? IlO(str, i, deque) : ilO.IlO(str, i, deque);
    }

    private int IlO(String str, int i, Deque<com.bytedance.adsdk.IlO.MY.MY.IlO> deque) {
        int i2;
        int i3 = 0;
        while (true) {
            i2 = i3 + i;
            char cIlO = IlO(i2, str);
            if (!com.bytedance.adsdk.IlO.MY.Cc.IlO.MY(cIlO) && !com.bytedance.adsdk.IlO.MY.Cc.IlO.EO(cIlO) && '.' != cIlO && '[' != cIlO && ']' != cIlO && '_' != cIlO && '-' != cIlO && '$' != cIlO) {
                break;
            }
            i3++;
        }
        String strSubstring = str.substring(i, i2);
        if (com.bytedance.adsdk.IlO.MY.tV.IlO.IlO(strSubstring) != null) {
            deque.push(new com.bytedance.adsdk.IlO.MY.MY.IlO.Bc(strSubstring));
        } else {
            deque.push(new vAh(strSubstring));
        }
        return i2;
    }
}
