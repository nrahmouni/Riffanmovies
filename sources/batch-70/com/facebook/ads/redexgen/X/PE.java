package com.facebook.ads.redexgen.X;

import android.database.DataSetObserver;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class PE extends DataSetObserver {
    public final /* synthetic */ PH A00;

    public PE(PH ph) {
        this.A00 = ph;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        this.A00.A0e();
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        this.A00.A0e();
    }
}
