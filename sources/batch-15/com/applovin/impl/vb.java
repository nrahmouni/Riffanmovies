package com.applovin.impl;

import android.content.SharedPreferences;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class vb implements Runnable {
    public final /* synthetic */ SharedPreferences.Editor a;

    public /* synthetic */ vb(SharedPreferences.Editor editor) {
        this.a = editor;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.commit();
    }
}
