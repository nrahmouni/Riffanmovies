package com.bykv.vk.openvk.preload.geckox.d;

import android.util.Pair;
import com.bykv.vk.openvk.preload.geckox.logger.GeckoLogger;

/* JADX INFO: compiled from: TerminalInterceptor.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class i extends com.bykv.vk.openvk.preload.b.d<Pair<String, Long>, Pair<String, Long>> {
    public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.b.b bVar, Object obj) throws Throwable {
        Pair pair = (Pair) obj;
        GeckoLogger.d("gecko-debug-tag", new Object[]{"update success:", pair});
        return bVar.a(pair);
    }
}
