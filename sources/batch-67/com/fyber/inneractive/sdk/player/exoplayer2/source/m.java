package com.fyber.inneractive.sdk.player.exoplayer2.source;

import android.net.Uri;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class m implements com.fyber.inneractive.sdk.player.exoplayer2.upstream.z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f163a;
    public final com.fyber.inneractive.sdk.player.exoplayer2.upstream.h b;
    public final n c;
    public final com.fyber.inneractive.sdk.player.exoplayer2.util.e d;
    public final com.fyber.inneractive.sdk.player.exoplayer2.extractor.o e;
    public volatile boolean f;
    public boolean g;
    public long h;
    public long i;
    public final /* synthetic */ p j;

    public final void b() {
        this.f = true;
    }

    public m(p pVar, Uri uri, com.fyber.inneractive.sdk.player.exoplayer2.upstream.h hVar, n nVar, com.fyber.inneractive.sdk.player.exoplayer2.util.e eVar) {
        this.j = pVar;
        uri.getClass();
        this.f163a = uri;
        hVar.getClass();
        this.b = hVar;
        nVar.getClass();
        this.c = nVar;
        this.d = eVar;
        this.e = new com.fyber.inneractive.sdk.player.exoplayer2.extractor.o();
        this.g = true;
        this.i = -1L;
    }

    public final boolean a() {
        return this.f;
    }

    public final void load() throws Throwable {
        Throwable th;
        com.fyber.inneractive.sdk.player.exoplayer2.extractor.b bVar;
        int iA = 0;
        while (iA == 0 && !this.f) {
            try {
                long j = this.e.a;
                long jA = this.b.a(new com.fyber.inneractive.sdk.player.exoplayer2.upstream.k(this.f163a, j, j, -1L, this.j.h, 0));
                this.i = jA;
                if (jA != -1) {
                    this.i = jA + j;
                }
                com.fyber.inneractive.sdk.player.exoplayer2.upstream.h hVar = this.b;
                bVar = new com.fyber.inneractive.sdk.player.exoplayer2.extractor.b(hVar, j, this.i);
                try {
                    n nVar = this.c;
                    hVar.a();
                    com.fyber.inneractive.sdk.player.exoplayer2.extractor.i iVarA = nVar.a(bVar);
                    if (this.g) {
                        iVarA.a(j, this.h);
                        this.g = false;
                    }
                    long j2 = j;
                    while (iA == 0 && !this.f) {
                        com.fyber.inneractive.sdk.player.exoplayer2.util.e eVar = this.d;
                        synchronized (eVar) {
                            while (!eVar.f173a) {
                                try {
                                    eVar.wait();
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                        }
                        iA = iVarA.a(bVar, this.e);
                        long j3 = bVar.c;
                        if (j3 > 1048576 + j2) {
                            this.d.a();
                            p pVar = this.j;
                            pVar.n.post(pVar.m);
                            j2 = j3;
                        }
                    }
                    if (iA == 1) {
                        iA = 0;
                    } else {
                        this.e.a = bVar.c;
                    }
                    com.fyber.inneractive.sdk.player.exoplayer2.util.z.a(this.b);
                } catch (Throwable th3) {
                    th = th3;
                    if (iA != 1 && bVar != null) {
                        this.e.a = bVar.c;
                    }
                    com.fyber.inneractive.sdk.player.exoplayer2.util.z.a(this.b);
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                bVar = null;
            }
        }
    }
}
