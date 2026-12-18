package z4;

import com.google.android.exoplayer2.text.SubtitleDecoderException;
import e5.h0;
import e5.r;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: Mp4WebvttDecoder.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class b extends r4.c {
    public final r o;
    public final e.b p;

    public b() {
        super("Mp4WebvttDecoder");
        this.o = new r();
        this.p = new e.b();
    }

    public r4.e v(byte[] bArr, int i, boolean z) throws SubtitleDecoderException {
        this.o.J(bArr, i);
        ArrayList arrayList = new ArrayList();
        while (this.o.a() > 0) {
            if (this.o.a() < 8) {
                throw new SubtitleDecoderException("Incomplete Mp4Webvtt Top Level box header found.");
            }
            int iJ = this.o.j();
            if (this.o.j() == 1987343459) {
                arrayList.add(x(this.o, this.p, iJ - 8));
            } else {
                this.o.M(iJ - 8);
            }
        }
        return new c(arrayList);
    }

    public static r4.b x(r rVar, e.b bVar, int i) throws SubtitleDecoderException {
        bVar.g();
        while (i > 0) {
            if (i >= 8) {
                int iJ = rVar.j();
                int iJ2 = rVar.j();
                int i2 = iJ - 8;
                String strA = h0.A(rVar.a, rVar.c(), i2);
                rVar.M(i2);
                i = (i - 8) - i2;
                if (iJ2 == 1937011815) {
                    f.j(strA, bVar);
                } else if (iJ2 == 1885436268) {
                    f.k(null, strA.trim(), bVar, Collections.emptyList());
                }
            } else {
                throw new SubtitleDecoderException("Incomplete vtt cue box header found.");
            }
        }
        return bVar.a();
    }
}
