package y3;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ParserException;
import e5.h0;
import e5.k;
import e5.r;
import java.io.IOException;
import o3.h;

/* JADX INFO: compiled from: WavHeaderReader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class d {

    /* JADX INFO: compiled from: WavHeaderReader.java */
    public static final class a {
        public final int a;
        public final long b;

        public static a a(h hVar, r rVar) throws InterruptedException, IOException {
            hVar.peekFully(rVar.a, 0, 8);
            rVar.L(0);
            return new a(rVar.j(), rVar.o());
        }

        public a(int i, long j) {
            this.a = i;
            this.b = j;
        }
    }

    @Nullable
    public static c a(h hVar) throws InterruptedException, IOException {
        boolean z;
        byte[] bArr;
        e5.a.e(hVar);
        r rVar = new r(16);
        if (a.a(hVar, rVar).a != 1380533830) {
            return null;
        }
        hVar.peekFully(rVar.a, 0, 4);
        rVar.L(0);
        int iJ = rVar.j();
        if (iJ != 1463899717) {
            k.c("WavHeaderReader", "Unsupported RIFF format: " + iJ);
            return null;
        }
        a aVarA = a.a(hVar, rVar);
        while (aVarA.a != 1718449184) {
            hVar.advancePeekPosition((int) aVarA.b);
            aVarA = a.a(hVar, rVar);
        }
        if (aVarA.b >= 16) {
            z = true;
        } else {
            z = false;
        }
        e5.a.f(z);
        hVar.peekFully(rVar.a, 0, 16);
        rVar.L(0);
        int iQ = rVar.q();
        int iQ2 = rVar.q();
        int iP = rVar.p();
        int iP2 = rVar.p();
        int iQ3 = rVar.q();
        int iQ4 = rVar.q();
        int i = ((int) aVarA.b) - 16;
        if (i > 0) {
            byte[] bArr2 = new byte[i];
            hVar.peekFully(bArr2, 0, i);
            bArr = bArr2;
        } else {
            bArr = h0.f;
        }
        return new c(iQ, iQ2, iP, iP2, iQ3, iQ4, bArr);
    }

    public static Pair<Long, Long> b(h hVar) throws InterruptedException, IOException {
        e5.a.e(hVar);
        hVar.resetPeekPosition();
        r rVar = new r(8);
        a aVarA = a.a(hVar, rVar);
        while (true) {
            int i = aVarA.a;
            if (i != 1684108385) {
                if (i != 1380533830 && i != 1718449184) {
                    k.h("WavHeaderReader", "Ignoring unknown WAV chunk: " + aVarA.a);
                }
                long j = aVarA.b + 8;
                if (aVarA.a == 1380533830) {
                    j = 12;
                }
                if (j <= 2147483647L) {
                    hVar.skipFully((int) j);
                    aVarA = a.a(hVar, rVar);
                } else {
                    throw new ParserException("Chunk is too large (~2GB+) to skip; id: " + aVarA.a);
                }
            } else {
                hVar.skipFully(8);
                long position = hVar.getPosition();
                long j2 = aVarA.b + position;
                long length = hVar.getLength();
                if (length != -1 && j2 > length) {
                    k.h("WavHeaderReader", "Data exceeds input length: " + j2 + ", " + length);
                    j2 = length;
                }
                return Pair.create(Long.valueOf(position), Long.valueOf(j2));
            }
        }
    }
}
