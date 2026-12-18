package com.ironsource.sdk.controller;

import android.content.Context;
import com.ironsource.d9;
import com.ironsource.db;
import com.ironsource.ta;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class x implements Runnable {
    public final /* synthetic */ e a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ d9 c;
    public final /* synthetic */ ta d;
    public final /* synthetic */ int e;
    public final /* synthetic */ db f;
    public final /* synthetic */ String g;
    public final /* synthetic */ String h;
    public final /* synthetic */ String i;

    public /* synthetic */ x(e eVar, Context context, d9 d9Var, ta taVar, int i, db dbVar, String str, String str2, String str3) {
        this.a = eVar;
        this.b = context;
        this.c = d9Var;
        this.d = taVar;
        this.e = i;
        this.f = dbVar;
        this.g = str;
        this.h = str2;
        this.i = str3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e.b(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i);
    }
}
