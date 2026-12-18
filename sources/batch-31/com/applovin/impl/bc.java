package com.applovin.impl;

import android.content.DialogInterface;
import android.net.Uri;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class bc implements DialogInterface.OnClickListener {
    public final /* synthetic */ Uri a;

    public /* synthetic */ bc(Uri uri) {
        this.a = uri;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        p0.c(this.a, dialogInterface, i);
    }
}
