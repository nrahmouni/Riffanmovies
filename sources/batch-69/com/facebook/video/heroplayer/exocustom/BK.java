package com.facebook.video.heroplayer.exocustom;

import com.facebook.ads.redexgen.X.jG;
import com.facebook.ads.redexgen.X.jH;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class BK implements jG {
    public final /* synthetic */ BZ A00;

    public BK(final BZ val$separatorMatcher) {
        this.A00 = val$separatorMatcher;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.facebook.ads.redexgen.X.1o] */
    /* JADX INFO: renamed from: A00, reason: from bridge method before code generation */
    public final C00391o AAc(final jH splitter, final CharSequence toSplit) {
        return new BJ(splitter, toSplit) { // from class: com.facebook.ads.redexgen.X.1o
            @Override // com.facebook.video.heroplayer.exocustom.BJ
            public final int A04(int separatorPosition) {
                return separatorPosition + 1;
            }

            @Override // com.facebook.video.heroplayer.exocustom.BJ
            public final int A05(int start) {
                return this.A00.A00.A08(this.A03, start);
            }
        };
    }
}
