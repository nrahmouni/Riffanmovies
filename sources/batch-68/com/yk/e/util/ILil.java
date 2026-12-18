package com.yk.e.util;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: compiled from: MainPreloadService.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class ILil implements IL1Iii.ILil {
    public final /* synthetic */ Context IL1Iii;
    public final /* synthetic */ int ILil;

    public final void ILil() {
    }

    public ILil(Activity activity, int i) {
        this.IL1Iii = activity;
        this.ILil = i;
    }

    public final void IL1Iii() {
        Intent intent = new Intent(this.IL1Iii, (Class<?>) MainPreloadService.class);
        intent.putExtra("period", this.ILil);
        this.IL1Iii.startService(intent);
    }
}
