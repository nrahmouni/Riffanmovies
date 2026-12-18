package com.fyber.inneractive.sdk.player.exoplayer2.upstream;

import android.net.Uri;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class k {
    public final Uri a;
    public final long b;
    public final long c;
    public final long d;
    public final String e;
    public final int f;

    public final String toString() {
        return "DataSpec[" + this.a + ", " + Arrays.toString((byte[]) null) + ", " + this.b + ", " + this.c + ", " + this.d + ", " + this.e + ", " + this.f + "]";
    }

    public k(Uri uri, long j, long j2, long j3, String str, int i) {
        if (j >= 0) {
            if (j2 >= 0) {
                if (j3 <= 0 && j3 != -1) {
                    throw new IllegalArgumentException();
                }
                this.a = uri;
                this.b = j;
                this.c = j2;
                this.d = j3;
                this.e = str;
                this.f = i;
                return;
            }
            throw new IllegalArgumentException();
        }
        throw new IllegalArgumentException();
    }
}
