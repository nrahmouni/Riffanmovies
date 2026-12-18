package com.facebook.ads.redexgen.exocustom;

import android.content.DialogInterface;
import com.facebook.ads.redexgen.X.Om;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class Xb implements DialogInterface.OnClickListener {
    public final /* synthetic */ Om A00;

    public Xb(Om om) {
        this.A00 = om;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        dialogInterface.cancel();
    }
}
