package com.vungle.ads.internal.model;

import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import ri.b;
import ti.f;
import ui.c;
import ui.d;
import ui.e;
import vi.g0;
import vi.u1;
import vi.z1;
import wh.p;

/* JADX INFO: compiled from: UnclosedAd.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class UnclosedAd$$serializer implements g0<UnclosedAd> {
    public static final UnclosedAd$$serializer INSTANCE;
    public static final /* synthetic */ f descriptor;

    private UnclosedAd$$serializer() {
    }

    public b<?>[] childSerializers() {
        z1 z1Var = z1.a;
        return new b[]{z1Var, z1Var};
    }

    /* JADX INFO: renamed from: deserialize, reason: from bridge method before code generation */
    public UnclosedAd m43deserialize(e eVar) {
        String strU;
        String strU2;
        int i;
        p.g(eVar, "decoder");
        f descriptor2 = getDescriptor();
        c cVarB = eVar.b(descriptor2);
        if (cVarB.j()) {
            strU = cVarB.u(descriptor2, 0);
            strU2 = cVarB.u(descriptor2, 1);
            i = 3;
        } else {
            strU = null;
            String strU3 = null;
            int i2 = 0;
            boolean z = true;
            while (z) {
                int iP = cVarB.p(descriptor2);
                if (iP == -1) {
                    z = false;
                } else if (iP == 0) {
                    strU = cVarB.u(descriptor2, 0);
                    i2 |= 1;
                } else {
                    if (iP != 1) {
                        throw new UnknownFieldException(iP);
                    }
                    strU3 = cVarB.u(descriptor2, 1);
                    i2 |= 2;
                }
            }
            strU2 = strU3;
            i = i2;
        }
        cVarB.c(descriptor2);
        return new UnclosedAd(i, strU, strU2, (u1) null);
    }

    public f getDescriptor() {
        return descriptor;
    }

    public void serialize(ui.f fVar, UnclosedAd unclosedAd) {
        p.g(fVar, "encoder");
        p.g(unclosedAd, "value");
        f descriptor2 = getDescriptor();
        d dVarB = fVar.b(descriptor2);
        UnclosedAd.write$Self(unclosedAd, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    static {
        UnclosedAd$$serializer unclosedAd$$serializer = new UnclosedAd$$serializer();
        INSTANCE = unclosedAd$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.UnclosedAd", unclosedAd$$serializer, 2);
        pluginGeneratedSerialDescriptor.k("107", false);
        pluginGeneratedSerialDescriptor.k("101", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    public b<?>[] typeParametersSerializers() {
        return g0.a.a(this);
    }
}
