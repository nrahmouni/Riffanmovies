package com.fyber.inneractive.sdk.ignite;

import android.content.Context;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class l extends h0.a {
    public l(Context context, k kVar, com.fyber.inneractive.sdk.ignite.events.wrappers.a aVar, boolean z, boolean z2, boolean z3, h hVar) {
        j0.f iVar;
        super(kVar, aVar);
        j0.e eVar = new j0.e(context);
        if (z && z2) {
            iVar = new j0.h(new j0.g(eVar, hVar), true, z3, hVar, this);
        } else if (z) {
            iVar = new j0.h(eVar, false, z3, hVar, this);
        } else if (z2) {
            iVar = new j0.g(eVar, hVar);
        } else {
            iVar = new j0.i(eVar, hVar);
        }
        this.a = iVar;
    }
}
