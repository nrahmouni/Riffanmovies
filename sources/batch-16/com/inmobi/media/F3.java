package com.inmobi.media;

import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class F3 implements Callable {
    public final /* synthetic */ L3 a;

    public F3(L3 l3) {
        this.a = l3;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        synchronized (this.a) {
            L3 l3 = this.a;
            if (l3.j == null) {
                return null;
            }
            while (l3.i > l3.f) {
                l3.d((String) ((Map.Entry) l3.k.entrySet().iterator().next()).getKey());
            }
            if (this.a.a()) {
                this.a.d();
                this.a.l = 0;
            }
            return null;
        }
    }
}
