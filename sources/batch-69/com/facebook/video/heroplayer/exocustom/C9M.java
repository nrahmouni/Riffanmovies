package com.facebook.video.heroplayer.exocustom;

import com.facebook.ads.redexgen.X.mt;
import com.facebook.ads.redexgen.X.ob;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9M, reason: invalid class name */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class C9M implements AnonymousClass39 {
    public final C9J A00;
    public final mt A01;
    public final AnonymousClass38[] A02;

    public C9M(AnonymousClass38... anonymousClass38Arr) {
        this(anonymousClass38Arr, new C9J(), new mt());
    }

    public C9M(AnonymousClass38[] anonymousClass38Arr, C9J c9j, mt mtVar) {
        this.A02 = new AnonymousClass38[anonymousClass38Arr.length + 2];
        System.arraycopy(anonymousClass38Arr, 0, this.A02, 0, anonymousClass38Arr.length);
        this.A00 = c9j;
        this.A01 = mtVar;
        this.A02[anonymousClass38Arr.length] = c9j;
        this.A02[anonymousClass38Arr.length + 1] = mtVar;
    }

    @Override // com.facebook.video.heroplayer.exocustom.AnonymousClass39
    public final ob A47(ob obVar) {
        this.A01.A02(obVar.A01);
        this.A01.A01(obVar.A00);
        return obVar;
    }

    @Override // com.facebook.video.heroplayer.exocustom.AnonymousClass39
    public final boolean A48(boolean z) {
        this.A00.A0D(z);
        return z;
    }

    @Override // com.facebook.video.heroplayer.exocustom.AnonymousClass39
    public final AnonymousClass38[] A6r() {
        return this.A02;
    }

    @Override // com.facebook.video.heroplayer.exocustom.AnonymousClass39
    public final long A8M(long j) {
        return this.A01.A00(j);
    }

    @Override // com.facebook.video.heroplayer.exocustom.AnonymousClass39
    public final long A90() {
        return this.A00.A0C();
    }
}
