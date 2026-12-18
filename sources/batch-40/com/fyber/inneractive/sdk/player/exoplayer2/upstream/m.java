package com.fyber.inneractive.sdk.player.exoplayer2.upstream;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class m {
    public final com.fyber.inneractive.sdk.player.exoplayer2.util.t a = new com.fyber.inneractive.sdk.player.exoplayer2.util.t();
    public int b;
    public long c;
    public long d;
    public long e;
    public long f;

    public final synchronized void a() {
        com.fyber.inneractive.sdk.player.exoplayer2.util.s sVar;
        int i;
        float f;
        if (this.b <= 0) {
            throw new IllegalStateException();
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int i2 = (int) (jElapsedRealtime - this.c);
        long j = i2;
        this.e += j;
        long j2 = this.f;
        long j3 = this.d;
        this.f = j2 + j3;
        if (i2 > 0) {
            float f2 = (8000 * j3) / j;
            com.fyber.inneractive.sdk.player.exoplayer2.util.t tVar = this.a;
            int iSqrt = (int) Math.sqrt(j3);
            if (tVar.d != 1) {
                Collections.sort(tVar.b, com.fyber.inneractive.sdk.player.exoplayer2.util.t.h);
                tVar.d = 1;
            }
            int i3 = tVar.g;
            if (i3 > 0) {
                com.fyber.inneractive.sdk.player.exoplayer2.util.s[] sVarArr = tVar.c;
                int i5 = i3 - 1;
                tVar.g = i5;
                sVar = sVarArr[i5];
            } else {
                sVar = new com.fyber.inneractive.sdk.player.exoplayer2.util.s();
            }
            int i6 = tVar.e;
            tVar.e = i6 + 1;
            sVar.a = i6;
            sVar.b = iSqrt;
            sVar.c = f2;
            tVar.b.add(sVar);
            tVar.f += iSqrt;
            while (true) {
                int i7 = tVar.f;
                int i8 = tVar.a;
                i = 0;
                if (i7 <= i8) {
                    break;
                }
                int i9 = i7 - i8;
                com.fyber.inneractive.sdk.player.exoplayer2.util.s sVar2 = (com.fyber.inneractive.sdk.player.exoplayer2.util.s) tVar.b.get(0);
                int i10 = sVar2.b;
                if (i10 <= i9) {
                    tVar.f -= i10;
                    tVar.b.remove(0);
                    int i11 = tVar.g;
                    if (i11 < 5) {
                        com.fyber.inneractive.sdk.player.exoplayer2.util.s[] sVarArr2 = tVar.c;
                        tVar.g = i11 + 1;
                        sVarArr2[i11] = sVar2;
                    }
                } else {
                    sVar2.b = i10 - i9;
                    tVar.f -= i9;
                }
            }
            if (this.e >= 2000 || this.f >= 524288) {
                com.fyber.inneractive.sdk.player.exoplayer2.util.t tVar2 = this.a;
                if (tVar2.d != 0) {
                    Collections.sort(tVar2.b, com.fyber.inneractive.sdk.player.exoplayer2.util.t.i);
                    tVar2.d = 0;
                }
                float f3 = 0.5f * tVar2.f;
                int i12 = 0;
                while (true) {
                    if (i >= tVar2.b.size()) {
                        if (!tVar2.b.isEmpty()) {
                            ArrayList arrayList = tVar2.b;
                            f = ((com.fyber.inneractive.sdk.player.exoplayer2.util.s) arrayList.get(arrayList.size() - 1)).c;
                            break;
                        } else {
                            f = Float.NaN;
                            break;
                        }
                    }
                    com.fyber.inneractive.sdk.player.exoplayer2.util.s sVar3 = (com.fyber.inneractive.sdk.player.exoplayer2.util.s) tVar2.b.get(i);
                    i12 += sVar3.b;
                    if (i12 >= f3) {
                        f = sVar3.c;
                        break;
                    }
                    i++;
                }
                Float.isNaN(f);
            }
        }
        int i13 = this.b - 1;
        this.b = i13;
        if (i13 > 0) {
            this.c = jElapsedRealtime;
        }
        this.d = 0L;
    }
}
