package com.facebook.ads.redexgen.exocustom;

import android.content.Context;
import com.facebook.ads.redexgen.X.4w;
import com.facebook.ads.redexgen.X.5H;
import com.facebook.ads.redexgen.X.9j;
import com.facebook.ads.redexgen.X.9k;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.nk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
@Deprecated
public final class C0391nk implements 4w {
    public final Context A00;
    public final 4w A01;
    public final 5H A02;

    public C0391nk(Context context, 5H r3, 4w r4) {
        this.A00 = context.getApplicationContext();
        this.A02 = r3;
        this.A01 = r4;
    }

    public C0391nk(Context context, String str, 5H r4) {
        this(context, r4, new 9j().A01(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A00, reason: from bridge method before code generation */
    public final 9k A5A() {
        9k r1 = new 9k(this.A00, this.A01.A5A());
        if (this.A02 != null) {
            r1.A3v(this.A02);
        }
        return r1;
    }
}
