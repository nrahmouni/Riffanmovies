package com.inmobi.media;

import java.util.BitSet;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class r4 {
    public final Y1 a;

    public r4(String str) {
        wh.p.g(str, "b64feature");
        Y1 y1 = new Y1();
        this.a = y1;
        y1.a(str);
    }

    public final boolean a(boolean z) {
        BitSet bitSet = this.a.a;
        return bitSet != null ? bitSet.get(0) : z;
    }
}
