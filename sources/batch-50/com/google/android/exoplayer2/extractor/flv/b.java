package com.google.android.exoplayer2.extractor.flv;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import e5.o;
import e5.r;
import o3.u;

/* JADX INFO: compiled from: VideoTagPayloadReader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class b extends TagPayloadReader {
    public final r b;
    public final r c;
    public int d;
    public boolean e;
    public boolean f;
    public int g;

    public boolean c(r rVar, long j) throws ParserException {
        int iY = rVar.y();
        long jK = j + (((long) rVar.k()) * 1000);
        if (iY == 0 && !this.e) {
            r rVar2 = new r(new byte[rVar.a()]);
            rVar.h(rVar2.a, 0, rVar.a());
            f5.a aVarB = f5.a.b(rVar2);
            this.d = aVarB.b;
            ((TagPayloadReader) this).a.a(Format.B(null, "video/avc", null, -1, -1, aVarB.c, aVarB.d, -1.0f, aVarB.a, -1, aVarB.e, null));
            this.e = true;
            return false;
        }
        if (iY != 1 || !this.e) {
            return false;
        }
        int i = this.g == 1 ? 1 : 0;
        if (!this.f && i == 0) {
            return false;
        }
        byte[] bArr = this.c.a;
        bArr[0] = 0;
        bArr[1] = 0;
        bArr[2] = 0;
        int i2 = 4 - this.d;
        int i3 = 0;
        while (rVar.a() > 0) {
            rVar.h(this.c.a, i2, this.d);
            this.c.L(0);
            int iC = this.c.C();
            this.b.L(0);
            ((TagPayloadReader) this).a.d(this.b, 4);
            ((TagPayloadReader) this).a.d(rVar, iC);
            i3 = i3 + 4 + iC;
        }
        ((TagPayloadReader) this).a.c(jK, i, i3, 0, null);
        this.f = true;
        return true;
    }

    public b(u uVar) {
        super(uVar);
        this.b = new r(o.a);
        this.c = new r(4);
    }

    public boolean b(r rVar) throws TagPayloadReader.UnsupportedFormatException {
        int iY = rVar.y();
        int i = (iY >> 4) & 15;
        int i2 = iY & 15;
        if (i2 == 7) {
            this.g = i;
            if (i != 5) {
                return true;
            }
            return false;
        }
        throw new TagPayloadReader.UnsupportedFormatException("Video format not supported: " + i2);
    }
}
