package com.vungle.ads.internal.model;

import di.c;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import ri.b;
import si.a;
import ti.f;
import ui.d;
import ui.e;
import vi.g0;
import vi.i;
import vi.t0;
import vi.z1;
import wh.p;
import wh.s;

/* JADX INFO: compiled from: AdPayload.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class AdPayload$$serializer implements g0<AdPayload> {
    public static final AdPayload$$serializer INSTANCE;
    public static final /* synthetic */ f descriptor;

    private AdPayload$$serializer() {
    }

    public b<?>[] childSerializers() {
        c cVarB = s.b(ConcurrentHashMap.class);
        z1 z1Var = z1.a;
        return new b[]{a.s(new vi.f(AdPayload$PlacementAdUnit$$serializer.INSTANCE)), a.s(ConfigPayload$$serializer.INSTANCE), new ContextualSerializer(cVarB, null, new b[]{z1Var, z1Var}), new t0(z1Var, z1Var), i.a};
    }

    /* JADX INFO: renamed from: deserialize, reason: from bridge method before code generation */
    public AdPayload m75deserialize(e eVar) {
        Object objX;
        Object objA;
        boolean zF;
        Object objA2;
        int i;
        Object objX2;
        Object obj;
        p.g(eVar, "decoder");
        f descriptor2 = getDescriptor();
        ui.c cVarB = eVar.b(descriptor2);
        int i2 = 3;
        int i3 = 4;
        if (cVarB.j()) {
            objX = cVarB.x(descriptor2, 0, new vi.f(AdPayload$PlacementAdUnit$$serializer.INSTANCE), null);
            objX2 = cVarB.x(descriptor2, 1, ConfigPayload$$serializer.INSTANCE, null);
            c cVarB2 = s.b(ConcurrentHashMap.class);
            z1 z1Var = z1.a;
            Object objA3 = cVarB.A(descriptor2, 2, new ContextualSerializer(cVarB2, null, new b[]{z1Var, z1Var}), null);
            objA2 = cVarB.A(descriptor2, 3, new t0(z1Var, z1Var), null);
            zF = cVarB.F(descriptor2, 4);
            objA = objA3;
            i = 31;
        } else {
            objX = null;
            Object objA4 = null;
            objA = null;
            Object objX3 = null;
            zF = false;
            int i6 = 0;
            boolean z = true;
            while (z) {
                int iP = cVarB.p(descriptor2);
                if (iP != -1) {
                    if (iP == 0) {
                        obj = null;
                        objX = cVarB.x(descriptor2, 0, new vi.f(AdPayload$PlacementAdUnit$$serializer.INSTANCE), objX);
                        i6 |= 1;
                    } else if (iP == 1) {
                        obj = null;
                        objX3 = cVarB.x(descriptor2, 1, ConfigPayload$$serializer.INSTANCE, objX3);
                        i6 |= 2;
                    } else if (iP == 2) {
                        c cVarB3 = s.b(ConcurrentHashMap.class);
                        z1 z1Var2 = z1.a;
                        obj = null;
                        objA = cVarB.A(descriptor2, 2, new ContextualSerializer(cVarB3, null, new b[]{z1Var2, z1Var2}), objA);
                        i6 |= 4;
                    } else if (iP == i2) {
                        z1 z1Var3 = z1.a;
                        objA4 = cVarB.A(descriptor2, i2, new t0(z1Var3, z1Var3), objA4);
                        i6 |= 8;
                    } else {
                        if (iP != i3) {
                            throw new UnknownFieldException(iP);
                        }
                        zF = cVarB.F(descriptor2, i3);
                        i6 |= 16;
                    }
                    i2 = 3;
                    i3 = 4;
                } else {
                    z = false;
                }
            }
            objA2 = objA4;
            i = i6;
            objX2 = objX3;
        }
        cVarB.c(descriptor2);
        return new AdPayload(i, (List) objX, (ConfigPayload) objX2, (ConcurrentHashMap) objA, (Map) objA2, zF, null);
    }

    public f getDescriptor() {
        return descriptor;
    }

    public void serialize(ui.f fVar, AdPayload adPayload) {
        p.g(fVar, "encoder");
        p.g(adPayload, "value");
        f descriptor2 = getDescriptor();
        d dVarB = fVar.b(descriptor2);
        AdPayload.write$Self(adPayload, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    static {
        AdPayload$$serializer adPayload$$serializer = new AdPayload$$serializer();
        INSTANCE = adPayload$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.AdPayload", adPayload$$serializer, 5);
        pluginGeneratedSerialDescriptor.k("ads", true);
        pluginGeneratedSerialDescriptor.k("config", true);
        pluginGeneratedSerialDescriptor.k("mraidFiles", true);
        pluginGeneratedSerialDescriptor.k("incentivizedTextSettings", true);
        pluginGeneratedSerialDescriptor.k("assetsFullyDownloaded", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    public b<?>[] typeParametersSerializers() {
        return g0.a.a(this);
    }
}
