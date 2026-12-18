package c5;

import e5.h0;
import java.util.Arrays;

/* JADX INFO: compiled from: DefaultAllocator.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class i implements b {
    public final boolean a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f17c;
    public final a[] d;
    public int e;
    public int f;
    public int g;
    public a[] h;

    public i(boolean z, int i) {
        this(z, i, 0);
    }

    @Override // c5.b
    public synchronized void a(a[] aVarArr) {
        int i = this.g;
        int length = aVarArr.length + i;
        a[] aVarArr2 = this.h;
        if (length >= aVarArr2.length) {
            this.h = (a[]) Arrays.copyOf(aVarArr2, Math.max(aVarArr2.length * 2, i + aVarArr.length));
        }
        for (a aVar : aVarArr) {
            a[] aVarArr3 = this.h;
            int i2 = this.g;
            this.g = i2 + 1;
            aVarArr3[i2] = aVar;
        }
        this.f -= aVarArr.length;
        notifyAll();
    }

    @Override // c5.b
    public synchronized a allocate() {
        a aVar;
        this.f++;
        int i = this.g;
        if (i > 0) {
            a[] aVarArr = this.h;
            int i2 = i - 1;
            this.g = i2;
            aVar = aVarArr[i2];
            aVarArr[i2] = null;
        } else {
            aVar = new a(new byte[this.b], 0);
        }
        return aVar;
    }

    @Override // c5.b
    public synchronized void b(a aVar) {
        a[] aVarArr = this.d;
        aVarArr[0] = aVar;
        a(aVarArr);
    }

    public synchronized int c() {
        return this.f * this.b;
    }

    public synchronized void d() {
        if (this.a) {
            e(0);
        }
    }

    public synchronized void e(int i) {
        boolean z = i < this.e;
        this.e = i;
        if (z) {
            trim();
        }
    }

    @Override // c5.b
    public synchronized void trim() {
        int i = 0;
        int iMax = Math.max(0, h0.k(this.e, this.b) - this.f);
        int i2 = this.g;
        if (iMax >= i2) {
            return;
        }
        if (this.f17c != null) {
            int i3 = i2 - 1;
            while (i <= i3) {
                a[] aVarArr = this.h;
                a aVar = aVarArr[i];
                byte[] bArr = aVar.a;
                byte[] bArr2 = this.f17c;
                if (bArr == bArr2) {
                    i++;
                } else {
                    a aVar2 = aVarArr[i3];
                    if (aVar2.a != bArr2) {
                        i3--;
                    } else {
                        aVarArr[i] = aVar2;
                        aVarArr[i3] = aVar;
                        i3--;
                        i++;
                    }
                }
            }
            iMax = Math.max(iMax, i);
            if (iMax >= this.g) {
                return;
            }
        }
        Arrays.fill(this.h, iMax, this.g, (Object) null);
        this.g = iMax;
    }

    public i(boolean z, int i, int i2) {
        e5.a.a(i > 0);
        e5.a.a(i2 >= 0);
        this.a = z;
        this.b = i;
        this.g = i2;
        this.h = new a[i2 + 100];
        if (i2 > 0) {
            this.f17c = new byte[i2 * i];
            for (int i3 = 0; i3 < i2; i3++) {
                this.h[i3] = new a(this.f17c, i3 * i);
            }
        } else {
            this.f17c = null;
        }
        this.d = new a[1];
    }

    @Override // c5.b
    public int getIndividualAllocationLength() {
        return this.b;
    }
}
