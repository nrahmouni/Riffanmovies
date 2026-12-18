package com.applovin.impl;

import android.view.View;
import java.util.List;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class ld implements Runnable {
    public final /* synthetic */ s3 a;
    public final /* synthetic */ View b;
    public final /* synthetic */ List c;

    public /* synthetic */ ld(s3 s3Var, View view, List list) {
        this.a = s3Var;
        this.b = view;
        this.c = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s3.b(this.a, this.b, this.c);
    }
}
