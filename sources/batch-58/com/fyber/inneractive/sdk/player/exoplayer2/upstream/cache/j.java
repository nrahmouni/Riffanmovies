package com.fyber.inneractive.sdk.player.exoplayer2.upstream.cache;

import java.util.Comparator;
import java.util.TreeSet;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class j implements Comparator {
    public final TreeSet a = new TreeSet(this);
    public long b;

    public final void a(l lVar, long j) {
        while (this.b + j > 10485760) {
            try {
                g gVar = (g) this.a.first();
                synchronized (lVar) {
                    try {
                        lVar.a(gVar, true);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (a unused) {
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0035 */
    /* JADX WARN: Code duplicated, block: B:15:0x0037 */
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        g gVar = (g) obj;
        g gVar2 = (g) obj2;
        long j = gVar.f;
        long j2 = gVar2.f;
        if (j - j2 != 0) {
            if (j < j2) {
                return -1;
            }
            return 1;
        }
        if (!gVar.a.equals(gVar2.a)) {
            return gVar.a.compareTo(gVar2.a);
        }
        long j3 = gVar.b - gVar2.b;
        if (j3 == 0) {
            return 0;
        }
        if (j3 < 0) {
            return -1;
        }
        return 1;
    }
}
