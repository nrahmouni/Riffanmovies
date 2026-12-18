package f5;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ParserException;
import e5.r;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: HevcConfig.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class c {

    @Nullable
    public final List<byte[]> a;
    public final int b;

    public static c a(r rVar) throws ParserException {
        try {
            rVar.M(21);
            int iY = rVar.y() & 3;
            int iY2 = rVar.y();
            int iC = rVar.c();
            int i = 0;
            for (int i2 = 0; i2 < iY2; i2++) {
                rVar.M(1);
                int iE = rVar.E();
                for (int i3 = 0; i3 < iE; i3++) {
                    int iE2 = rVar.E();
                    i += iE2 + 4;
                    rVar.M(iE2);
                }
            }
            rVar.L(iC);
            byte[] bArr = new byte[i];
            int i4 = 0;
            for (int i5 = 0; i5 < iY2; i5++) {
                rVar.M(1);
                int iE3 = rVar.E();
                for (int i6 = 0; i6 < iE3; i6++) {
                    int iE4 = rVar.E();
                    byte[] bArr2 = e5.o.a;
                    System.arraycopy(bArr2, 0, bArr, i4, bArr2.length);
                    int length = i4 + bArr2.length;
                    System.arraycopy(rVar.a, rVar.c(), bArr, length, iE4);
                    i4 = length + iE4;
                    rVar.M(iE4);
                }
            }
            return new c(i == 0 ? null : Collections.singletonList(bArr), iY + 1);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new ParserException("Error parsing HEVC config", e);
        }
    }

    public c(@Nullable List<byte[]> list, int i) {
        this.a = list;
        this.b = i;
    }
}
