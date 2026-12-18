package com.applovin.impl;

import android.text.TextUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class z5 extends w4 implements m0.e {
    private final com.applovin.impl.sdk.network.a g;
    private final m0.e h;
    private r5.b i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private l4 f53j;
    private l4 k;
    public m0.b l;

    public class a implements m0.e {
        public final /* synthetic */ com.applovin.impl.sdk.k a;

        public void a(String str, Object obj, int i) {
            z5.this.g.a(0);
            z5.this.a(str, obj, i);
        }

        public a(com.applovin.impl.sdk.k kVar) {
            this.a = kVar;
        }

        public void a(String str, int i, String str2, Object obj) {
            long millis;
            boolean z = false;
            boolean z2 = i < 200 || i >= 500;
            boolean z3 = i == 429;
            boolean z4 = i != -1009 || z5.this.g.q();
            boolean z5 = (i == -900 || i == -1000) ? false : true;
            if (z4 && z5 && (z2 || z3 || z5.this.g.p())) {
                String strA = z5.this.g.a();
                if (z5.this.g.j() > 0) {
                    com.applovin.impl.sdk.o oVar = ((w4) z5.this).c;
                    if (com.applovin.impl.sdk.o.a()) {
                        z5 z5Var = z5.this;
                        ((w4) z5Var).c.k(((w4) z5Var).b, "Unable to send request due to server failure (code " + i + "). " + z5.this.g.j() + " attempts left, retrying in " + TimeUnit.MILLISECONDS.toSeconds(z5.this.g.k()) + " seconds...");
                    }
                    int iJ = z5.this.g.j() - 1;
                    z5.this.g.a(iJ);
                    if (iJ == 0) {
                        z5 z5Var2 = z5.this;
                        z5Var2.a(z5Var2.f53j);
                        if (StringUtils.isValidString(strA) && strA.length() >= 4) {
                            com.applovin.impl.sdk.o oVar2 = ((w4) z5.this).c;
                            if (com.applovin.impl.sdk.o.a()) {
                                z5 z5Var3 = z5.this;
                                ((w4) z5Var3).c.d(((w4) z5Var3).b, "Switching to backup endpoint " + strA);
                            }
                            z5.this.g.a(strA);
                            z = true;
                        }
                    }
                    if (((Boolean) this.a.a(l4.Y2)).booleanValue() && z) {
                        millis = 0;
                    } else {
                        millis = z5.this.g.n() ? TimeUnit.SECONDS.toMillis((long) Math.pow(2.0d, z5.this.g.c())) : z5.this.g.k();
                    }
                    r5 r5VarQ0 = this.a.q0();
                    z5 z5Var4 = z5.this;
                    r5VarQ0.a(z5Var4, z5Var4.i, millis);
                    return;
                }
                if (strA != null && strA.equals(z5.this.g.f())) {
                    z5 z5Var5 = z5.this;
                    z5Var5.a(z5Var5.k);
                } else {
                    z5 z5Var6 = z5.this;
                    z5Var6.a(z5Var6.f53j);
                }
                z5 z5Var7 = z5.this;
                z5Var7.a(z5Var7.g.f(), i, str2, obj);
                return;
            }
            z5 z5Var8 = z5.this;
            z5Var8.a(z5Var8.g.f(), i, str2, obj);
        }
    }

    public z5(com.applovin.impl.sdk.network.a aVar, com.applovin.impl.sdk.k kVar) {
        this(aVar, kVar, false);
    }

    public abstract void a(String str, int i, String str2, Object obj);

    public abstract void a(String str, Object obj, int i);

    public z5(com.applovin.impl.sdk.network.a aVar, com.applovin.impl.sdk.k kVar, boolean z) {
        super("TaskRepeatRequest", kVar, z);
        this.i = r5.b.e;
        if (aVar == null) {
            throw new IllegalArgumentException("No request specified");
        }
        a(aVar.f());
        this.g = aVar;
        this.l = new m0.b();
        this.h = new a(kVar);
    }

    public void b(l4 l4Var) {
        this.k = l4Var;
    }

    public void c(l4 l4Var) {
        this.f53j = l4Var;
    }

    public void a(r5.b bVar) {
        this.i = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        m0 m0VarX = b().x();
        if (!b().E0() && !b().B0()) {
            com.applovin.impl.sdk.o.h("AppLovinSdk", "AppLovin SDK is disabled");
            a(this.g.f(), -22, null, null);
            return;
        }
        if (StringUtils.isValidString(this.g.f()) && this.g.f().length() >= 4) {
            if (TextUtils.isEmpty(this.g.h())) {
                if (this.g.b() != null) {
                    str = "POST";
                } else {
                    str = "GET";
                }
                this.g.b(str);
            }
            m0VarX.a(this.g, this.l, this.h);
            return;
        }
        if (com.applovin.impl.sdk.o.a()) {
            ((w4) this).c.b(((w4) this).b, "Task has an invalid or null request endpoint.");
        }
        a(this.g.f(), -900, null, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(l4 l4Var) {
        if (l4Var != null) {
            b().o0().a(l4Var, l4Var.a());
        }
    }
}
