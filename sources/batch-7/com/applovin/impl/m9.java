package com.applovin.impl;

import android.content.DialogInterface;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class m9 implements DialogInterface.OnClickListener {
    public final /* synthetic */ f3 a;

    public /* synthetic */ m9(f3 f3Var) {
        this.a = f3Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        f3.a(this.a, dialogInterface, i);
    }
}
