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
import vi.z0;
import wh.p;

/* JADX INFO: compiled from: ConfigPayload.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class ConfigPayload$AutoRedirect$$serializer implements g0<ConfigPayload.AutoRedirect> {
    public static final ConfigPayload$AutoRedirect$$serializer INSTANCE;
    public static final /* synthetic */ f descriptor;

    private ConfigPayload$AutoRedirect$$serializer() {
    }

    public b<?>[] childSerializers() {
        return new b[]{a.s(i.a), a.s(z0.a)};
    }

    /* JADX INFO: renamed from: deserialize, reason: from bridge method before code generation */
    public ConfigPayload.AutoRedirect m85deserialize(e eVar) {
        Object objX;
        Object objX2;
        int i;
        p.g(eVar, "decoder");
        f descriptor2 = getDescriptor();
        c cVarB = eVar.b(descriptor2);
        if (cVarB.j()) {
            objX = cVarB.x(descriptor2, 0, i.a, null);
            objX2 = cVarB.x(descriptor2, 1, z0.a, null);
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
                    objX3 = cVarB.x(descriptor2, 1, z0.a, objX3);
                    i2 |= 2;
                }
            }
            objX2 = objX3;
            i = i2;
        }
        cVarB.c(descriptor2);
        return new ConfigPayload.AutoRedirect(i, (Boolean) objX, (Long) objX2, (u1) null);
    }

    public f getDescriptor() {
        return descriptor;
    }

    public void serialize(ui.f fVar, ConfigPayload.AutoRedirect autoRedirect) {
        p.g(fVar, "encoder");
        p.g(autoRedirect, "value");
        f descriptor2 = getDescriptor();
        d dVarB = fVar.b(descriptor2);
        ConfigPayload.AutoRedirect.write$Self(autoRedirect, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    static {
        ConfigPayload$AutoRedirect$$serializer configPayload$AutoRedirect$$serializer = new ConfigPayload$AutoRedirect$$serializer();
        INSTANCE = configPayload$AutoRedirect$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.ConfigPayload.AutoRedirect", configPayload$AutoRedirect$$serializer, 2);
        pluginGeneratedSerialDescriptor.k("allow_auto_redirect", true);
        pluginGeneratedSerialDescriptor.k("after_click_ms", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    public b<?>[] typeParametersSerializers() {
        return g0.a.a(this);
    }
}
