package x3;

import android.util.SparseArray;
import com.google.android.exoplayer2.Format;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: DefaultTsPayloadReaderFactory.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class j implements h0.c {
    public final int a;
    public final List<Format> b;

    public j(int i) {
        this(i, Collections.singletonList(Format.w(null, "application/cea-608", 0, null)));
    }

    public h0 a(int i, h0.b bVar) {
        if (i == 2) {
            return new u(new n(c(bVar)));
        }
        if (i == 3 || i == 4) {
            return new u(new s(bVar.b));
        }
        if (i == 15) {
            if (e(2)) {
                return null;
            }
            return new u(new i(false, bVar.b));
        }
        if (i == 17) {
            if (e(2)) {
                return null;
            }
            return new u(new r(bVar.b));
        }
        if (i == 21) {
            return new u(new q());
        }
        if (i == 27) {
            if (e(4)) {
                return null;
            }
            return new u(new o(b(bVar), e(1), e(8)));
        }
        if (i == 36) {
            return new u(new p(b(bVar)));
        }
        if (i == 89) {
            return new u(new l(bVar.c));
        }
        if (i != 138) {
            if (i == 172) {
                return new u(new f(bVar.b));
            }
            if (i != 129) {
                if (i != 130) {
                    if (i == 134) {
                        if (e(16)) {
                            return null;
                        }
                        return new a0(new c0());
                    }
                    if (i != 135) {
                        return null;
                    }
                } else if (!e(64)) {
                    return null;
                }
            }
            return new u(new c(bVar.b));
        }
        return new u(new k(bVar.b));
    }

    public final b0 b(h0.b bVar) {
        return new b0(d(bVar));
    }

    public final j0 c(h0.b bVar) {
        return new j0(d(bVar));
    }

    public SparseArray<h0> createInitialPayloadReaders() {
        return new SparseArray<>();
    }

    public final List<Format> d(h0.b bVar) {
        String str;
        int i;
        if (e(32)) {
            return this.b;
        }
        e5.r rVar = new e5.r(bVar.d);
        List<Format> arrayList = this.b;
        while (rVar.a() > 0) {
            int iY = rVar.y();
            int iC = rVar.c() + rVar.y();
            if (iY == 134) {
                arrayList = new ArrayList<>();
                int iY2 = rVar.y() & 31;
                for (int i2 = 0; i2 < iY2; i2++) {
                    String strV = rVar.v(3);
                    int iY3 = rVar.y();
                    boolean z = (iY3 & 128) != 0;
                    if (z) {
                        i = iY3 & 63;
                        str = "application/cea-708";
                    } else {
                        str = "application/cea-608";
                        i = 1;
                    }
                    byte bY = (byte) rVar.y();
                    rVar.M(1);
                    arrayList.add(Format.y(null, str, null, -1, 0, strV, i, null, Long.MAX_VALUE, z ? s4.d.a((bY & 64) != 0) : null));
                }
            }
            rVar.L(iC);
        }
        return arrayList;
    }

    public final boolean e(int i) {
        return (i & this.a) != 0;
    }

    public j(int i, List<Format> list) {
        this.a = i;
        this.b = list;
    }
}
