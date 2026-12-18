package com.fyber.inneractive.sdk.player.exoplayer2.trackselection;

import android.os.SystemClock;
import com.fyber.inneractive.sdk.player.exoplayer2.o;
import com.fyber.inneractive.sdk.player.exoplayer2.source.y;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class b {
    public final y a;
    public final int b;
    public final int[] c;
    public final o[] d;
    public final long[] e;
    public int f;

    public abstract int a();

    public abstract Object b();

    public abstract int c();

    public abstract void d();

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return this.a == bVar.a && Arrays.equals(this.c, bVar.c);
    }

    public final int hashCode() {
        if (this.f == 0) {
            this.f = Arrays.hashCode(this.c) + (System.identityHashCode(this.a) * 31);
        }
        return this.f;
    }

    public b(y yVar, int... iArr) {
        if (iArr.length > 0) {
            yVar.getClass();
            this.a = yVar;
            int length = iArr.length;
            this.b = length;
            this.d = new o[length];
            int i = 0;
            for (int i2 = 0; i2 < iArr.length; i2++) {
                this.d[i2] = yVar.b[iArr[i2]];
            }
            Arrays.sort(this.d, new a());
            this.c = new int[this.b];
            while (true) {
                int i3 = this.b;
                if (i < i3) {
                    this.c[i] = yVar.a(this.d[i]);
                    i++;
                } else {
                    this.e = new long[i3];
                    return;
                }
            }
        } else {
            throw new IllegalStateException();
        }
    }

    public final boolean a(int i) {
        boolean z;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (this.e[i] > jElapsedRealtime) {
            z = true;
        } else {
            z = false;
        }
        for (int i2 = 0; i2 < this.b && !z; i2++) {
            if (i2 != i && this.e[i2] <= jElapsedRealtime) {
                z = true;
            } else {
                z = false;
            }
        }
        if (!z) {
            return false;
        }
        long[] jArr = this.e;
        jArr[i] = Math.max(jArr[i], jElapsedRealtime + 60000);
        return true;
    }
}
