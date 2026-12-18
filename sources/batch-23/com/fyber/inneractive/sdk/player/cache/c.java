package com.fyber.inneractive.sdk.player.cache;

import java.io.BufferedWriter;
import java.io.File;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class c {
    public final d a;
    public final /* synthetic */ f b;

    public c(f fVar, d dVar) {
        this.b = fVar;
        this.a = dVar;
        if (dVar.c) {
            return;
        }
        boolean[] zArr = new boolean[fVar.g];
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00bf */
    public final void a() {
        f fVar = this.b;
        synchronized (fVar) {
            d dVar = this.a;
            if (dVar.d != this) {
                throw new IllegalStateException();
            }
            boolean z = false;
            for (int i = 0; i < fVar.g; i++) {
                f.a(new File(dVar.e.a, dVar.a + "." + i + ".tmp"));
            }
            fVar.k++;
            dVar.d = null;
            if (dVar.c) {
                dVar.c = true;
                BufferedWriter bufferedWriter = fVar.i;
                StringBuilder sb = new StringBuilder("CLEAN ");
                sb.append(dVar.a);
                StringBuilder sb2 = new StringBuilder();
                for (long j : dVar.b) {
                    sb2.append(' ');
                    sb2.append(j);
                }
                sb.append(sb2.toString());
                sb.append('\n');
                bufferedWriter.write(sb.toString());
            } else {
                fVar.j.remove(dVar.a);
                fVar.i.write("REMOVE " + dVar.a + '\n');
            }
            fVar.i.flush();
            if (fVar.h > fVar.f) {
                fVar.m.submit(fVar.n);
            } else {
                int i2 = fVar.k;
                if (i2 >= 2000 && i2 >= fVar.j.size()) {
                    z = true;
                }
                if (z) {
                    fVar.m.submit(fVar.n);
                }
            }
        }
    }
}
