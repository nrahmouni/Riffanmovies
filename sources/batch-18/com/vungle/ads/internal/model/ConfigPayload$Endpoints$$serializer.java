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
import vi.z1;
import wh.p;

/* JADX INFO: compiled from: ConfigPayload.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class ConfigPayload$Endpoints$$serializer implements g0<ConfigPayload.Endpoints> {
    public static final ConfigPayload$Endpoints$$serializer INSTANCE;
    public static final /* synthetic */ f descriptor;

    private ConfigPayload$Endpoints$$serializer() {
    }

    public b<?>[] childSerializers() {
        z1 z1Var = z1.a;
        return new b[]{a.s(z1Var), a.s(z1Var), a.s(z1Var), a.s(z1Var), a.s(z1Var)};
    }

    /* JADX INFO: renamed from: deserialize, reason: from bridge method before code generation */
    public ConfigPayload.Endpoints m88deserialize(e eVar) {
        Object objX;
        int i;
        Object objX2;
        Object objX3;
        Object objX4;
        Object objX5;
        p.g(eVar, "decoder");
        f descriptor2 = getDescriptor();
        c cVarB = eVar.b(descriptor2);
        Object objX6 = null;
        if (cVarB.j()) {
            z1 z1Var = z1.a;
            objX2 = cVarB.x(descriptor2, 0, z1Var, null);
            objX3 = cVarB.x(descriptor2, 1, z1Var, null);
            Object objX7 = cVarB.x(descriptor2, 2, z1Var, null);
            objX4 = cVarB.x(descriptor2, 3, z1Var, null);
            objX5 = cVarB.x(descriptor2, 4, z1Var, null);
            objX = objX7;
            i = 31;
        } else {
            int i2 = 0;
            Object objX8 = null;
            objX = null;
            Object objX9 = null;
            Object objX10 = null;
            boolean z = true;
            while (z) {
                int iP = cVarB.p(descriptor2);
                if (iP == -1) {
                    z = false;
                } else if (iP == 0) {
                    objX6 = cVarB.x(descriptor2, 0, z1.a, objX6);
                    i2 |= 1;
                } else if (iP == 1) {
                    objX8 = cVarB.x(descriptor2, 1, z1.a, objX8);
                    i2 |= 2;
                } else if (iP == 2) {
                    objX = cVarB.x(descriptor2, 2, z1.a, objX);
                    i2 |= 4;
                } else if (iP == 3) {
                    objX9 = cVarB.x(descriptor2, 3, z1.a, objX9);
                    i2 |= 8;
                } else {
                    if (iP != 4) {
                        throw new UnknownFieldException(iP);
                    }
                    objX10 = cVarB.x(descriptor2, 4, z1.a, objX10);
                    i2 |= 16;
                }
            }
            i = i2;
            objX2 = objX6;
            objX3 = objX8;
            objX4 = objX9;
            objX5 = objX10;
        }
        cVarB.c(descriptor2);
        return new ConfigPayload.Endpoints(i, (String) objX2, (String) objX3, (String) objX, (String) objX4, (String) objX5, (u1) null);
    }

    public f getDescriptor() {
        return descriptor;
    }

    public void serialize(ui.f fVar, ConfigPayload.Endpoints endpoints) {
        p.g(fVar, "encoder");
        p.g(endpoints, "value");
        f descriptor2 = getDescriptor();
        d dVarB = fVar.b(descriptor2);
        ConfigPayload.Endpoints.write$Self(endpoints, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    static {
        ConfigPayload$Endpoints$$serializer configPayload$Endpoints$$serializer = new ConfigPayload$Endpoints$$serializer();
        INSTANCE = configPayload$Endpoints$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.ConfigPayload.Endpoints", configPayload$Endpoints$$serializer, 5);
        pluginGeneratedSerialDescriptor.k("ads", true);
        pluginGeneratedSerialDescriptor.k("ri", true);
        pluginGeneratedSerialDescriptor.k("error_logs", true);
        pluginGeneratedSerialDescriptor.k("metrics", true);
        pluginGeneratedSerialDescriptor.k("mraid_js", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    public b<?>[] typeParametersSerializers() {
        return g0.a.a(this);
    }
}
