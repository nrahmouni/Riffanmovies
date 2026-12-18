package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.config.VersionInfo;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class on {
    public static final a e = new a(null);
    private static volatile on f;
    private gq a;
    private final AtomicBoolean b;
    private String c;
    private r8 d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }

        public final c3 a(IronSource.AD_UNIT ad_unit) {
            wh.p.g(ad_unit, "adFormat");
            on onVar = on.f;
            r8 r8VarB = onVar != null ? onVar.b() : null;
            on onVar2 = on.f;
            gq gqVarE = onVar2 != null ? onVar2.e() : null;
            return (r8VarB == null || gqVarE == null) ? new hb() : new q7(r8VarB, gqVarE, ad_unit);
        }

        public final on a() {
            on onVar = on.f;
            if (onVar == null) {
                synchronized (this) {
                    onVar = on.f;
                    if (onVar == null) {
                        onVar = new on(null);
                        on.f = onVar;
                    }
                }
            }
            return onVar;
        }
    }

    private on() {
        this.b = new AtomicBoolean(false);
        this.c = VersionInfo.MAVEN_GROUP;
    }

    public /* synthetic */ on(wh.i iVar) {
        this();
    }

    public static final on d() {
        return e.a();
    }

    public final void a(gq gqVar) {
        this.a = gqVar;
    }

    public final void a(r8 r8Var) {
        this.d = r8Var;
    }

    public final void a(String str) {
        wh.p.g(str, "<set-?>");
        this.c = str;
    }

    public final r8 b() {
        return this.d;
    }

    public final AtomicBoolean c() {
        return this.b;
    }

    public final gq e() {
        return this.a;
    }

    public final String f() {
        return this.c;
    }

    public final void g() {
        this.b.set(true);
    }
}
