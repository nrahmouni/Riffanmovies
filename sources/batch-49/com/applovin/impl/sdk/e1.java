package com.applovin.impl.sdk;

import android.view.InputEvent;
import java.util.List;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class e1 implements Runnable {
    public final /* synthetic */ r a;
    public final /* synthetic */ List b;
    public final /* synthetic */ InputEvent c;

    public /* synthetic */ e1(r rVar, List list, InputEvent inputEvent) {
        this.a = rVar;
        this.b = list;
        this.c = inputEvent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r.d(this.a, this.b, this.c);
    }
}
