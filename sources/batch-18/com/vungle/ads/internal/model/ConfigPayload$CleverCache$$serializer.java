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
import vi.p0;
import vi.u1;
import vi.z0;
import wh.p;

/* JADX INFO: compiled from: ConfigPayload.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class ConfigPayload$CleverCache$$serializer implements g0<ConfigPayload.CleverCache> {
    public static final ConfigPayload$CleverCache$$serializer INSTANCE;
    public static final /* synthetic */ f descriptor;

    private ConfigPayload$CleverCache$$serializer() {
    }

    public b<?>[] childSerializers() {
        return new b[]{a.s(i.a), a.s(z0.a), a.s(p0.a)};
    }

    /* JADX INFO: renamed from: deserialize, reason: from bridge method before code generation */
    public ConfigPayload.CleverCache m86deserialize(e eVar) {
        Object obj;
        Object objX;
        Object objX2;
        int i;
        p.g(eVar, "decoder");
        f descriptor2 = getDescriptor();
        c cVarB = eVar.b(descriptor2);
        Object objX3 = null;
        if (cVarB.j()) {
            objX = cVarB.x(descriptor2, 0, i.a, null);
            Object objX4 = cVarB.x(descriptor2, 1, z0.a, null);
            objX2 = cVarB.x(descriptor2, 2, p0.a, null);
            i = 7;
            obj = objX4;
        } else {
            Object objX5 = null;
            Object objX6 = null;
            int i2 = 0;
            boolean z = true;
            while (z) {
                int iP = cVarB.p(descriptor2);
                if (iP == -1) {
                    z = false;
                } else if (iP == 0) {
                    objX3 = cVarB.x(descriptor2, 0, i.a, objX3);
                    i2 |= 1;
                } else if (iP == 1) {
                    objX5 = cVarB.x(descriptor2, 1, z0.a, objX5);
                    i2 |= 2;
                } else {
                    if (iP != 2) {
                        throw new UnknownFieldException(iP);
                    }
                    objX6 = cVarB.x(descriptor2, 2, p0.a, objX6);
                    i2 |= 4;
                }
            }
            obj = objX5;
            objX = objX3;
            objX2 = objX6;
            i = i2;
        }
        cVarB.c(descriptor2);
        return new ConfigPayload.CleverCache(i, (Boolean) objX, (Long) obj, (Integer) objX2, (u1) null);
    }

    public f getDescriptor() {
        return descriptor;
    }

    public void serialize(ui.f fVar, ConfigPayload.CleverCache cleverCache) {
        p.g(fVar, "encoder");
        p.g(cleverCache, "value");
        f descriptor2 = getDescriptor();
        d dVarB = fVar.b(descriptor2);
        ConfigPayload.CleverCache.write$Self(cleverCache, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    static {
        ConfigPayload$CleverCache$$serializer configPayload$CleverCache$$serializer = new ConfigPayload$CleverCache$$serializer();
        INSTANCE = configPayload$CleverCache$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.ConfigPayload.CleverCache", configPayload$CleverCache$$serializer, 3);
        pluginGeneratedSerialDescriptor.k("enabled", true);
        pluginGeneratedSerialDescriptor.k("disk_size", true);
        pluginGeneratedSerialDescriptor.k("disk_percentage", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    public b<?>[] typeParametersSerializers() {
        return g0.a.a(this);
    }
}
