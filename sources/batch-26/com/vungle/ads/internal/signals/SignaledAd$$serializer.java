package com.vungle.ads.internal.signals;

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
import vi.z0;
import vi.z1;
import wh.p;

/* JADX INFO: compiled from: SignaledAd.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class SignaledAd$$serializer implements g0<SignaledAd> {
    public static final SignaledAd$$serializer INSTANCE;
    public static final /* synthetic */ f descriptor;

    private SignaledAd$$serializer() {
    }

    public b<?>[] childSerializers() {
        z1 z1Var = z1.a;
        z0 z0Var = z0.a;
        return new b[]{a.s(z1Var), z0Var, a.s(z1Var), z0Var, p0.a};
    }

    /* JADX INFO: renamed from: deserialize, reason: from bridge method before code generation */
    public SignaledAd m259deserialize(e eVar) {
        long jR;
        Object objX;
        int iY;
        int i;
        long j;
        p.g(eVar, "decoder");
        f descriptor2 = getDescriptor();
        c cVarB = eVar.b(descriptor2);
        Object objX2 = null;
        int i2 = 3;
        if (cVarB.j()) {
            z1 z1Var = z1.a;
            Object objX3 = cVarB.x(descriptor2, 0, z1Var, null);
            long jR2 = cVarB.r(descriptor2, 1);
            objX = cVarB.x(descriptor2, 2, z1Var, null);
            long jR3 = cVarB.r(descriptor2, 3);
            iY = cVarB.y(descriptor2, 4);
            i = 31;
            objX2 = objX3;
            j = jR2;
            jR = jR3;
        } else {
            jR = 0;
            objX = null;
            iY = 0;
            int i3 = 0;
            boolean z = true;
            long jR4 = 0;
            while (z) {
                int iP = cVarB.p(descriptor2);
                if (iP == -1) {
                    z = false;
                } else if (iP == 0) {
                    objX2 = cVarB.x(descriptor2, 0, z1.a, objX2);
                    i3 |= 1;
                } else if (iP == 1) {
                    jR4 = cVarB.r(descriptor2, 1);
                    i3 |= 2;
                } else if (iP == 2) {
                    objX = cVarB.x(descriptor2, 2, z1.a, objX);
                    i3 |= 4;
                } else if (iP == i2) {
                    jR = cVarB.r(descriptor2, i2);
                    i3 |= 8;
                } else {
                    if (iP != 4) {
                        throw new UnknownFieldException(iP);
                    }
                    iY = cVarB.y(descriptor2, 4);
                    i3 |= 16;
                }
                i2 = 3;
            }
            i = i3;
            j = jR4;
        }
        cVarB.c(descriptor2);
        return new SignaledAd(i, (String) objX2, j, (String) objX, jR, iY, null);
    }

    public f getDescriptor() {
        return descriptor;
    }

    public void serialize(ui.f fVar, SignaledAd signaledAd) {
        p.g(fVar, "encoder");
        p.g(signaledAd, "value");
        f descriptor2 = getDescriptor();
        d dVarB = fVar.b(descriptor2);
        SignaledAd.write$Self(signaledAd, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    static {
        SignaledAd$$serializer signaledAd$$serializer = new SignaledAd$$serializer();
        INSTANCE = signaledAd$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.signals.SignaledAd", signaledAd$$serializer, 5);
        pluginGeneratedSerialDescriptor.k("500", true);
        pluginGeneratedSerialDescriptor.k("109", false);
        pluginGeneratedSerialDescriptor.k("107", true);
        pluginGeneratedSerialDescriptor.k("110", true);
        pluginGeneratedSerialDescriptor.k("108", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    public b<?>[] typeParametersSerializers() {
        return g0.a.a(this);
    }
}
