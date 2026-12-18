package com.ironsource;

import com.unity3d.mediation.LevelPlay;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class qp implements dg, dg.a {
    private final i8 a;
    private final oa b;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[m8.values().length];
            try {
                iArr[m8.Delivery.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[m8.Pacing.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[m8.ShowCount.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public qp() {
        this(null, null, 3, null);
    }

    public qp(i8 i8Var, oa oaVar) {
        wh.p.g(i8Var, "cappingService");
        wh.p.g(oaVar, "deliveryHandler");
        this.a = i8Var;
        this.b = oaVar;
    }

    public /* synthetic */ qp(i8 i8Var, oa oaVar, int i, wh.i iVar) {
        this((i & 1) != 0 ? new i8(null, null, null, 7, null) : i8Var, (i & 2) != 0 ? new oa() : oaVar);
    }

    public synchronized k8 a(String str, LevelPlay.AdFormat adFormat) {
        wh.p.g(str, wp.d);
        wh.p.g(adFormat, "adFormat");
        String strA = new vp(str, adFormat).a();
        k8 k8VarA = this.b.a(strA);
        if (k8VarA.d()) {
            return k8VarA;
        }
        return this.a.a(strA);
    }

    public synchronized Object a(String str, LevelPlay.AdFormat adFormat, m8 m8Var, hf hfVar) {
        Object objA;
        wh.p.g(str, wp.d);
        wh.p.g(adFormat, "adFormat");
        wh.p.g(m8Var, "cappingType");
        wh.p.g(hfVar, "cappingConfig");
        String strA = new vp(str, adFormat).a();
        int i = a.a[m8Var.ordinal()];
        if (i != 1) {
            if (i != 2 && i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            objA = this.a.a(strA, m8Var, hfVar);
        } else {
            objA = this.b.a(strA, m8Var, hfVar);
        }
        return objA;
    }

    public synchronized void b(String str, LevelPlay.AdFormat adFormat) {
        wh.p.g(str, wp.d);
        wh.p.g(adFormat, "adFormat");
        String strA = new vp(str, adFormat).a();
        if (!this.b.a(strA).d()) {
            this.a.b(strA);
        }
    }
}
