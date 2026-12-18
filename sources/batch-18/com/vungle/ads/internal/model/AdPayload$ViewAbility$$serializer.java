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
import vi.u1;
import wh.p;

/* JADX INFO: compiled from: AdPayload.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class AdPayload$ViewAbility$$serializer implements g0<AdPayload.ViewAbility> {
    public static final AdPayload$ViewAbility$$serializer INSTANCE;
    public static final /* synthetic */ f descriptor;

    private AdPayload$ViewAbility$$serializer() {
    }

    public b<?>[] childSerializers() {
        return new b[]{a.s(AdPayload$ViewAbilityInfo$$serializer.INSTANCE)};
    }

    /* JADX INFO: renamed from: deserialize, reason: from bridge method before code generation */
    public AdPayload.ViewAbility m81deserialize(e eVar) {
        Object objX;
        p.g(eVar, "decoder");
        f descriptor2 = getDescriptor();
        c cVarB = eVar.b(descriptor2);
        int i = 1;
        if (cVarB.j()) {
            objX = cVarB.x(descriptor2, 0, AdPayload$ViewAbilityInfo$$serializer.INSTANCE, null);
        } else {
            objX = null;
            int i2 = 0;
            while (i != 0) {
                int iP = cVarB.p(descriptor2);
                if (iP == -1) {
                    i = 0;
                } else {
                    if (iP != 0) {
                        throw new UnknownFieldException(iP);
                    }
                    objX = cVarB.x(descriptor2, 0, AdPayload$ViewAbilityInfo$$serializer.INSTANCE, objX);
                    i2 |= 1;
                }
            }
            i = i2;
        }
        cVarB.c(descriptor2);
        return new AdPayload.ViewAbility(i, (AdPayload.ViewAbilityInfo) objX, (u1) null);
    }

    public f getDescriptor() {
        return descriptor;
    }

    public void serialize(ui.f fVar, AdPayload.ViewAbility viewAbility) {
        p.g(fVar, "encoder");
        p.g(viewAbility, "value");
        f descriptor2 = getDescriptor();
        d dVarB = fVar.b(descriptor2);
        AdPayload.ViewAbility.write$Self(viewAbility, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    static {
        AdPayload$ViewAbility$$serializer adPayload$ViewAbility$$serializer = new AdPayload$ViewAbility$$serializer();
        INSTANCE = adPayload$ViewAbility$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.AdPayload.ViewAbility", adPayload$ViewAbility$$serializer, 1);
        pluginGeneratedSerialDescriptor.k("om", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    public b<?>[] typeParametersSerializers() {
        return g0.a.a(this);
    }
}
