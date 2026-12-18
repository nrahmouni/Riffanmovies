package com.bykv.vk.openvk.IlO.IlO.MY.IlO.MY;

import android.content.Context;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class EO {
    public static final ConcurrentHashMap<String, MY> IlO = new ConcurrentHashMap<>();

    public static synchronized void IlO(Context context, com.bykv.vk.openvk.IlO.IlO.IlO.EO.EO eo, com.bykv.vk.openvk.IlO.IlO.IlO.Cc.IlO.IlO ilO) {
        if (eo == null) {
            return;
        }
        ConcurrentHashMap<String, MY> concurrentHashMap = IlO;
        MY my = concurrentHashMap.get(eo.cl());
        if (my == null) {
            my = new MY(context, eo);
            concurrentHashMap.put(eo.cl(), my);
            eo.vCE();
            eo.cl();
        }
        my.IlO(ilO);
        eo.vCE();
        eo.cl();
    }

    public static synchronized void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.EO.EO eo) {
        MY myRemove = IlO.remove(eo.cl());
        if (myRemove != null) {
            myRemove.IlO(true);
        }
        eo.vCE();
        eo.cl();
    }
}
