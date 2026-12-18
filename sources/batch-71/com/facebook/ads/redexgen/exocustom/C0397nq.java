package com.facebook.ads.redexgen.exocustom;

import android.os.Handler;
import android.os.Message;
import com.facebook.ads.redexgen.X.3M;
import com.facebook.ads.redexgen.X.3u;
import com.facebook.ads.redexgen.X.4P;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.nq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C0397nq implements 3u {
    public Message A00;
    public C0396np A01;

    public C0397nq() {
    }

    public /* synthetic */ C0397nq(4P r1) {
        this();
    }

    private void A00() {
        this.A00 = null;
        this.A01 = null;
        C0396np.A01(this);
    }

    public final C0397nq A01(Message message, C0396np c0396np) {
        this.A00 = message;
        this.A01 = c0396np;
        return this;
    }

    public final void A02() {
        ((Message) 3M.A01(this.A00)).sendToTarget();
        A00();
    }

    public final boolean A03(Handler handler) {
        boolean success = handler.sendMessageAtFrontOfQueue((Message) 3M.A01(this.A00));
        A00();
        return success;
    }
}
