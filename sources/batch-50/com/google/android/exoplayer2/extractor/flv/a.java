package com.google.android.exoplayer2.extractor.flv;

import android.util.Pair;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import e5.c;
import e5.r;
import java.util.Collections;
import o3.u;

/* JADX INFO: compiled from: AudioTagPayloadReader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class a extends TagPayloadReader {
    public static final int[] e = {5512, 11025, 22050, 44100};
    public boolean b;
    public boolean c;
    public int d;

    public boolean b(r rVar) throws TagPayloadReader.UnsupportedFormatException {
        if (this.b) {
            rVar.M(1);
        } else {
            int iY = rVar.y();
            int i = (iY >> 4) & 15;
            this.d = i;
            if (i == 2) {
                ((TagPayloadReader) this).a.a(Format.p(null, "audio/mpeg", null, -1, -1, 1, e[(iY >> 2) & 3], null, null, 0, null));
                this.c = true;
            } else if (i == 7 || i == 8) {
                ((TagPayloadReader) this).a.a(Format.o(null, i == 7 ? "audio/g711-alaw" : "audio/g711-mlaw", null, -1, -1, 1, 8000, -1, null, null, 0, null));
                this.c = true;
            } else if (i != 10) {
                throw new TagPayloadReader.UnsupportedFormatException("Audio format not supported: " + this.d);
            }
            this.b = true;
        }
        return true;
    }

    public boolean c(r rVar, long j) throws ParserException {
        if (this.d == 2) {
            int iA = rVar.a();
            ((TagPayloadReader) this).a.d(rVar, iA);
            ((TagPayloadReader) this).a.c(j, 1, iA, 0, null);
            return true;
        }
        int iY = rVar.y();
        if (iY != 0 || this.c) {
            if (this.d == 10 && iY != 1) {
                return false;
            }
            int iA2 = rVar.a();
            ((TagPayloadReader) this).a.d(rVar, iA2);
            ((TagPayloadReader) this).a.c(j, 1, iA2, 0, null);
            return true;
        }
        int iA3 = rVar.a();
        byte[] bArr = new byte[iA3];
        rVar.h(bArr, 0, iA3);
        Pair pairJ = c.j(bArr);
        ((TagPayloadReader) this).a.a(Format.p(null, "audio/mp4a-latm", null, -1, -1, ((Integer) pairJ.second).intValue(), ((Integer) pairJ.first).intValue(), Collections.singletonList(bArr), null, 0, null));
        this.c = true;
        return false;
    }

    public a(u uVar) {
        super(uVar);
    }
}
