package com.vungle.ads.internal.model;

import io.bidmachine.media3.common.C;
import io.bidmachine.media3.datasource.cache.CacheWriter;
import io.bidmachine.media3.exoplayer.DecoderReuseEvaluation;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import ri.b;
import si.a;
import ti.f;
import ui.c;
import ui.d;
import ui.e;
import vi.f0;
import vi.g0;
import vi.i;
import vi.p0;
import vi.u1;
import vi.z0;
import vi.z1;
import wh.p;

/* JADX INFO: compiled from: DeviceNode.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class DeviceNode$VungleExt$$serializer implements g0<DeviceNode.VungleExt> {
    public static final DeviceNode$VungleExt$$serializer INSTANCE;
    public static final /* synthetic */ f descriptor;

    private DeviceNode$VungleExt$$serializer() {
    }

    /* JADX INFO: renamed from: deserialize, reason: from bridge method before code generation */
    public DeviceNode.VungleExt m42deserialize(e eVar) {
        Object objX;
        int iY;
        int iY2;
        float fM;
        Object objX2;
        Object obj;
        int i;
        Object obj2;
        Object obj3;
        Object objX3;
        Object objX4;
        int i2;
        Object objX5;
        Object obj4;
        Object obj5;
        Object objX6;
        boolean z;
        boolean z2;
        boolean z3;
        float f2;
        Object obj6;
        Object obj7;
        int i3;
        int i5;
        p.g(eVar, "decoder");
        f descriptor2 = getDescriptor();
        c cVarB = eVar.b(descriptor2);
        int i6 = 0;
        if (cVarB.j()) {
            boolean zF = cVarB.F(descriptor2, 0);
            z1 z1Var = z1.a;
            Object objX7 = cVarB.x(descriptor2, 1, z1Var, null);
            objX4 = cVarB.x(descriptor2, 2, p0.a, null);
            float fM2 = cVarB.m(descriptor2, 3);
            objX3 = cVarB.x(descriptor2, 4, z1Var, null);
            int iY3 = cVarB.y(descriptor2, 5);
            Object objX8 = cVarB.x(descriptor2, 6, z1Var, null);
            Object objX9 = cVarB.x(descriptor2, 7, z1Var, null);
            objX6 = cVarB.x(descriptor2, 8, z1Var, null);
            Object objX10 = cVarB.x(descriptor2, 9, z1Var, null);
            Object objX11 = cVarB.x(descriptor2, 10, z1Var, null);
            float fM3 = cVarB.m(descriptor2, 11);
            int iY4 = cVarB.y(descriptor2, 12);
            boolean zF2 = cVarB.F(descriptor2, 13);
            int iY5 = cVarB.y(descriptor2, 14);
            boolean zF3 = cVarB.F(descriptor2, 15);
            Object objX12 = cVarB.x(descriptor2, 16, z1Var, null);
            Object objX13 = cVarB.x(descriptor2, 17, z1Var, null);
            z0 z0Var = z0.a;
            objX5 = cVarB.x(descriptor2, 18, z0Var, null);
            Object objX14 = cVarB.x(descriptor2, 19, z0Var, null);
            Object objX15 = cVarB.x(descriptor2, 20, z0Var, null);
            fM = fM2;
            iY = iY4;
            iY2 = iY3;
            obj4 = objX11;
            obj2 = objX9;
            obj = objX8;
            f2 = fM3;
            z = zF3;
            i = iY5;
            z3 = zF2;
            z2 = zF;
            obj7 = objX14;
            objX2 = objX15;
            i2 = 2097151;
            obj6 = objX7;
            obj3 = objX12;
            obj5 = objX10;
            objX = objX13;
        } else {
            Object objX16 = null;
            boolean z4 = true;
            Object objX17 = null;
            Object objX18 = null;
            Object objX19 = null;
            Object objX20 = null;
            Object objX21 = null;
            Object objX22 = null;
            objX = null;
            Object objX23 = null;
            Object objX24 = null;
            Object objX25 = null;
            Object objX26 = null;
            int iY6 = 0;
            boolean zF4 = false;
            iY = 0;
            boolean zF5 = false;
            boolean zF6 = false;
            iY2 = 0;
            fM = 0.0f;
            float fM4 = 0.0f;
            objX2 = null;
            while (z4) {
                int i7 = iY6;
                int iP = cVarB.p(descriptor2);
                switch (iP) {
                    case -1:
                        z4 = false;
                        iY6 = i7;
                        objX16 = objX16;
                        objX26 = objX26;
                        objX18 = objX18;
                        break;
                    case 0:
                        zF5 = cVarB.F(descriptor2, 0);
                        i6 |= 1;
                        objX19 = objX19;
                        iY6 = i7;
                        objX16 = objX16;
                        objX26 = objX26;
                        objX18 = objX18;
                        break;
                    case 1:
                        Object obj8 = objX16;
                        Object obj9 = objX17;
                        i6 |= 2;
                        objX19 = objX19;
                        objX18 = objX18;
                        iY6 = i7;
                        objX26 = cVarB.x(descriptor2, 1, z1.a, objX26);
                        objX17 = obj9;
                        objX16 = obj8;
                        break;
                    case 2:
                        objX17 = cVarB.x(descriptor2, 2, p0.a, objX17);
                        i6 |= 4;
                        objX16 = objX16;
                        objX18 = objX18;
                        iY6 = i7;
                        break;
                    case 3:
                        objX17 = objX17;
                        objX16 = objX16;
                        fM = cVarB.m(descriptor2, 3);
                        i6 |= 8;
                        objX16 = objX16;
                        iY6 = i7;
                        objX17 = objX17;
                        break;
                    case 4:
                        objX17 = objX17;
                        objX16 = objX16;
                        objX21 = cVarB.x(descriptor2, 4, z1.a, objX21);
                        i6 |= 16;
                        objX16 = objX16;
                        iY6 = i7;
                        objX17 = objX17;
                        break;
                    case 5:
                        objX17 = objX17;
                        objX16 = objX16;
                        iY2 = cVarB.y(descriptor2, 5);
                        i6 |= 32;
                        objX16 = objX16;
                        iY6 = i7;
                        objX17 = objX17;
                        break;
                    case 6:
                        objX17 = objX17;
                        objX16 = objX16;
                        objX18 = cVarB.x(descriptor2, 6, z1.a, objX18);
                        i6 |= 64;
                        objX16 = objX16;
                        iY6 = i7;
                        objX17 = objX17;
                        break;
                    case 7:
                        objX17 = objX17;
                        objX16 = objX16;
                        objX19 = cVarB.x(descriptor2, 7, z1.a, objX19);
                        i6 |= 128;
                        objX16 = objX16;
                        iY6 = i7;
                        objX17 = objX17;
                        break;
                    case 8:
                        objX17 = objX17;
                        objX16 = objX16;
                        objX25 = cVarB.x(descriptor2, 8, z1.a, objX25);
                        i6 |= 256;
                        objX16 = objX16;
                        iY6 = i7;
                        objX17 = objX17;
                        break;
                    case 9:
                        objX17 = objX17;
                        objX16 = objX16;
                        objX24 = cVarB.x(descriptor2, 9, z1.a, objX24);
                        i6 |= 512;
                        objX16 = objX16;
                        iY6 = i7;
                        objX17 = objX17;
                        break;
                    case 10:
                        objX17 = objX17;
                        objX16 = objX16;
                        objX23 = cVarB.x(descriptor2, 10, z1.a, objX23);
                        i6 |= 1024;
                        objX16 = objX16;
                        iY6 = i7;
                        objX17 = objX17;
                        break;
                    case 11:
                        objX17 = objX17;
                        objX16 = objX16;
                        fM4 = cVarB.m(descriptor2, 11);
                        i6 |= 2048;
                        objX16 = objX16;
                        iY6 = i7;
                        objX17 = objX17;
                        break;
                    case 12:
                        objX17 = objX17;
                        objX16 = objX16;
                        iY = cVarB.y(descriptor2, 12);
                        i6 |= 4096;
                        objX16 = objX16;
                        iY6 = i7;
                        objX17 = objX17;
                        break;
                    case 13:
                        objX17 = objX17;
                        objX16 = objX16;
                        zF6 = cVarB.F(descriptor2, 13);
                        i6 |= 8192;
                        objX16 = objX16;
                        iY6 = i7;
                        objX17 = objX17;
                        break;
                    case 14:
                        objX17 = objX17;
                        i6 |= 16384;
                        objX16 = objX16;
                        iY6 = cVarB.y(descriptor2, 14);
                        objX17 = objX17;
                        break;
                    case 15:
                        objX17 = objX17;
                        objX16 = objX16;
                        zF4 = cVarB.F(descriptor2, 15);
                        i6 |= DecoderReuseEvaluation.DISCARD_REASON_AUDIO_BYPASS_POSSIBLE;
                        objX16 = objX16;
                        iY6 = i7;
                        objX17 = objX17;
                        break;
                    case 16:
                        objX20 = cVarB.x(descriptor2, 16, z1.a, objX20);
                        i3 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                        i6 |= i3;
                        objX16 = objX16;
                        iY6 = i7;
                        objX17 = objX17;
                        break;
                    case 17:
                        objX = cVarB.x(descriptor2, 17, z1.a, objX);
                        i3 = CacheWriter.DEFAULT_BUFFER_SIZE_BYTES;
                        i6 |= i3;
                        objX16 = objX16;
                        iY6 = i7;
                        objX17 = objX17;
                        break;
                    case 18:
                        objX22 = cVarB.x(descriptor2, 18, z0.a, objX22);
                        i3 = 262144;
                        i6 |= i3;
                        objX16 = objX16;
                        iY6 = i7;
                        objX17 = objX17;
                        break;
                    case 19:
                        objX16 = cVarB.x(descriptor2, 19, z0.a, objX16);
                        i5 = 524288;
                        i6 |= i5;
                        iY6 = i7;
                        objX17 = objX17;
                        break;
                    case 20:
                        objX2 = cVarB.x(descriptor2, 20, z0.a, objX2);
                        i5 = 1048576;
                        i6 |= i5;
                        iY6 = i7;
                        objX17 = objX17;
                        break;
                    default:
                        throw new UnknownFieldException(iP);
                }
            }
            obj = objX18;
            Object obj10 = objX16;
            i = iY6;
            Object obj11 = objX26;
            Object obj12 = objX17;
            obj2 = objX19;
            obj3 = objX20;
            objX3 = objX21;
            objX4 = obj12;
            i2 = i6;
            objX5 = objX22;
            obj4 = objX23;
            obj5 = objX24;
            objX6 = objX25;
            z = zF4;
            z2 = zF5;
            z3 = zF6;
            f2 = fM4;
            obj6 = obj11;
            obj7 = obj10;
        }
        cVarB.c(descriptor2);
        return new DeviceNode.VungleExt(i2, z2, (String) obj6, (Integer) objX4, fM, (String) objX3, iY2, (String) obj, (String) obj2, (String) objX6, (String) obj5, (String) obj4, f2, iY, z3, i, z, (String) obj3, (String) objX, (Long) objX5, (Long) obj7, (Long) objX2, (u1) null);
    }

    public f getDescriptor() {
        return descriptor;
    }

    public void serialize(ui.f fVar, DeviceNode.VungleExt vungleExt) {
        p.g(fVar, "encoder");
        p.g(vungleExt, "value");
        f descriptor2 = getDescriptor();
        d dVarB = fVar.b(descriptor2);
        DeviceNode.VungleExt.write$Self(vungleExt, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    static {
        DeviceNode$VungleExt$$serializer deviceNode$VungleExt$$serializer = new DeviceNode$VungleExt$$serializer();
        INSTANCE = deviceNode$VungleExt$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.DeviceNode.VungleExt", deviceNode$VungleExt$$serializer, 21);
        pluginGeneratedSerialDescriptor.k("is_google_play_services_available", true);
        pluginGeneratedSerialDescriptor.k("app_set_id", true);
        pluginGeneratedSerialDescriptor.k("app_set_id_scope", true);
        pluginGeneratedSerialDescriptor.k("battery_level", true);
        pluginGeneratedSerialDescriptor.k("battery_state", true);
        pluginGeneratedSerialDescriptor.k("battery_saver_enabled", true);
        pluginGeneratedSerialDescriptor.k("connection_type", true);
        pluginGeneratedSerialDescriptor.k("connection_type_detail", true);
        pluginGeneratedSerialDescriptor.k("locale", true);
        pluginGeneratedSerialDescriptor.k("language", true);
        pluginGeneratedSerialDescriptor.k("time_zone", true);
        pluginGeneratedSerialDescriptor.k("volume_level", true);
        pluginGeneratedSerialDescriptor.k("sound_enabled", true);
        pluginGeneratedSerialDescriptor.k("is_tv", true);
        pluginGeneratedSerialDescriptor.k("sd_card_available", true);
        pluginGeneratedSerialDescriptor.k("is_sideload_enabled", true);
        pluginGeneratedSerialDescriptor.k("gaid", true);
        pluginGeneratedSerialDescriptor.k("amazon_advertising_id", true);
        pluginGeneratedSerialDescriptor.k("oit", true);
        pluginGeneratedSerialDescriptor.k("ort", true);
        pluginGeneratedSerialDescriptor.k("obt", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    public b<?>[] childSerializers() {
        i iVar = i.a;
        z1 z1Var = z1.a;
        p0 p0Var = p0.a;
        f0 f0Var = f0.a;
        z0 z0Var = z0.a;
        return new b[]{iVar, a.s(z1Var), a.s(p0Var), f0Var, a.s(z1Var), p0Var, a.s(z1Var), a.s(z1Var), a.s(z1Var), a.s(z1Var), a.s(z1Var), f0Var, p0Var, iVar, p0Var, iVar, a.s(z1Var), a.s(z1Var), a.s(z0Var), a.s(z0Var), a.s(z0Var)};
    }

    public b<?>[] typeParametersSerializers() {
        return g0.a.a(this);
    }
}
