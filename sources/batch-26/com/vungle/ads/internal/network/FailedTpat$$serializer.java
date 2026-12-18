package com.vungle.ads.internal.network;

import com.squareup.picasso.Dispatcher;
import java.util.Map;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import ti.f;
import ui.c;
import ui.d;
import ui.e;
import vi.g0;
import vi.p0;
import vi.t0;
import vi.u1;
import vi.z1;
import wh.p;

/* JADX INFO: compiled from: TpatSender.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class FailedTpat$$serializer implements g0<FailedTpat> {
    public static final FailedTpat$$serializer INSTANCE;
    public static final /* synthetic */ f descriptor;

    private FailedTpat$$serializer() {
    }

    public ri.b<?>[] childSerializers() {
        z1 z1Var = z1.a;
        p0 p0Var = p0.a;
        return new ri.b[]{HttpMethod$.serializer.INSTANCE, si.a.s(new t0(z1Var, z1Var)), si.a.s(z1Var), p0Var, p0Var, si.a.s(z1Var)};
    }

    /* JADX INFO: renamed from: deserialize, reason: from bridge method before code generation */
    public FailedTpat m245deserialize(e eVar) {
        int i;
        int i2;
        Object objA;
        Object objX;
        Object objX2;
        Object objX3;
        int i3;
        p.g(eVar, "decoder");
        f descriptor2 = getDescriptor();
        c cVarB = eVar.b(descriptor2);
        int i4 = 5;
        if (cVarB.j()) {
            objA = cVarB.A(descriptor2, 0, HttpMethod$.serializer.INSTANCE, null);
            z1 z1Var = z1.a;
            objX = cVarB.x(descriptor2, 1, new t0(z1Var, z1Var), null);
            objX2 = cVarB.x(descriptor2, 2, z1Var, null);
            int iY = cVarB.y(descriptor2, 3);
            int iY2 = cVarB.y(descriptor2, 4);
            objX3 = cVarB.x(descriptor2, 5, z1Var, null);
            i = iY;
            i3 = iY2;
            i2 = 63;
        } else {
            Object objA2 = null;
            Object objX4 = null;
            Object objX5 = null;
            Object objX6 = null;
            boolean z = true;
            int iY3 = 0;
            int iY4 = 0;
            int i5 = 0;
            while (z) {
                int iP = cVarB.p(descriptor2);
                switch (iP) {
                    case -1:
                        z = false;
                        continue;
                    case 0:
                        objA2 = cVarB.A(descriptor2, 0, HttpMethod$.serializer.INSTANCE, objA2);
                        i5 |= 1;
                        i4 = 5;
                        continue;
                    case 1:
                        z1 z1Var2 = z1.a;
                        objX4 = cVarB.x(descriptor2, 1, new t0(z1Var2, z1Var2), objX4);
                        i5 |= 2;
                        i4 = 5;
                        break;
                    case 2:
                        objX5 = cVarB.x(descriptor2, 2, z1.a, objX5);
                        i5 |= 4;
                        break;
                    case 3:
                        iY3 = cVarB.y(descriptor2, 3);
                        i5 |= 8;
                        break;
                    case 4:
                        iY4 = cVarB.y(descriptor2, 4);
                        i5 |= 16;
                        break;
                    case Dispatcher.HUNTER_RETRY /* 5 */:
                        objX6 = cVarB.x(descriptor2, i4, z1.a, objX6);
                        i5 |= 32;
                        break;
                    default:
                        throw new UnknownFieldException(iP);
                }
            }
            i = iY3;
            i2 = i5;
            objA = objA2;
            objX = objX4;
            objX2 = objX5;
            objX3 = objX6;
            i3 = iY4;
        }
        cVarB.c(descriptor2);
        return new FailedTpat(i2, (HttpMethod) objA, (Map) objX, (String) objX2, i, i3, (String) objX3, (u1) null);
    }

    public f getDescriptor() {
        return descriptor;
    }

    public void serialize(ui.f fVar, FailedTpat failedTpat) {
        p.g(fVar, "encoder");
        p.g(failedTpat, "value");
        f descriptor2 = getDescriptor();
        d dVarB = fVar.b(descriptor2);
        FailedTpat.write$Self(failedTpat, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    static {
        FailedTpat$$serializer failedTpat$$serializer = new FailedTpat$$serializer();
        INSTANCE = failedTpat$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.network.FailedTpat", failedTpat$$serializer, 6);
        pluginGeneratedSerialDescriptor.k("method", true);
        pluginGeneratedSerialDescriptor.k("headers", true);
        pluginGeneratedSerialDescriptor.k("body", true);
        pluginGeneratedSerialDescriptor.k("retryAttempt", true);
        pluginGeneratedSerialDescriptor.k("retryCount", false);
        pluginGeneratedSerialDescriptor.k("tpatKey", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    public ri.b<?>[] typeParametersSerializers() {
        return g0.a.a(this);
    }
}
