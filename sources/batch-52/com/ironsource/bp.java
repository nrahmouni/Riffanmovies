package com.ironsource;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public interface bp {
    default void a(z zVar, String str, tk tkVar) {
        wh.p.g(zVar, "instance");
        wh.p.g(tkVar, "publisherDataHolder");
    }

    default void a(List<? extends z> list, z zVar) {
        wh.p.g(list, "waterfallInstances");
        wh.p.g(zVar, "winnerInstance");
    }
}
