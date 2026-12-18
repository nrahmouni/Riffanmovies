package com.inmobi.media;

import android.net.ConnectivityManager;
import android.net.Network;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class bc extends ConnectivityManager.NetworkCallback {
    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        wh.p.g(network, "network");
        ConcurrentHashMap concurrentHashMap = cc.a;
        wh.p.f("cc", "access$getTAG$p(...)");
        super.onAvailable(network);
        wh.p.f("cc", "access$getTAG$p(...)");
        Kb.f().b(new b2(10, 4, "available"));
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        wh.p.g(network, "network");
        ConcurrentHashMap concurrentHashMap = cc.a;
        wh.p.f("cc", "access$getTAG$p(...)");
        super.onLost(network);
        Kb.f().b(new b2(10, 4, "lost"));
    }
}
