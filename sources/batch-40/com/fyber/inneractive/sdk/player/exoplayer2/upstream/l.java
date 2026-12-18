package com.fyber.inneractive.sdk.player.exoplayer2.upstream;

import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class l implements InterfaceC0047b {
    public int b;
    public int c;
    public int d = 0;
    public C0046a[] e = new C0046a[100];
    public final C0046a[] a = new C0046a[1];

    public final synchronized void a(int i) {
        boolean z = i < this.b;
        this.b = i;
        if (z) {
            a();
        }
    }

    public final synchronized void a(C0046a[] c0046aArr) {
        int i = this.d;
        int length = c0046aArr.length + i;
        C0046a[] c0046aArr2 = this.e;
        if (length >= c0046aArr2.length) {
            this.e = (C0046a[]) Arrays.copyOf(c0046aArr2, Math.max(c0046aArr2.length * 2, i + c0046aArr.length));
        }
        for (C0046a c0046a : c0046aArr) {
            byte[] bArr = c0046a.a;
            if (bArr != null && bArr.length != 65536) {
                throw new IllegalArgumentException();
            }
            C0046a[] c0046aArr3 = this.e;
            int i2 = this.d;
            this.d = i2 + 1;
            c0046aArr3[i2] = c0046a;
        }
        this.c -= c0046aArr.length;
        notifyAll();
    }

    public final synchronized void a() {
        int i = this.b;
        int i2 = com.fyber.inneractive.sdk.player.exoplayer2.util.z.a;
        int iMax = Math.max(0, ((i + 65535) / 65536) - this.c);
        int i3 = this.d;
        if (iMax >= i3) {
            return;
        }
        Arrays.fill(this.e, iMax, i3, (Object) null);
        this.d = iMax;
    }
}
