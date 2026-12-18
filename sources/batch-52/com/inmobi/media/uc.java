package com.inmobi.media;

import java.util.List;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class uc {
    public final lc a;
    public final Eb b;
    public final vc c;

    public uc(lc lcVar, List list) {
        wh.p.g(lcVar, "telemetryConfigMetaData");
        wh.p.g(list, "samplingEvents");
        this.a = lcVar;
        double dRandom = Math.random();
        this.b = new Eb(lcVar, dRandom, list);
        this.c = new vc(lcVar, dRandom);
    }

    public final int a(mc mcVar, String str) {
        wh.p.g(mcVar, "telemetryEventType");
        wh.p.g(str, "eventType");
        int iOrdinal = mcVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                throw new NoWhenBranchMatchedException();
            }
            vc vcVar = this.c;
            vcVar.getClass();
            wh.p.g(str, "eventType");
            if (vcVar.b < vcVar.a.g) {
                ic icVar = ic.a;
                return 2;
            }
            return 0;
        }
        Eb eb = this.b;
        eb.getClass();
        wh.p.g(str, "eventType");
        if (!eb.c.contains(str)) {
            return 1;
        }
        if (eb.b < eb.a.g) {
            ic icVar2 = ic.a;
            return 2;
        }
        return 0;
    }
}
