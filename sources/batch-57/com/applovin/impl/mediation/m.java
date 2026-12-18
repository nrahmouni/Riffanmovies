package com.applovin.impl.mediation;

import com.applovin.impl.g4;
import com.applovin.impl.q4;
import com.applovin.impl.r4;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxError;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class m implements g4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MediationServiceImpl f159a;
    public final /* synthetic */ long b;
    public final /* synthetic */ h c;
    public final /* synthetic */ String d;
    public final /* synthetic */ r4 e;
    public final /* synthetic */ MaxAdFormat f;
    public final /* synthetic */ q4.a g;

    public /* synthetic */ m(MediationServiceImpl mediationServiceImpl, long j, h hVar, String str, r4 r4Var, MaxAdFormat maxAdFormat, q4.a aVar) {
        this.f159a = mediationServiceImpl;
        this.b = j;
        this.c = hVar;
        this.d = str;
        this.e = r4Var;
        this.f = maxAdFormat;
        this.g = aVar;
    }

    public final void a(boolean z, Object obj, Object obj2) {
        MediationServiceImpl.h(this.f159a, this.b, this.c, this.d, this.e, this.f, this.g, z, (String) obj, (MaxError) obj2);
    }
}
