package com.facebook.ads.redexgen.X;

import android.database.Observable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class QD extends Observable<QE> {
    public final void A00() {
        for (int size = this.mObservers.size() - 1; size >= 0; size--) {
            ((QE) this.mObservers.get(size)).A00();
        }
    }
}
