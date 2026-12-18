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

/* JADX INFO: compiled from: ConfigPayload.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class ConfigPayload$IABSettings$$serializer implements g0<ConfigPayload.IABSettings> {
    public static final ConfigPayload$IABSettings$$serializer INSTANCE;
    public static final /* synthetic */ f descriptor;

    private ConfigPayload$IABSettings$$serializer() {
    }

    public b<?>[] childSerializers() {
        return new b[]{a.s(p0.a)};
    }

    /* JADX INFO: renamed from: deserialize, reason: from bridge method before code generation */
    public ConfigPayload.IABSettings m90deserialize(e eVar) {
        Object objX;
        p.g(eVar, "decoder");
        f descriptor2 = getDescriptor();
        c cVarB = eVar.b(descriptor2);
        int i = 1;
        if (cVarB.j()) {
            objX = cVarB.x(descriptor2, 0, p0.a, null);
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
                    objX = cVarB.x(descriptor2, 0, p0.a, objX);
                    i2 |= 1;
                }
            }
            i = i2;
        }
        cVarB.c(descriptor2);
        return new ConfigPayload.IABSettings(i, (Integer) objX, (u1) null);
    }

    public f getDescriptor() {
        return descriptor;
    }

    public void serialize(ui.f fVar, ConfigPayload.IABSettings iABSettings) {
        p.g(fVar, "encoder");
        p.g(iABSettings, "value");
        f descriptor2 = getDescriptor();
        d dVarB = fVar.b(descriptor2);
        ConfigPayload.IABSettings.write$Self(iABSettings, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    static {
        ConfigPayload$IABSettings$$serializer configPayload$IABSettings$$serializer = new ConfigPayload$IABSettings$$serializer();
        INSTANCE = configPayload$IABSettings$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.ConfigPayload.IABSettings", configPayload$IABSettings$$serializer, 1);
        pluginGeneratedSerialDescriptor.k("tcf_status", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    public b<?>[] typeParametersSerializers() {
        return g0.a.a(this);
    }
}
