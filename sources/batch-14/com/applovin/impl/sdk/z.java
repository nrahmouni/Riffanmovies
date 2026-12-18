package com.applovin.impl.sdk;

import java.util.Map;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class z implements Runnable {
    public final /* synthetic */ EventServiceImpl a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f252b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Map f253c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ z(EventServiceImpl eventServiceImpl, String str, Map map, boolean z) {
        this.a = eventServiceImpl;
        this.f252b = str;
        this.f253c = map;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EventServiceImpl.a(this.a, this.f252b, this.f253c, this.d);
    }
}
