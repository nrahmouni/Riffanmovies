package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.model.NetworkSettings;
import java.util.UUID;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class g0 {
    private final u1 a;
    private final NetworkSettings b;
    private final ih.h c;

    public static final class a extends Lambda implements vh.a<BaseAdAdapter<?, ?>> {
        public final /* synthetic */ u2 a;
        public final /* synthetic */ g0 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(u2 u2Var, g0 g0Var) {
            super(0);
            this.a = u2Var;
            this.b = g0Var;
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final BaseAdAdapter<?, ?> invoke() {
            return this.a.a(this.b.e(), this.b.a(), this.b.d());
        }
    }

    public g0(u2 u2Var, u1 u1Var, NetworkSettings networkSettings) {
        wh.p.g(u2Var, "adTools");
        wh.p.g(u1Var, "adUnitData");
        wh.p.g(networkSettings, "providerSettings");
        this.a = u1Var;
        this.b = networkSettings;
        this.c = kotlin.b.b(new a(u2Var, this));
    }

    public final IronSource.AD_UNIT a() {
        return this.a.b().a();
    }

    public final BaseAdAdapter<?, ?> b() {
        return (BaseAdAdapter) this.c.getValue();
    }

    public final String c() {
        String providerName = this.b.getProviderName();
        wh.p.f(providerName, "providerSettings.providerName");
        return providerName;
    }

    public final UUID d() {
        return this.a.b().b();
    }

    public final NetworkSettings e() {
        return this.b;
    }
}
