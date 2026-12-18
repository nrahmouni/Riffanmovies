package com.ironsource;

import android.content.Context;
import com.ironsource.environment.ContextProvider;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class i8 implements jf, jf.a {
    private final dp a;
    private final rt b;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[m8.values().length];
            try {
                iArr[m8.Pacing.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[m8.ShowCount.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[m8.Delivery.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public i8() {
        this(null, null, null, 7, null);
    }

    public i8(p9 p9Var, cg cgVar, ii iiVar) {
        wh.p.g(p9Var, "currentTimeProvider");
        wh.p.g(cgVar, "pacingDataRepository");
        wh.p.g(iiVar, "showCountDataRepository");
        this.a = new dp(p9Var, cgVar);
        this.b = new rt(p9Var, iiVar);
    }

    public /* synthetic */ i8(p9 p9Var, cg cgVar, ii iiVar, int i, wh.i iVar) {
        p9Var = (i & 1) != 0 ? new p9.a() : p9Var;
        if ((i & 2) != 0) {
            Context applicationContext = ContextProvider.getInstance().getApplicationContext();
            wh.p.f(applicationContext, "getInstance().applicationContext");
            cgVar = new ep(new mt(applicationContext, "pacing_service", null, 4, null));
        }
        if ((i & 4) != 0) {
            Context applicationContext2 = ContextProvider.getInstance().getApplicationContext();
            wh.p.f(applicationContext2, "getInstance().applicationContext");
            iiVar = new pt(new mt(applicationContext2, "capping_service", null, 4, null));
        }
        this(p9Var, cgVar, iiVar);
    }

    @Override // com.ironsource.jf
    public synchronized k8 a(String str) {
        wh.p.g(str, "identifier");
        k8 k8VarA = this.a.a(str);
        if (k8VarA.d()) {
            return k8VarA;
        }
        return this.b.a(str);
    }

    @Override // com.ironsource.jf.a
    public synchronized Object a(String str, m8 m8Var, hf hfVar) {
        Object objA;
        wh.p.g(str, "identifier");
        wh.p.g(m8Var, "cappingType");
        wh.p.g(hfVar, "cappingConfig");
        int i = a.a[m8Var.ordinal()];
        if (i == 1) {
            objA = this.a.a(str, m8Var, hfVar);
        } else if (i == 2) {
            objA = this.b.a(str, m8Var, hfVar);
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            Result.a aVar = Result.Companion;
            objA = Result.constructor-impl(ih.s.a);
        }
        return objA;
    }

    @Override // com.ironsource.jf.a
    public synchronized void b(String str) {
        wh.p.g(str, "identifier");
        this.a.b(str);
        this.b.b(str);
    }
}
