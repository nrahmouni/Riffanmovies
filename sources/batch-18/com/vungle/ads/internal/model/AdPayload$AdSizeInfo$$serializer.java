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
import vi.p0;
import vi.u1;
import wh.p;

/* JADX INFO: compiled from: AdPayload.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class AdPayload$AdSizeInfo$$serializer implements g0<AdPayload.AdSizeInfo> {
    public static final AdPayload$AdSizeInfo$$serializer INSTANCE;
    public static final /* synthetic */ f descriptor;

    private AdPayload$AdSizeInfo$$serializer() {
    }

    public b<?>[] childSerializers() {
        p0 p0Var = p0.a;
        return new b[]{a.s(p0Var), a.s(p0Var)};
    }

    /* JADX INFO: renamed from: deserialize, reason: from bridge method before code generation */
    public AdPayload.AdSizeInfo m76deserialize(e eVar) {
        Object objX;
        Object objX2;
        int i;
        p.g(eVar, "decoder");
        f descriptor2 = getDescriptor();
        c cVarB = eVar.b(descriptor2);
        if (cVarB.j()) {
            p0 p0Var = p0.a;
            objX2 = cVarB.x(descriptor2, 0, p0Var, null);
            objX = cVarB.x(descriptor2, 1, p0Var, null);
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
                    objX3 = cVarB.x(descriptor2, 0, p0.a, objX3);
                    i2 |= 1;
                } else {
                    if (iP != 1) {
                        throw new UnknownFieldException(iP);
                    }
                    objX = cVarB.x(descriptor2, 1, p0.a, objX);
                    i2 |= 2;
                }
            }
            objX2 = objX3;
            i = i2;
        }
        cVarB.c(descriptor2);
        return new AdPayload.AdSizeInfo(i, (Integer) objX2, (Integer) objX, (u1) null);
    }

    public f getDescriptor() {
        return descriptor;
    }

    public void serialize(ui.f fVar, AdPayload.AdSizeInfo adSizeInfo) {
        p.g(fVar, "encoder");
        p.g(adSizeInfo, "value");
        f descriptor2 = getDescriptor();
        d dVarB = fVar.b(descriptor2);
        AdPayload.AdSizeInfo.write$Self(adSizeInfo, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    static {
        AdPayload$AdSizeInfo$$serializer adPayload$AdSizeInfo$$serializer = new AdPayload$AdSizeInfo$$serializer();
        INSTANCE = adPayload$AdSizeInfo$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.AdPayload.AdSizeInfo", adPayload$AdSizeInfo$$serializer, 2);
        pluginGeneratedSerialDescriptor.k("w", true);
        pluginGeneratedSerialDescriptor.k("h", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    public b<?>[] typeParametersSerializers() {
        return g0.a.a(this);
    }
}
