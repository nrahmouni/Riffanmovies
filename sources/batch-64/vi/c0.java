package vi;

/* JADX INFO: compiled from: ElementMarker.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class c0 {
    public static final a e = new a(null);

    @Deprecated
    public static final long[] f = new long[0];
    public final ti.f a;
    public final vh.p<ti.f, Integer, Boolean> b;
    public long c;
    public final long[] d;

    /* JADX INFO: compiled from: ElementMarker.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c0(ti.f fVar, vh.p<? super ti.f, ? super Integer, Boolean> pVar) {
        wh.p.g(fVar, "descriptor");
        wh.p.g(pVar, "readIfAbsent");
        this.a = fVar;
        this.b = pVar;
        int iE = fVar.e();
        if (iE <= 64) {
            this.c = iE != 64 ? (-1) << iE : 0L;
            this.d = f;
        } else {
            this.c = 0L;
            this.d = e(iE);
        }
    }

    public final void a(int i) {
        if (i < 64) {
            this.c |= 1 << i;
        } else {
            b(i);
        }
    }

    public final void b(int i) {
        int i2 = (i >>> 6) - 1;
        long[] jArr = this.d;
        jArr[i2] = jArr[i2] | (1 << (i & 63));
    }

    public final int c() {
        int length = this.d.length;
        int i = 0;
        while (i < length) {
            int i2 = i + 1;
            int i3 = i2 * 64;
            long j = this.d[i];
            while (j != -1) {
                int iNumberOfTrailingZeros = Long.numberOfTrailingZeros(~j);
                j |= 1 << iNumberOfTrailingZeros;
                int i4 = iNumberOfTrailingZeros + i3;
                if (((Boolean) this.b.invoke(this.a, Integer.valueOf(i4))).booleanValue()) {
                    this.d[i] = j;
                    return i4;
                }
            }
            this.d[i] = j;
            i = i2;
        }
        return -1;
    }

    public final int d() {
        int iNumberOfTrailingZeros;
        int iE = this.a.e();
        do {
            long j = this.c;
            if (j == -1) {
                if (iE > 64) {
                    return c();
                }
                return -1;
            }
            iNumberOfTrailingZeros = Long.numberOfTrailingZeros(~j);
            this.c |= 1 << iNumberOfTrailingZeros;
        } while (!((Boolean) this.b.invoke(this.a, Integer.valueOf(iNumberOfTrailingZeros))).booleanValue());
        return iNumberOfTrailingZeros;
    }

    public final long[] e(int i) {
        long[] jArr = new long[(i - 1) >>> 6];
        if ((i & 63) != 0) {
            jArr[jh.n.D(jArr)] = (-1) << i;
        }
        return jArr;
    }
}
