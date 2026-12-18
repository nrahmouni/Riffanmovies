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

/* JADX INFO: compiled from: ConfigPayload.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class ConfigPayload$GDPRSettings$$serializer implements g0<ConfigPayload.GDPRSettings> {
    public static final ConfigPayload$GDPRSettings$$serializer INSTANCE;
    public static final /* synthetic */ f descriptor;

    private ConfigPayload$GDPRSettings$$serializer() {
    }

    public b<?>[] childSerializers() {
        z1 z1Var = z1.a;
        return new b[]{a.s(i.a), a.s(z1Var), a.s(z1Var), a.s(z1Var), a.s(z1Var), a.s(z1Var)};
    }

    /* JADX INFO: renamed from: deserialize, reason: from bridge method before code generation */
    public ConfigPayload.GDPRSettings m89deserialize(e eVar) {
        Object objX;
        int i;
        Object objX2;
        Object objX3;
        Object objX4;
        Object objX5;
        Object objX6;
        p.g(eVar, "decoder");
        f descriptor2 = getDescriptor();
        c cVarB = eVar.b(descriptor2);
        int i2 = 5;
        Object objX7 = null;
        if (cVarB.j()) {
            objX2 = cVarB.x(descriptor2, 0, i.a, null);
            z1 z1Var = z1.a;
            Object objX8 = cVarB.x(descriptor2, 1, z1Var, null);
            objX3 = cVarB.x(descriptor2, 2, z1Var, null);
            objX4 = cVarB.x(descriptor2, 3, z1Var, null);
            objX5 = cVarB.x(descriptor2, 4, z1Var, null);
            objX6 = cVarB.x(descriptor2, 5, z1Var, null);
            objX = objX8;
            i = 63;
        } else {
            int i3 = 0;
            boolean z = true;
            objX = null;
            Object objX9 = null;
            Object objX10 = null;
            Object objX11 = null;
            Object objX12 = null;
            while (z) {
                int iP = cVarB.p(descriptor2);
                switch (iP) {
                    case -1:
                        z = false;
                        i2 = 5;
                        break;
                    case 0:
                        objX7 = cVarB.x(descriptor2, 0, i.a, objX7);
                        i3 |= 1;
                        i2 = 5;
                        break;
                    case 1:
                        objX = cVarB.x(descriptor2, 1, z1.a, objX);
                        i3 |= 2;
                        break;
                    case 2:
                        objX9 = cVarB.x(descriptor2, 2, z1.a, objX9);
                        i3 |= 4;
                        break;
                    case 3:
                        objX10 = cVarB.x(descriptor2, 3, z1.a, objX10);
                        i3 |= 8;
                        break;
                    case 4:
                        objX11 = cVarB.x(descriptor2, 4, z1.a, objX11);
                        i3 |= 16;
                        break;
                    case 5:
                        objX12 = cVarB.x(descriptor2, i2, z1.a, objX12);
                        i3 |= 32;
                        break;
                    default:
                        throw new UnknownFieldException(iP);
                }
            }
            i = i3;
            objX2 = objX7;
            objX3 = objX9;
            objX4 = objX10;
            objX5 = objX11;
            objX6 = objX12;
        }
        cVarB.c(descriptor2);
        return new ConfigPayload.GDPRSettings(i, (Boolean) objX2, (String) objX, (String) objX3, (String) objX4, (String) objX5, (String) objX6, (u1) null);
    }

    public f getDescriptor() {
        return descriptor;
    }

    public void serialize(ui.f fVar, ConfigPayload.GDPRSettings gDPRSettings) {
        p.g(fVar, "encoder");
        p.g(gDPRSettings, "value");
        f descriptor2 = getDescriptor();
        d dVarB = fVar.b(descriptor2);
        ConfigPayload.GDPRSettings.write$Self(gDPRSettings, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    static {
        ConfigPayload$GDPRSettings$$serializer configPayload$GDPRSettings$$serializer = new ConfigPayload$GDPRSettings$$serializer();
        INSTANCE = configPayload$GDPRSettings$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.ConfigPayload.GDPRSettings", configPayload$GDPRSettings$$serializer, 6);
        pluginGeneratedSerialDescriptor.k("is_country_data_protected", true);
        pluginGeneratedSerialDescriptor.k("consent_title", true);
        pluginGeneratedSerialDescriptor.k("consent_message", true);
        pluginGeneratedSerialDescriptor.k("consent_message_version", true);
        pluginGeneratedSerialDescriptor.k("button_accept", true);
        pluginGeneratedSerialDescriptor.k("button_deny", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    public b<?>[] typeParametersSerializers() {
        return g0.a.a(this);
    }
}
