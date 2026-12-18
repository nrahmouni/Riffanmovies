package com.apm.insight.runtime.a;

import android.content.Context;
import com.apm.insight.CrashType;
import com.apm.insight.entity.Header;

/* JADX INFO: compiled from: LaunchCrashAssembly.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
final class k extends c {
    public k(Context context, b bVar, d dVar) {
        super(CrashType.LAUNCH, context, bVar, dVar);
    }

    @Override // com.apm.insight.runtime.a.c
    public final com.apm.insight.entity.a a(int i, com.apm.insight.entity.a aVar) {
        com.apm.insight.entity.a aVarA = super.a(i, aVar);
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 5) {
                        Header.b(aVarA.d());
                    }
                } else {
                    Header.a(aVarA.d());
                    try {
                        aVarA.d().f().put("launch_did", com.apm.insight.i.a.a(this.f28b));
                    } catch (Throwable unused) {
                    }
                }
            } else {
                Header headerD = aVarA.d();
                headerD.d();
                headerD.e();
            }
        } else {
            Header headerA = Header.a(this.f28b);
            headerA.c();
            aVarA.a(headerA);
            com.apm.insight.a.a(aVarA, headerA, this.a);
        }
        return aVarA;
    }
}
