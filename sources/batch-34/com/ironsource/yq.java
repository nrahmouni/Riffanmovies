package com.ironsource;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class yq {
    /* JADX INFO: Access modifiers changed from: private */
    public static final m2 b(cr crVar, boolean z) {
        m2.a aVar;
        if (z) {
            aVar = m2.a.MANUAL;
        } else {
            aVar = crVar.k().e() ? m2.a.AUTOMATIC_LOAD_WHILE_SHOW : m2.a.AUTOMATIC_LOAD_AFTER_CLOSE;
        }
        return new m2(aVar, crVar.k().j(), crVar.k().b(), -1L);
    }
}
