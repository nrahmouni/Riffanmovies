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
public final class AdPayload$CacheableReplacement$$serializer implements g0<AdPayload.CacheableReplacement> {
    public static final AdPayload$CacheableReplacement$$serializer INSTANCE;
    public static final /* synthetic */ f descriptor;

    private AdPayload$CacheableReplacement$$serializer() {
    }

    public b<?>[] childSerializers() {
        z1 z1Var = z1.a;
        return new b[]{a.s(z1Var), a.s(z1Var), a.s(i.a)};
    }

    /* JADX INFO: renamed from: deserialize, reason: from bridge method before code generation */
    public AdPayload.CacheableReplacement m78deserialize(e eVar) {
        Object objX;
        Object obj;
        Object objX2;
        int i;
        p.g(eVar, "decoder");
        f descriptor2 = getDescriptor();
        c cVarB = eVar.b(descriptor2);
        Object objX3 = null;
        if (cVarB.j()) {
            z1 z1Var = z1.a;
            Object objX4 = cVarB.x(descriptor2, 0, z1Var, null);
            objX = cVarB.x(descriptor2, 1, z1Var, null);
            objX2 = cVarB.x(descriptor2, 2, i.a, null);
            i = 7;
            obj = objX4;
        } else {
            objX = null;
            Object objX5 = null;
            int i2 = 0;
            boolean z = true;
            while (z) {
                int iP = cVarB.p(descriptor2);
                if (iP == -1) {
                    z = false;
                } else if (iP == 0) {
                    objX3 = cVarB.x(descriptor2, 0, z1.a, objX3);
                    i2 |= 1;
                } else if (iP == 1) {
                    objX = cVarB.x(descriptor2, 1, z1.a, objX);
                    i2 |= 2;
                } else {
                    if (iP != 2) {
                        throw new UnknownFieldException(iP);
                    }
                    objX5 = cVarB.x(descriptor2, 2, i.a, objX5);
                    i2 |= 4;
                }
            }
            obj = objX3;
            objX2 = objX5;
            i = i2;
        }
        cVarB.c(descriptor2);
        return new AdPayload.CacheableReplacement(i, (String) obj, (String) objX, (Boolean) objX2, (u1) null);
    }

    public f getDescriptor() {
        return descriptor;
    }

    public void serialize(ui.f fVar, AdPayload.CacheableReplacement cacheableReplacement) {
        p.g(fVar, "encoder");
        p.g(cacheableReplacement, "value");
        f descriptor2 = getDescriptor();
        d dVarB = fVar.b(descriptor2);
        AdPayload.CacheableReplacement.write$Self(cacheableReplacement, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    static {
        AdPayload$CacheableReplacement$$serializer adPayload$CacheableReplacement$$serializer = new AdPayload$CacheableReplacement$$serializer();
        INSTANCE = adPayload$CacheableReplacement$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.AdPayload.CacheableReplacement", adPayload$CacheableReplacement$$serializer, 3);
        pluginGeneratedSerialDescriptor.k("url", true);
        pluginGeneratedSerialDescriptor.k("extension", true);
        pluginGeneratedSerialDescriptor.k("required", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    public b<?>[] typeParametersSerializers() {
        return g0.a.a(this);
    }
}
