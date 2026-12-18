package com.ironsource;

import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class s00 implements Runnable {
    public final /* synthetic */ o5 a;
    public final /* synthetic */ c0 b;
    public final /* synthetic */ hw c;
    public final /* synthetic */ List d;
    public final /* synthetic */ Map e;
    public final /* synthetic */ String f;
    public final /* synthetic */ l5 g;
    public final /* synthetic */ JSONObject h;
    public final /* synthetic */ JSONObject i;
    public final /* synthetic */ int j;
    public final /* synthetic */ long k;
    public final /* synthetic */ int l;
    public final /* synthetic */ String m;

    public /* synthetic */ s00(o5 o5Var, c0 c0Var, hw hwVar, List list, Map map, String str, l5 l5Var, JSONObject jSONObject, JSONObject jSONObject2, int i, long j, int i2, String str2) {
        this.a = o5Var;
        this.b = c0Var;
        this.c = hwVar;
        this.d = list;
        this.e = map;
        this.f = str;
        this.g = l5Var;
        this.h = jSONObject;
        this.i = jSONObject2;
        this.j = i;
        this.k = j;
        this.l = i2;
        this.m = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o5.a.c(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m);
    }
}
