package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.L9;
import java.io.ByteArrayInputStream;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class jK implements L9 {
    public ByteArrayInputStream A00;
    public final byte[] A01;

    public jK(byte[] bArr) {
        this.A01 = bArr;
    }

    public final void AFz(int i) throws jJ {
        this.A00 = new ByteArrayInputStream(this.A01);
        this.A00.skip(i);
    }

    public final void close() throws jJ {
    }

    public final int length() throws jJ {
        return this.A01.length;
    }

    public final int read(byte[] bArr) throws jJ {
        return this.A00.read(bArr, 0, bArr.length);
    }
}
