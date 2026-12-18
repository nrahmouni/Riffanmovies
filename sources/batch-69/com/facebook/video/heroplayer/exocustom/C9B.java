package com.facebook.video.heroplayer.exocustom;

import android.net.Uri;
import com.facebook.ads.redexgen.X.nl;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9B, reason: invalid class name */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C9B implements nl {
    public int A00;
    public final int A01;
    public final nl A02;
    public final CD A03;
    public final byte[] A04;

    public C9B(nl nlVar, int i, CD cd) {
        C3M.A07(i > 0);
        this.A02 = nlVar;
        this.A01 = i;
        this.A03 = cd;
        this.A04 = new byte[1];
        this.A00 = i;
    }

    private boolean A00() throws IOException {
        int bytesRead = this.A02.read(this.A04, 0, 1);
        if (bytesRead == -1) {
            return false;
        }
        int bytesRead2 = this.A04[0];
        int metadataLength = (bytesRead2 & 255) << 4;
        if (metadataLength == 0) {
            return true;
        }
        int i = 0;
        int i2 = metadataLength;
        byte[] bArr = new byte[metadataLength];
        while (i2 > 0) {
            int bytesRead3 = this.A02.read(bArr, i, i2);
            if (bytesRead3 == -1) {
                return false;
            }
            i += bytesRead3;
            i2 -= bytesRead3;
        }
        while (metadataLength > 0) {
            int bytesRead4 = metadataLength - 1;
            if (bArr[bytesRead4] != 0) {
                break;
            }
            metadataLength--;
        }
        if (metadataLength > 0) {
            this.A03.ADR(new C4J(bArr, metadataLength));
        }
        return true;
    }

    public final void A3v(C5H c5h) {
        C3M.A01(c5h);
        this.A02.A3v(c5h);
    }

    public final Map<String, List<String>> A8l() {
        return this.A02.A8l();
    }

    public final Uri A9H() {
        return this.A02.A9H();
    }

    public final long AFy(AnonymousClass56 anonymousClass56) {
        throw new UnsupportedOperationException();
    }

    public final void close() {
        throw new UnsupportedOperationException();
    }

    @Override // com.facebook.video.heroplayer.exocustom.AnonymousClass20
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        if (this.A00 == 0) {
            if (!A00()) {
                return -1;
            }
            this.A00 = this.A01;
        }
        int i3 = this.A02.read(bArr, i, Math.min(this.A00, i2));
        if (i3 != -1) {
            int bytesRead = this.A00;
            this.A00 = bytesRead - i3;
        }
        return i3;
    }
}
