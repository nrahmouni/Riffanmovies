package com.vungle.ads.internal;

import android.content.Context;
import ih.h;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final /* synthetic */ class b implements Runnable {
    public final /* synthetic */ Context a;
    public final /* synthetic */ String b;
    public final /* synthetic */ VungleInitializer c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f100d;

    public /* synthetic */ b(Context context, String str, VungleInitializer vungleInitializer, h hVar) {
        this.a = context;
        this.b = str;
        this.c = vungleInitializer;
        this.f100d = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        VungleInitializer.b(this.a, this.b, this.c, this.f100d);
    }
}
