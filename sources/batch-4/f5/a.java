package f5;

import com.google.android.exoplayer2.ParserException;
import e5.r;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: AvcConfig.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a {
    public final List<byte[]> a;
    public final int b;
    public final int c;
    public final int d;
    public final float e;

    public static a b(r rVar) throws ParserException {
        float f2;
        int i;
        int i2;
        try {
            rVar.M(4);
            int iY = (rVar.y() & 3) + 1;
            if (iY == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int iY2 = rVar.y() & 31;
            for (int i3 = 0; i3 < iY2; i3++) {
                arrayList.add(a(rVar));
            }
            int iY3 = rVar.y();
            for (int i4 = 0; i4 < iY3; i4++) {
                arrayList.add(a(rVar));
            }
            if (iY2 > 0) {
                e5.o.b bVarI = e5.o.i((byte[]) arrayList.get(0), iY, ((byte[]) arrayList.get(0)).length);
                int i5 = bVarI.e;
                int i6 = bVarI.f;
                f2 = bVarI.g;
                i = i5;
                i2 = i6;
            } else {
                f2 = 1.0f;
                i = -1;
                i2 = -1;
            }
            return new a(arrayList, iY, i, i2, f2);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new ParserException("Error parsing AVC config", e);
        }
    }

    public a(List<byte[]> list, int i, int i2, int i3, float f2) {
        this.a = list;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = f2;
    }

    public static byte[] a(r rVar) {
        int iE = rVar.E();
        int iC = rVar.c();
        rVar.M(iE);
        return e5.c.d(rVar.a, iC, iE);
    }
}
