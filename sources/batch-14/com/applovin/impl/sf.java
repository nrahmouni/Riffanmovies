package com.applovin.impl;

import org.json.JSONObject;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class sf implements Runnable {
    public final /* synthetic */ z1 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f254b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y1 f255c;
    public final /* synthetic */ JSONObject d;

    public /* synthetic */ sf(z1 z1Var, String str, y1 y1Var, JSONObject jSONObject) {
        this.a = z1Var;
        this.f254b = str;
        this.f255c = y1Var;
        this.d = jSONObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        z1.b(this.a, this.f254b, this.f255c, this.d);
    }
}
