package com.facebook.video.heroplayer.exocustom;

import com.facebook.ads.androidx.media3.common.Metadata;
import com.facebook.ads.redexgen.X.lN;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Gk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C0407Gk {
    public final C4J A00 = new C4J(10);

    public final Metadata A00(lN lNVar, InterfaceC0425Hc interfaceC0425Hc) throws IOException {
        int tagLength = 0;
        Metadata metadataA0S = null;
        while (true) {
            try {
                lNVar.AG9(this.A00.A0l(), 0, 10);
                this.A00.A0f(0);
                if (this.A00.A0K() != 4801587) {
                    break;
                }
                this.A00.A0g(3);
                int iA0H = this.A00.A0H();
                int framesLength = iA0H + 10;
                if (metadataA0S == null) {
                    byte[] bArr = new byte[framesLength];
                    System.arraycopy(this.A00.A0l(), 0, bArr, 0, 10);
                    lNVar.AG9(bArr, 10, iA0H);
                    metadataA0S = new C02098i(interfaceC0425Hc).A0S(bArr, framesLength);
                } else {
                    lNVar.A3z(iA0H);
                }
                tagLength += framesLength;
            } catch (EOFException unused) {
            }
        }
        lNVar.AI1();
        lNVar.A3z(tagLength);
        return metadataA0S;
    }
}
