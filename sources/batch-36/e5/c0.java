package e5;

import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: compiled from: TimedValueQueue.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class c0<V> {
    public long[] a;
    public V[] b;
    public int c;
    public int d;

    public c0() {
        this(10);
    }

    public synchronized void a(long j2, V v) {
        d(j2);
        e();
        b(j2, v);
    }

    public synchronized void c() {
        this.c = 0;
        this.d = 0;
        Arrays.fill(this.b, (Object) null);
    }

    @Nullable
    public final V g(long j2, boolean z) {
        long j4 = Long.MAX_VALUE;
        V v = null;
        while (true) {
            int i = this.d;
            if (i <= 0) {
                break;
            }
            long[] jArr = this.a;
            int i2 = this.c;
            long j5 = j2 - jArr[i2];
            if (j5 < 0 && (z || (-j5) >= j4)) {
                break;
            }
            V[] vArr = this.b;
            v = vArr[i2];
            vArr[i2] = null;
            this.c = (i2 + 1) % vArr.length;
            this.d = i - 1;
            j4 = j5;
        }
        return v;
    }

    @Nullable
    public synchronized V h(long j2) {
        return g(j2, true);
    }

    public c0(int i) {
        this.a = new long[i];
        this.b = (V[]) f(i);
    }

    public static <V> V[] f(int i) {
        return (V[]) new Object[i];
    }

    public final void b(long j2, V v) {
        int i = this.c;
        int i2 = this.d;
        V[] vArr = this.b;
        int length = (i + i2) % vArr.length;
        this.a[length] = j2;
        vArr[length] = v;
        this.d = i2 + 1;
    }

    public final void d(long j2) {
        int i = this.d;
        if (i > 0) {
            if (j2 <= this.a[((this.c + i) - 1) % this.b.length]) {
                c();
            }
        }
    }

    public final void e() {
        int length = this.b.length;
        if (this.d < length) {
            return;
        }
        int i = length * 2;
        long[] jArr = new long[i];
        V[] vArr = (V[]) f(i);
        int i2 = this.c;
        int i3 = length - i2;
        System.arraycopy(this.a, i2, jArr, 0, i3);
        System.arraycopy(this.b, this.c, vArr, 0, i3);
        int i5 = this.c;
        if (i5 > 0) {
            System.arraycopy(this.a, 0, jArr, i3, i5);
            System.arraycopy(this.b, 0, vArr, i3, this.c);
        }
        this.a = jArr;
        this.b = vArr;
        this.c = 0;
    }
}
