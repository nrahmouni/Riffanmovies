package com.vungle.ads.internal.model;

import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import ri.b;
import si.a;
import ti.f;
import ui.c;
import ui.d;
import ui.e;
import vi.g0;
import vi.i;
import vi.u1;
import vi.z1;
import wh.p;

/* JADX INFO: compiled from: AdPayload.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class AdPayload$ViewAbilityInfo$$serializer implements g0<AdPayload.ViewAbilityInfo> {
    public static final AdPayload$ViewAbilityInfo$$serializer INSTANCE;
    public static final /* synthetic */ f descriptor;

    private AdPayload$ViewAbilityInfo$$serializer() {
    }

    public b<?>[] childSerializers() {
        return new b[]{a.s(i.a), a.s(z1.a)};
    }

    /* JADX INFO: renamed from: deserialize, reason: from bridge method before code generation */
    public AdPayload.ViewAbilityInfo m82deserialize(e eVar) {
        Object objX;
        Object objX2;
        int i;
        p.g(eVar, "decoder");
        f descriptor2 = getDescriptor();
        c cVarB = eVar.b(descriptor2);
        if (cVarB.j()) {
            objX = cVarB.x(descriptor2, 0, i.a, null);
            objX2 = cVarB.x(descriptor2, 1, z1.a, null);
            i = 3;
        } else {
            objX = null;
            Object objX3 = null;
            int i2 = 0;
            boolean z = true;
            while (z) {
                int iP = cVarB.p(descriptor2);
                if (iP == -1) {
                    z = false;
                } else if (iP == 0) {
                    objX = cVarB.x(descriptor2, 0, i.a, objX);
                    i2 |= 1;
                } else {
                    if (iP != 1) {
                        throw new UnknownFieldException(iP);
                    }
                    objX3 = cVarB.x(descriptor2, 1, z1.a, objX3);
                    i2 |= 2;
                }
            }
            objX2 = objX3;
            i = i2;
        }
        cVarB.c(descriptor2);
        return new AdPayload.ViewAbilityInfo(i, (Boolean) objX, (String) objX2, (u1) null);
    }

    public f getDescriptor() {
        return descriptor;
    }

    public void serialize(ui.f fVar, AdPayload.ViewAbilityInfo viewAbilityInfo) {
        p.g(fVar, "encoder");
        p.g(viewAbilityInfo, "value");
        f descriptor2 = getDescriptor();
        d dVarB = fVar.b(descriptor2);
        AdPayload.ViewAbilityInfo.write$Self(viewAbilityInfo, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    static {
        AdPayload$ViewAbilityInfo$$serializer adPayload$ViewAbilityInfo$$serializer = new AdPayload$ViewAbilityInfo$$serializer();
        INSTANCE = adPayload$ViewAbilityInfo$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.AdPayload.ViewAbilityInfo", adPayload$ViewAbilityInfo$$serializer, 2);
        pluginGeneratedSerialDescriptor.k("is_enabled", true);
        pluginGeneratedSerialDescriptor.k("extra_vast", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    public b<?>[] typeParametersSerializers() {
        return g0.a.a(this);
    }
}
