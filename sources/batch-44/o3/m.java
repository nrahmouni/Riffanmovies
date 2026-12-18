package o3;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.flac.PictureFrame;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: FlacMetadataReader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class m {
    @Nullable
    public static Metadata c(h hVar, boolean z) throws InterruptedException, IOException {
        Metadata metadataA = new p().a(hVar, z ? null : d4.b.b);
        if (metadataA == null || metadataA.d() == 0) {
            return null;
        }
        return metadataA;
    }

    public static e5.h.a g(e5.r rVar) {
        rVar.M(1);
        int iB = rVar.B();
        long jC = rVar.c() + iB;
        int i = iB / 18;
        long[] jArrCopyOf = new long[i];
        long[] jArrCopyOf2 = new long[i];
        for (int i2 = 0; i2 < i; i2++) {
            long jR = rVar.r();
            if (jR == -1) {
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, i2);
                jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i2);
                break;
            }
            jArrCopyOf[i2] = jR;
            jArrCopyOf2[i2] = rVar.r();
            rVar.M(2);
        }
        rVar.M((int) (jC - ((long) rVar.c())));
        return new e5.h.a(jArrCopyOf, jArrCopyOf2);
    }

    /* JADX INFO: compiled from: FlacMetadataReader.java */
    public static final class a {

        @Nullable
        public e5.h a;

        public a(@Nullable e5.h hVar) {
            this.a = hVar;
        }
    }

    public static boolean a(h hVar) throws InterruptedException, IOException {
        e5.r rVar = new e5.r(4);
        hVar.peekFully(rVar.a, 0, 4);
        return rVar.A() == 1716281667;
    }

    public static PictureFrame f(h hVar, int i) throws InterruptedException, IOException {
        e5.r rVar = new e5.r(i);
        hVar.readFully(rVar.a, 0, i);
        rVar.M(4);
        int iJ = rVar.j();
        String strW = rVar.w(rVar.j(), Charset.forName("US-ASCII"));
        String strV = rVar.v(rVar.j());
        int iJ2 = rVar.j();
        int iJ3 = rVar.j();
        int iJ4 = rVar.j();
        int iJ5 = rVar.j();
        int iJ6 = rVar.j();
        byte[] bArr = new byte[iJ6];
        rVar.h(bArr, 0, iJ6);
        return new PictureFrame(iJ, strW, strV, iJ2, iJ3, iJ4, iJ5, bArr);
    }

    public static e5.h.a h(h hVar, int i) throws InterruptedException, IOException {
        e5.r rVar = new e5.r(i);
        hVar.readFully(rVar.a, 0, i);
        return g(rVar);
    }

    public static e5.h i(h hVar) throws InterruptedException, IOException {
        byte[] bArr = new byte[38];
        hVar.readFully(bArr, 0, 38);
        return new e5.h(bArr, 4);
    }

    public static void j(h hVar) throws InterruptedException, IOException {
        e5.r rVar = new e5.r(4);
        hVar.readFully(rVar.a, 0, 4);
        if (rVar.A() != 1716281667) {
            throw new ParserException("Failed to read FLAC stream marker.");
        }
    }

    public static List<String> k(h hVar, int i) throws InterruptedException, IOException {
        e5.r rVar = new e5.r(i);
        hVar.readFully(rVar.a, 0, i);
        rVar.M(4);
        return Arrays.asList(w.i(rVar, false, false).b);
    }

    public static int b(h hVar) throws InterruptedException, IOException {
        hVar.resetPeekPosition();
        e5.r rVar = new e5.r(2);
        hVar.peekFully(rVar.a, 0, 2);
        int iE = rVar.E();
        if ((iE >> 2) == 16382) {
            hVar.resetPeekPosition();
            return iE;
        }
        hVar.resetPeekPosition();
        throw new ParserException("First frame does not start with sync code.");
    }

    @Nullable
    public static Metadata d(h hVar, boolean z) throws InterruptedException, IOException {
        hVar.resetPeekPosition();
        long peekPosition = hVar.getPeekPosition();
        Metadata metadataC = c(hVar, z);
        hVar.skipFully((int) (hVar.getPeekPosition() - peekPosition));
        return metadataC;
    }

    public static boolean e(h hVar, a aVar) throws InterruptedException, IOException {
        hVar.resetPeekPosition();
        e5.q qVar = new e5.q(new byte[4]);
        hVar.peekFully(qVar.a, 0, 4);
        boolean zG = qVar.g();
        int iH = qVar.h(7);
        int iH2 = qVar.h(24) + 4;
        if (iH == 0) {
            aVar.a = i(hVar);
        } else {
            e5.h hVar2 = aVar.a;
            if (hVar2 != null) {
                if (iH == 3) {
                    aVar.a = hVar2.c(h(hVar, iH2));
                } else if (iH == 4) {
                    aVar.a = hVar2.d(k(hVar, iH2));
                } else if (iH == 6) {
                    aVar.a = hVar2.b(Collections.singletonList(f(hVar, iH2)));
                } else {
                    hVar.skipFully(iH2);
                }
            } else {
                throw new IllegalArgumentException();
            }
        }
        return zG;
    }
}
