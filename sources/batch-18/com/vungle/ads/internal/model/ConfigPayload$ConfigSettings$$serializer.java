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
import vi.z0;
import wh.p;

/* JADX INFO: compiled from: ConfigPayload.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class ConfigPayload$ConfigSettings$$serializer implements g0<ConfigPayload.ConfigSettings> {
    public static final ConfigPayload$ConfigSettings$$serializer INSTANCE;
    public static final /* synthetic */ f descriptor;

    private ConfigPayload$ConfigSettings$$serializer() {
    }

    public b<?>[] childSerializers() {
        return new b[]{a.s(z0.a)};
    }

    /* JADX INFO: renamed from: deserialize, reason: from bridge method before code generation */
    public ConfigPayload.ConfigSettings m87deserialize(e eVar) {
        Object objX;
        p.g(eVar, "decoder");
        f descriptor2 = getDescriptor();
        c cVarB = eVar.b(descriptor2);
        int i = 1;
        if (cVarB.j()) {
            objX = cVarB.x(descriptor2, 0, z0.a, null);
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
                    objX = cVarB.x(descriptor2, 0, z0.a, objX);
                    i2 |= 1;
                }
            }
            i = i2;
        }
        cVarB.c(descriptor2);
        return new ConfigPayload.ConfigSettings(i, (Long) objX, (u1) null);
    }

    public f getDescriptor() {
        return descriptor;
    }

    public void serialize(ui.f fVar, ConfigPayload.ConfigSettings configSettings) {
        p.g(fVar, "encoder");
        p.g(configSettings, "value");
        f descriptor2 = getDescriptor();
        d dVarB = fVar.b(descriptor2);
        ConfigPayload.ConfigSettings.write$Self(configSettings, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    static {
        ConfigPayload$ConfigSettings$$serializer configPayload$ConfigSettings$$serializer = new ConfigPayload$ConfigSettings$$serializer();
        INSTANCE = configPayload$ConfigSettings$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.ConfigPayload.ConfigSettings", configPayload$ConfigSettings$$serializer, 1);
        pluginGeneratedSerialDescriptor.k("refresh_interval", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    public b<?>[] typeParametersSerializers() {
        return g0.a.a(this);
    }
}
