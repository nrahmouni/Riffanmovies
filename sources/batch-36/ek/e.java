package ek;

import java.io.IOException;

/* JADX INFO: compiled from: CachedExchange.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class e extends i {
    public final org.eclipse.jetty.http.a y;
    public volatile int z;

    @Override // ek.i
    public synchronized void F(ik.d dVar, ik.d dVar2) throws IOException {
        org.eclipse.jetty.http.a aVar = this.y;
        if (aVar != null) {
            aVar.d(dVar, dVar2.f0());
        }
        super.F(dVar, dVar2);
    }

    @Override // ek.i
    public synchronized void H(ik.d dVar, int i, ik.d dVar2) throws IOException {
        this.z = i;
        super.H(dVar, i, dVar2);
    }

    public synchronized org.eclipse.jetty.http.a e0() {
        if (s() < 6) {
            throw new IllegalStateException("Headers not completely received yet");
        }
        return this.y;
    }

    public synchronized int f0() {
        if (s() < 5) {
            throw new IllegalStateException("Response not received yet");
        }
        return this.z;
    }

    public e(boolean z) {
        org.eclipse.jetty.http.a aVar;
        if (z) {
            aVar = new org.eclipse.jetty.http.a();
        } else {
            aVar = null;
        }
        this.y = aVar;
    }
}
