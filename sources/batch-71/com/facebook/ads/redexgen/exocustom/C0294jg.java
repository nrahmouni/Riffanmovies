package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.4R;
import com.facebook.ads.redexgen.X.GQ;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.jg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C0294jg extends GQ {
    public C0294jg(4R r18, long j, long j2) {
        super(new lU(), new C0295jh(r18, null), j, 0L, j + 1, 0L, j2, 188L, 1000);
    }

    public static int A00(byte[] bArr, int i) {
        return ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8) | (bArr[i + 3] & 255);
    }
}
