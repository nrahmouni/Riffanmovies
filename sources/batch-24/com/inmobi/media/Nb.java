package com.inmobi.media;

import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class Nb extends Lambda implements vh.a {
    public static final Nb a = new Nb();

    public Nb() {
        super(0);
    }

    public final Object invoke() {
        Pb.a.getClass();
        e6 e6Var = Pb.j;
        int i = 0;
        if (e6Var != null) {
            wh.p.g("cnt", "key");
            i = e6Var.a.getInt("cnt", 0);
        }
        return Integer.valueOf(i);
    }
}
