package com.applovin.impl.sdk;

import java.util.Map;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class y implements Runnable {
    public final /* synthetic */ EventServiceImpl a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f250b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Map f251c;
    public final /* synthetic */ Map d;

    public /* synthetic */ y(EventServiceImpl eventServiceImpl, String str, Map map, Map map2) {
        this.a = eventServiceImpl;
        this.f250b = str;
        this.f251c = map;
        this.d = map2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EventServiceImpl.b(this.a, this.f250b, this.f251c, this.d);
    }
}
