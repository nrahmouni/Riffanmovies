package com.ironsource;

import android.app.Activity;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class gd implements i0 {
    private final Activity a;

    public gd(Activity activity) {
        wh.p.g(activity, "activity");
        this.a = activity;
    }

    @Override // com.ironsource.i0
    public void a(ed edVar) {
        wh.p.g(edVar, "fullscreenAdInstance");
        edVar.a(this.a);
    }
}
