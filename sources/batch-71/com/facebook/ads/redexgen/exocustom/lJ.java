package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.3M;
import com.facebook.ads.redexgen.X.4a;
import com.facebook.ads.redexgen.X.Gv;
import com.facebook.ads.redexgen.X.Gw;
import com.facebook.ads.redexgen.X.Gx;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class lJ implements Gw {
    public final long A00;
    public final boolean A01;
    public final long[] A02;
    public final long[] A03;

    public lJ(long[] jArr, long[] jArr2, long j) {
        3M.A07(jArr.length == jArr2.length);
        int length = jArr2.length;
        this.A01 = length > 0;
        if (this.A01 && jArr2[0] > 0) {
            int length2 = length + 1;
            this.A02 = new long[length2];
            int length3 = length + 1;
            this.A03 = new long[length3];
            System.arraycopy(jArr, 0, this.A02, 1, length);
            System.arraycopy(jArr2, 0, this.A03, 1, length);
        } else {
            this.A02 = jArr;
            this.A03 = jArr2;
        }
        this.A00 = j;
    }

    public final long A7l() {
        return this.A00;
    }

    public final Gv A8t(long j) {
        if (!this.A01) {
            return new Gv(Gx.A04);
        }
        int iA0L = 4a.A0L(this.A03, j, true, true);
        Gx gx = new Gx(this.A03[iA0L], this.A02[iA0L]);
        if (gx.A01 != j) {
            int targetIndex = this.A03.length;
            if (iA0L != targetIndex - 1) {
                int targetIndex2 = iA0L + 1;
                long j2 = this.A03[targetIndex2];
                int targetIndex3 = iA0L + 1;
                Gx rightSeekPoint = new Gx(j2, this.A02[targetIndex3]);
                return new Gv(gx, rightSeekPoint);
            }
        }
        return new Gv(gx);
    }

    public final boolean AAa() {
        return this.A01;
    }
}
