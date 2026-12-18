package com.inmobi.media;

import java.util.concurrent.Executors;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class h4 extends Lambda implements vh.a {
    public static final h4 a = new h4();

    public h4() {
        super(0);
    }

    public final Object invoke() {
        ih.h hVar = i4.a;
        wh.p.f("i4", "access$getTAG$p(...)");
        return Executors.newSingleThreadScheduledExecutor(new p5("i4"));
    }
}
