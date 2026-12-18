package com.vungle.ads.internal.model;

import java.util.List;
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
import vi.z1;
import wh.p;

/* JADX INFO: compiled from: ConfigPayload.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class ConfigPayload$$serializer implements g0<ConfigPayload> {
    public static final ConfigPayload$$serializer INSTANCE;
    public static final /* synthetic */ f descriptor;

    private ConfigPayload$$serializer() {
    }

    /* JADX INFO: renamed from: deserialize, reason: from bridge method before code generation */
    public ConfigPayload m84deserialize(e eVar) {
        Object objX;
        Object objX2;
        Object objX3;
        Object obj;
        Object obj2;
        Object objX4;
        Object objX5;
        Object objX6;
        Object obj3;
        int i;
        Object obj4;
        Object obj5;
        Object objX7;
        Object objX8;
        Object objX9;
        Object objX10;
        Object objX11;
        Object objX12;
        Object objX13;
        Object objX14;
        p.g(eVar, "decoder");
        f descriptor2 = getDescriptor();
        c cVarB = eVar.b(descriptor2);
        if (cVarB.j()) {
            Object objX15 = cVarB.x(descriptor2, 0, ConfigPayload$CleverCache$$serializer.INSTANCE, null);
            Object objX16 = cVarB.x(descriptor2, 1, ConfigPayload$ConfigSettings$$serializer.INSTANCE, null);
            objX14 = cVarB.x(descriptor2, 2, ConfigPayload$Endpoints$$serializer.INSTANCE, null);
            objX13 = cVarB.x(descriptor2, 3, ConfigPayload$LogMetricsSettings$$serializer.INSTANCE, null);
            Object objX17 = cVarB.x(descriptor2, 4, new vi.f(Placement$$serializer.INSTANCE), null);
            objX8 = cVarB.x(descriptor2, 5, ConfigPayload$UserPrivacy$$serializer.INSTANCE, null);
            objX12 = cVarB.x(descriptor2, 6, z1.a, null);
            i iVar = i.a;
            objX11 = cVarB.x(descriptor2, 7, iVar, null);
            objX10 = cVarB.x(descriptor2, 8, iVar, null);
            p0 p0Var = p0.a;
            objX9 = cVarB.x(descriptor2, 9, p0Var, null);
            objX7 = cVarB.x(descriptor2, 10, iVar, null);
            Object objX18 = cVarB.x(descriptor2, 11, p0Var, null);
            Object objX19 = cVarB.x(descriptor2, 12, iVar, null);
            obj5 = objX18;
            objX6 = cVarB.x(descriptor2, 13, iVar, null);
            objX5 = cVarB.x(descriptor2, 14, iVar, null);
            objX4 = cVarB.x(descriptor2, 15, z0.a, null);
            Object objX20 = cVarB.x(descriptor2, 16, ConfigPayload$AutoRedirect$$serializer.INSTANCE, null);
            objX3 = cVarB.x(descriptor2, 17, iVar, null);
            obj2 = objX20;
            obj = objX15;
            i = 524287;
            obj4 = objX19;
            objX = objX17;
            objX2 = cVarB.x(descriptor2, 18, iVar, null);
            obj3 = objX16;
        } else {
            boolean z = true;
            Object objX21 = null;
            Object objX22 = null;
            Object objX23 = null;
            Object objX24 = null;
            Object objX25 = null;
            Object objX26 = null;
            Object objX27 = null;
            Object objX28 = null;
            Object objX29 = null;
            Object objX30 = null;
            objX = null;
            Object objX31 = null;
            Object objX32 = null;
            Object objX33 = null;
            Object objX34 = null;
            Object objX35 = null;
            Object objX36 = null;
            Object objX37 = null;
            int i2 = 0;
            Object objX38 = null;
            while (z) {
                int iP = cVarB.p(descriptor2);
                switch (iP) {
                    case -1:
                        z = false;
                        objX38 = objX38;
                        objX21 = objX21;
                        break;
                    case 0:
                        objX37 = cVarB.x(descriptor2, 0, ConfigPayload$CleverCache$$serializer.INSTANCE, objX37);
                        i2 |= 1;
                        objX38 = objX38;
                        objX21 = objX21;
                        break;
                    case 1:
                        objX21 = objX21;
                        objX38 = cVarB.x(descriptor2, 1, ConfigPayload$ConfigSettings$$serializer.INSTANCE, objX38);
                        i2 |= 2;
                        objX21 = objX21;
                        break;
                    case 2:
                        objX24 = cVarB.x(descriptor2, 2, ConfigPayload$Endpoints$$serializer.INSTANCE, objX24);
                        i2 |= 4;
                        objX38 = objX38;
                        break;
                    case 3:
                        objX23 = cVarB.x(descriptor2, 3, ConfigPayload$LogMetricsSettings$$serializer.INSTANCE, objX23);
                        i2 |= 8;
                        objX38 = objX38;
                        break;
                    case 4:
                        objX = cVarB.x(descriptor2, 4, new vi.f(Placement$$serializer.INSTANCE), objX);
                        i2 |= 16;
                        objX38 = objX38;
                        break;
                    case 5:
                        objX21 = cVarB.x(descriptor2, 5, ConfigPayload$UserPrivacy$$serializer.INSTANCE, objX21);
                        i2 |= 32;
                        objX38 = objX38;
                        break;
                    case 6:
                        objX30 = cVarB.x(descriptor2, 6, z1.a, objX30);
                        i2 |= 64;
                        objX38 = objX38;
                        break;
                    case 7:
                        objX29 = cVarB.x(descriptor2, 7, i.a, objX29);
                        i2 |= 128;
                        objX38 = objX38;
                        break;
                    case 8:
                        objX28 = cVarB.x(descriptor2, 8, i.a, objX28);
                        i2 |= 256;
                        objX38 = objX38;
                        break;
                    case 9:
                        objX22 = cVarB.x(descriptor2, 9, p0.a, objX22);
                        i2 |= 512;
                        objX38 = objX38;
                        break;
                    case 10:
                        objX27 = cVarB.x(descriptor2, 10, i.a, objX27);
                        i2 |= 1024;
                        objX38 = objX38;
                        break;
                    case 11:
                        objX26 = cVarB.x(descriptor2, 11, p0.a, objX26);
                        i2 |= 2048;
                        objX38 = objX38;
                        break;
                    case 12:
                        objX38 = objX38;
                        objX31 = cVarB.x(descriptor2, 12, i.a, objX31);
                        i2 |= 4096;
                        objX32 = objX32;
                        objX38 = objX38;
                        break;
                    case 13:
                        objX38 = objX38;
                        objX32 = cVarB.x(descriptor2, 13, i.a, objX32);
                        i2 |= 8192;
                        objX33 = objX33;
                        objX38 = objX38;
                        break;
                    case 14:
                        objX38 = objX38;
                        objX33 = cVarB.x(descriptor2, 14, i.a, objX33);
                        i2 |= 16384;
                        objX34 = objX34;
                        objX38 = objX38;
                        break;
                    case 15:
                        objX38 = objX38;
                        objX34 = cVarB.x(descriptor2, 15, z0.a, objX34);
                        i2 |= 32768;
                        objX35 = objX35;
                        objX38 = objX38;
                        break;
                    case 16:
                        objX38 = objX38;
                        objX35 = cVarB.x(descriptor2, 16, ConfigPayload$AutoRedirect$$serializer.INSTANCE, objX35);
                        i2 |= 65536;
                        objX36 = objX36;
                        objX38 = objX38;
                        break;
                    case 17:
                        objX36 = cVarB.x(descriptor2, 17, i.a, objX36);
                        i2 |= 131072;
                        objX38 = objX38;
                        break;
                    case 18:
                        objX25 = cVarB.x(descriptor2, 18, i.a, objX25);
                        i2 |= 262144;
                        objX38 = objX38;
                        break;
                    default:
                        throw new UnknownFieldException(iP);
                }
            }
            Object obj6 = objX38;
            Object obj7 = objX21;
            objX2 = objX25;
            objX3 = objX36;
            obj = objX37;
            obj2 = objX35;
            objX4 = objX34;
            objX5 = objX33;
            objX6 = objX32;
            obj3 = obj6;
            i = i2;
            obj4 = objX31;
            obj5 = objX26;
            objX7 = objX27;
            objX8 = obj7;
            objX9 = objX22;
            objX10 = objX28;
            objX11 = objX29;
            objX12 = objX30;
            Object obj8 = objX24;
            objX13 = objX23;
            objX14 = obj8;
        }
        cVarB.c(descriptor2);
        return new ConfigPayload(i, (ConfigPayload.CleverCache) obj, (ConfigPayload.ConfigSettings) obj3, (ConfigPayload.Endpoints) objX14, (ConfigPayload.LogMetricsSettings) objX13, (List) objX, (ConfigPayload.UserPrivacy) objX8, (String) objX12, (Boolean) objX11, (Boolean) objX10, (Integer) objX9, (Boolean) objX7, (Integer) obj5, (Boolean) obj4, (Boolean) objX6, (Boolean) objX5, (Long) objX4, (ConfigPayload.AutoRedirect) obj2, (Boolean) objX3, (Boolean) objX2, (u1) null);
    }

    public f getDescriptor() {
        return descriptor;
    }

    public void serialize(ui.f fVar, ConfigPayload configPayload) {
        p.g(fVar, "encoder");
        p.g(configPayload, "value");
        f descriptor2 = getDescriptor();
        d dVarB = fVar.b(descriptor2);
        ConfigPayload.write$Self(configPayload, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    static {
        ConfigPayload$$serializer configPayload$$serializer = new ConfigPayload$$serializer();
        INSTANCE = configPayload$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.ConfigPayload", configPayload$$serializer, 19);
        pluginGeneratedSerialDescriptor.k("reuse_assets", true);
        pluginGeneratedSerialDescriptor.k("config", true);
        pluginGeneratedSerialDescriptor.k("endpoints", true);
        pluginGeneratedSerialDescriptor.k("log_metrics", true);
        pluginGeneratedSerialDescriptor.k("placements", true);
        pluginGeneratedSerialDescriptor.k("user", true);
        pluginGeneratedSerialDescriptor.k("config_extension", true);
        pluginGeneratedSerialDescriptor.k("disable_ad_id", true);
        pluginGeneratedSerialDescriptor.k("ri_enabled", true);
        pluginGeneratedSerialDescriptor.k("session_timeout", true);
        pluginGeneratedSerialDescriptor.k("wait_for_connectivity_for_tpat", true);
        pluginGeneratedSerialDescriptor.k("sdk_session_timeout", true);
        pluginGeneratedSerialDescriptor.k("signals_disabled", true);
        pluginGeneratedSerialDescriptor.k("fpd_enabled", true);
        pluginGeneratedSerialDescriptor.k("rta_debugging", true);
        pluginGeneratedSerialDescriptor.k("config_last_validated_ts", true);
        pluginGeneratedSerialDescriptor.k("auto_redirect", true);
        pluginGeneratedSerialDescriptor.k("retry_prioritized_tpat", true);
        pluginGeneratedSerialDescriptor.k("enable_ot", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    public b<?>[] childSerializers() {
        i iVar = i.a;
        p0 p0Var = p0.a;
        return new b[]{a.s(ConfigPayload$CleverCache$$serializer.INSTANCE), a.s(ConfigPayload$ConfigSettings$$serializer.INSTANCE), a.s(ConfigPayload$Endpoints$$serializer.INSTANCE), a.s(ConfigPayload$LogMetricsSettings$$serializer.INSTANCE), a.s(new vi.f(Placement$$serializer.INSTANCE)), a.s(ConfigPayload$UserPrivacy$$serializer.INSTANCE), a.s(z1.a), a.s(iVar), a.s(iVar), a.s(p0Var), a.s(iVar), a.s(p0Var), a.s(iVar), a.s(iVar), a.s(iVar), a.s(z0.a), a.s(ConfigPayload$AutoRedirect$$serializer.INSTANCE), a.s(iVar), a.s(iVar)};
    }

    public b<?>[] typeParametersSerializers() {
        return g0.a.a(this);
    }
}
