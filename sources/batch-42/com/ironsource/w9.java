package com.ironsource;

import android.content.Context;
import com.ironsource.mediationsdk.logger.IronLog;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class w9 implements hi, gi {
    private final qf a;

    public w9() {
        this(null, 1, null);
    }

    public w9(qf qfVar) {
        wh.p.g(qfVar, "sharedSignalsStorageFactory");
        this.a = qfVar;
    }

    public /* synthetic */ w9(qf qfVar, int i, wh.i iVar) {
        this((i & 1) != 0 ? new z9() : qfVar);
    }

    @Override // com.ironsource.hi
    public String a(Context context, v9 v9Var, String str) {
        wh.p.g(context, "context");
        wh.p.g(v9Var, "source");
        wh.p.g(str, "key");
        ba baVarA = this.a.a(context, v9Var);
        if (baVarA != null) {
            return ba.a(baVarA, str, null, 2, null);
        }
        IronLog.INTERNAL.error("Shared storage does not exist for source: " + v9Var);
        return null;
    }

    @Override // com.ironsource.gi
    public void a(Context context, v9 v9Var, String str, String str2) {
        ih.s sVar;
        wh.p.g(context, "context");
        wh.p.g(v9Var, "source");
        wh.p.g(str, "key");
        wh.p.g(str2, "value");
        ba baVarA = this.a.a(context, v9Var);
        if (baVarA != null) {
            baVarA.a(str, str2);
            sVar = ih.s.a;
        } else {
            sVar = null;
        }
        if (sVar == null) {
            IronLog.INTERNAL.error("Shared storage does not exist for source: " + v9Var);
        }
    }
}
