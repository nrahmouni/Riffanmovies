package com.vungle.ads.internal.signals;

import com.squareup.picasso.Dispatcher;
import com.vungle.ads.internal.model.UnclosedAd$;
import java.util.List;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import ri.b;
import ti.f;
import ui.c;
import ui.d;
import ui.e;
import vi.g0;
import vi.p0;
import vi.z0;
import vi.z1;
import wh.p;

/* JADX INFO: compiled from: SessionData.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class SessionData$$serializer implements g0<SessionData> {
    public static final SessionData$$serializer INSTANCE;
    public static final /* synthetic */ f descriptor;

    private SessionData$$serializer() {
    }

    public b<?>[] childSerializers() {
        p0 p0Var = p0.a;
        z0 z0Var = z0.a;
        return new b[]{p0Var, z1.a, z0Var, new vi.f(SignaledAd$$serializer.INSTANCE), z0Var, p0Var, new vi.f(UnclosedAd$.serializer.INSTANCE)};
    }

    /* JADX INFO: renamed from: deserialize, reason: from bridge method before code generation */
    public SessionData m258deserialize(e eVar) {
        int i;
        Object objA;
        Object objA2;
        int i2;
        int i3;
        String str;
        long j;
        long j2;
        p.g(eVar, "decoder");
        f descriptor2 = getDescriptor();
        c cVarB = eVar.b(descriptor2);
        int i4 = 2;
        if (cVarB.j()) {
            int iY = cVarB.y(descriptor2, 0);
            String strU = cVarB.u(descriptor2, 1);
            long jR = cVarB.r(descriptor2, 2);
            objA2 = cVarB.A(descriptor2, 3, new vi.f(SignaledAd$$serializer.INSTANCE), null);
            long jR2 = cVarB.r(descriptor2, 4);
            int iY2 = cVarB.y(descriptor2, 5);
            objA = cVarB.A(descriptor2, 6, new vi.f(UnclosedAd$.serializer.INSTANCE), null);
            i2 = iY;
            i = iY2;
            j2 = jR2;
            str = strU;
            j = jR;
            i3 = 127;
        } else {
            long jR3 = 0;
            String strU2 = null;
            Object objA3 = null;
            boolean z = true;
            int iY3 = 0;
            int i5 = 0;
            long jR4 = 0;
            int iY4 = 0;
            Object objA4 = null;
            while (z) {
                int iP = cVarB.p(descriptor2);
                switch (iP) {
                    case -1:
                        z = false;
                        break;
                    case 0:
                        i5 |= 1;
                        iY3 = cVarB.y(descriptor2, 0);
                        break;
                    case 1:
                        strU2 = cVarB.u(descriptor2, 1);
                        i5 |= 2;
                        break;
                    case 2:
                        jR4 = cVarB.r(descriptor2, i4);
                        i5 |= 4;
                        break;
                    case 3:
                        objA3 = cVarB.A(descriptor2, 3, new vi.f(SignaledAd$$serializer.INSTANCE), objA3);
                        i5 |= 8;
                        i4 = 2;
                        break;
                    case 4:
                        jR3 = cVarB.r(descriptor2, 4);
                        i5 |= 16;
                        i4 = 2;
                        break;
                    case Dispatcher.HUNTER_RETRY /* 5 */:
                        iY4 = cVarB.y(descriptor2, 5);
                        i5 |= 32;
                        i4 = 2;
                        break;
                    case Dispatcher.HUNTER_DECODE_FAILED /* 6 */:
                        objA4 = cVarB.A(descriptor2, 6, new vi.f(UnclosedAd$.serializer.INSTANCE), objA4);
                        i5 |= 64;
                        i4 = 2;
                        break;
                    default:
                        throw new UnknownFieldException(iP);
                }
            }
            i = iY4;
            objA = objA4;
            objA2 = objA3;
            long j3 = jR3;
            i2 = iY3;
            i3 = i5;
            str = strU2;
            j = jR4;
            j2 = j3;
        }
        cVarB.c(descriptor2);
        return new SessionData(i3, i2, str, j, (List) objA2, j2, i, (List) objA, null);
    }

    public f getDescriptor() {
        return descriptor;
    }

    public void serialize(ui.f fVar, SessionData sessionData) {
        p.g(fVar, "encoder");
        p.g(sessionData, "value");
        f descriptor2 = getDescriptor();
        d dVarB = fVar.b(descriptor2);
        SessionData.write$Self(sessionData, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    static {
        SessionData$$serializer sessionData$$serializer = new SessionData$$serializer();
        INSTANCE = sessionData$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.signals.SessionData", sessionData$$serializer, 7);
        pluginGeneratedSerialDescriptor.k("103", false);
        pluginGeneratedSerialDescriptor.k("101", true);
        pluginGeneratedSerialDescriptor.k("100", true);
        pluginGeneratedSerialDescriptor.k("106", true);
        pluginGeneratedSerialDescriptor.k("102", true);
        pluginGeneratedSerialDescriptor.k("104", true);
        pluginGeneratedSerialDescriptor.k("105", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    public b<?>[] typeParametersSerializers() {
        return g0.a.a(this);
    }
}
