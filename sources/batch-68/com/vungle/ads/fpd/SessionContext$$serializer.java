package com.vungle.ads.fpd;

import io.bidmachine.media3.exoplayer.mediacodec.MediaCodecInfo;
import java.util.List;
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
import vi.p0;
import vi.z1;
import wh.p;

/* JADX INFO: compiled from: SessionContext.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class SessionContext$$serializer implements g0<SessionContext> {
    public static final SessionContext$$serializer INSTANCE;
    public static final /* synthetic */ f descriptor;

    private SessionContext$$serializer() {
    }

    /* JADX INFO: renamed from: deserialize, reason: from bridge method before code generation */
    public SessionContext m24deserialize(e eVar) {
        Object objX;
        Object objX2;
        Object obj;
        Object objX3;
        Object objX4;
        Object objX5;
        Object objX6;
        Object objX7;
        Object objX8;
        int i;
        Object objX9;
        Object objX10;
        Object objX11;
        p.g(eVar, "decoder");
        f descriptor2 = getDescriptor();
        c cVarB = eVar.b(descriptor2);
        Object objX12 = null;
        if (cVarB.j()) {
            f0 f0Var = f0.a;
            objX11 = cVarB.x(descriptor2, 0, f0Var, null);
            z1 z1Var = z1.a;
            Object objX13 = cVarB.x(descriptor2, 1, z1Var, null);
            p0 p0Var = p0.a;
            objX7 = cVarB.x(descriptor2, 2, p0Var, null);
            objX10 = cVarB.x(descriptor2, 3, p0Var, null);
            Object objX14 = cVarB.x(descriptor2, 4, f0Var, null);
            objX6 = cVarB.x(descriptor2, 5, z1Var, null);
            objX9 = cVarB.x(descriptor2, 6, new vi.f(z1Var), null);
            objX8 = cVarB.x(descriptor2, 7, f0Var, null);
            objX4 = cVarB.x(descriptor2, 8, f0Var, null);
            objX = cVarB.x(descriptor2, 9, p0Var, null);
            objX3 = cVarB.x(descriptor2, 10, p0Var, null);
            objX5 = cVarB.x(descriptor2, 11, f0Var, null);
            obj = objX13;
            objX2 = objX14;
            i = 4095;
        } else {
            int i3 = 0;
            boolean z = true;
            Object objX15 = null;
            Object objX16 = null;
            Object objX17 = null;
            objX = null;
            Object objX18 = null;
            Object objX19 = null;
            Object objX20 = null;
            Object objX21 = null;
            Object objX22 = null;
            Object objX23 = null;
            objX2 = null;
            while (z) {
                int iP = cVarB.p(descriptor2);
                switch (iP) {
                    case MediaCodecInfo.MAX_SUPPORTED_INSTANCES_UNKNOWN /* -1 */:
                        z = false;
                        objX15 = objX15;
                        break;
                    case 0:
                        objX12 = cVarB.x(descriptor2, 0, f0.a, objX12);
                        i3 |= 1;
                        objX15 = objX15;
                        break;
                    case 1:
                        objX15 = cVarB.x(descriptor2, 1, z1.a, objX15);
                        i3 |= 2;
                        objX12 = objX12;
                        break;
                    case 2:
                        objX16 = cVarB.x(descriptor2, 2, p0.a, objX16);
                        i3 |= 4;
                        objX12 = objX12;
                        break;
                    case 3:
                        objX23 = cVarB.x(descriptor2, 3, p0.a, objX23);
                        i3 |= 8;
                        objX12 = objX12;
                        break;
                    case 4:
                        objX2 = cVarB.x(descriptor2, 4, f0.a, objX2);
                        i3 |= 16;
                        objX12 = objX12;
                        break;
                    case 5:
                        objX22 = cVarB.x(descriptor2, 5, z1.a, objX22);
                        i3 |= 32;
                        objX12 = objX12;
                        break;
                    case 6:
                        objX19 = cVarB.x(descriptor2, 6, new vi.f(z1.a), objX19);
                        i3 |= 64;
                        objX12 = objX12;
                        break;
                    case 7:
                        objX21 = cVarB.x(descriptor2, 7, f0.a, objX21);
                        i3 |= 128;
                        objX12 = objX12;
                        break;
                    case 8:
                        objX18 = cVarB.x(descriptor2, 8, f0.a, objX18);
                        i3 |= 256;
                        objX12 = objX12;
                        break;
                    case 9:
                        objX = cVarB.x(descriptor2, 9, p0.a, objX);
                        i3 |= 512;
                        objX12 = objX12;
                        break;
                    case 10:
                        objX17 = cVarB.x(descriptor2, 10, p0.a, objX17);
                        i3 |= 1024;
                        objX12 = objX12;
                        break;
                    case 11:
                        objX20 = cVarB.x(descriptor2, 11, f0.a, objX20);
                        i3 |= 2048;
                        objX12 = objX12;
                        break;
                    default:
                        throw new UnknownFieldException(iP);
                }
            }
            obj = objX15;
            objX3 = objX17;
            objX4 = objX18;
            objX5 = objX20;
            objX6 = objX22;
            objX7 = objX16;
            objX8 = objX21;
            i = i3;
            objX9 = objX19;
            objX10 = objX23;
            objX11 = objX12;
        }
        cVarB.c(descriptor2);
        return new SessionContext(i, (Float) objX11, (String) obj, (Integer) objX7, (Integer) objX10, (Float) objX2, (String) objX6, (List) objX9, (Float) objX8, (Float) objX4, (Integer) objX, (Integer) objX3, (Float) objX5, null);
    }

    public f getDescriptor() {
        return descriptor;
    }

    public void serialize(ui.f fVar, SessionContext sessionContext) {
        p.g(fVar, "encoder");
        p.g(sessionContext, "value");
        f descriptor2 = getDescriptor();
        d dVarB = fVar.b(descriptor2);
        SessionContext.write$Self(sessionContext, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    static {
        SessionContext$$serializer sessionContext$$serializer = new SessionContext$$serializer();
        INSTANCE = sessionContext$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.vungle.ads.fpd.SessionContext", sessionContext$$serializer, 12);
        pluginGeneratedSerialDescriptor.k("level_percentile", true);
        pluginGeneratedSerialDescriptor.k("page", true);
        pluginGeneratedSerialDescriptor.k("time_spent", true);
        pluginGeneratedSerialDescriptor.k("signup_date", true);
        pluginGeneratedSerialDescriptor.k("user_score_percentile", true);
        pluginGeneratedSerialDescriptor.k("user_id", true);
        pluginGeneratedSerialDescriptor.k("friends", true);
        pluginGeneratedSerialDescriptor.k("user_level_percentile", true);
        pluginGeneratedSerialDescriptor.k("health_percentile", true);
        pluginGeneratedSerialDescriptor.k("session_start_time", true);
        pluginGeneratedSerialDescriptor.k("session_duration", true);
        pluginGeneratedSerialDescriptor.k("in_game_purchases_usd", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    public b<?>[] childSerializers() {
        f0 f0Var = f0.a;
        z1 z1Var = z1.a;
        p0 p0Var = p0.a;
        return new b[]{a.s(f0Var), a.s(z1Var), a.s(p0Var), a.s(p0Var), a.s(f0Var), a.s(z1Var), a.s(new vi.f(z1Var)), a.s(f0Var), a.s(f0Var), a.s(p0Var), a.s(p0Var), a.s(f0Var)};
    }

    public b<?>[] typeParametersSerializers() {
        return g0.a.a(this);
    }
}
