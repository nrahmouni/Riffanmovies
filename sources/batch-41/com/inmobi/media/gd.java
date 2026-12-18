package com.inmobi.media;

import java.util.concurrent.Executors;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class gd extends Lambda implements vh.a {
    public static final gd a = new gd();

    public gd() {
        super(0);
    }

    public final Object invoke() {
        hd hdVar = hd.a;
        wh.p.f("hd", "access$getTAG$p(...)");
        return Executors.newCachedThreadPool(new p5("hd"));
    }
}
