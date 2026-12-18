package com.applovin.impl;

import android.content.DialogInterface;
import android.net.Uri;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class ac implements DialogInterface.OnClickListener {
    public final /* synthetic */ p0 a;
    public final /* synthetic */ Uri b;

    public /* synthetic */ ac(p0 p0Var, Uri uri) {
        this.a = p0Var;
        this.b = uri;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        p0.d(this.a, this.b, dialogInterface, i);
    }
}
