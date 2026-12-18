package com.facebook.ads.redexgen.exocustom;

import android.view.View;
import android.view.ViewGroup;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class YX extends View {

    @Nullable
    public YW A00;

    public YX(dL dLVar, YW yw) {
        super(dLVar);
        this.A00 = yw;
        setLayoutParams(new ViewGroup.LayoutParams(0, 0));
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        YW yw = this.A00;
    }
}
