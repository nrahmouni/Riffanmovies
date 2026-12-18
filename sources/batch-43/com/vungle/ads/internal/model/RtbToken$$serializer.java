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

/* JADX INFO: compiled from: RtbToken.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class RtbToken$$serializer implements g0<RtbToken> {
    public static final RtbToken$$serializer INSTANCE;
    public static final /* synthetic */ f descriptor;

    private RtbToken$$serializer() {
    }

    public b<?>[] childSerializers() {
        return new b[]{DeviceNode$.serializer.INSTANCE, a.s(CommonRequestBody$User$.serializer.INSTANCE), a.s(CommonRequestBody$RequestExt$.serializer.INSTANCE), a.s(RtbRequest$.serializer.INSTANCE), p0.a};
    }

    /* JADX INFO: renamed from: deserialize, reason: from bridge method before code generation */
    public RtbToken m22deserialize(e eVar) {
        Object objX;
        int i;
        Object objX2;
        Object objX3;
        int iY;
        Object objA;
        p.g(eVar, "decoder");
        f descriptor2 = getDescriptor();
        c cVarB = eVar.b(descriptor2);
        if (cVarB.j()) {
            objA = cVarB.A(descriptor2, 0, DeviceNode$.serializer.INSTANCE, null);
            objX2 = cVarB.x(descriptor2, 1, CommonRequestBody$User$.serializer.INSTANCE, null);
            Object objX4 = cVarB.x(descriptor2, 2, CommonRequestBody$RequestExt$.serializer.INSTANCE, null);
            objX3 = cVarB.x(descriptor2, 3, RtbRequest$.serializer.INSTANCE, null);
            iY = cVarB.y(descriptor2, 4);
            objX = objX4;
            i = 31;
        } else {
            Object objA2 = null;
            Object objX5 = null;
            objX = null;
            Object objX6 = null;
            int iY2 = 0;
            int i2 = 0;
            boolean z = true;
            while (z) {
                int iP = cVarB.p(descriptor2);
                if (iP == -1) {
                    z = false;
                } else if (iP == 0) {
                    objA2 = cVarB.A(descriptor2, 0, DeviceNode$.serializer.INSTANCE, objA2);
                    i2 |= 1;
                } else if (iP == 1) {
                    objX5 = cVarB.x(descriptor2, 1, CommonRequestBody$User$.serializer.INSTANCE, objX5);
                    i2 |= 2;
                } else if (iP == 2) {
                    objX = cVarB.x(descriptor2, 2, CommonRequestBody$RequestExt$.serializer.INSTANCE, objX);
                    i2 |= 4;
                } else if (iP == 3) {
                    objX6 = cVarB.x(descriptor2, 3, RtbRequest$.serializer.INSTANCE, objX6);
                    i2 |= 8;
                } else {
                    if (iP != 4) {
                        throw new UnknownFieldException(iP);
                    }
                    iY2 = cVarB.y(descriptor2, 4);
                    i2 |= 16;
                }
            }
            i = i2;
            objX2 = objX5;
            objX3 = objX6;
            iY = iY2;
            objA = objA2;
        }
        cVarB.c(descriptor2);
        return new RtbToken(i, (DeviceNode) objA, (CommonRequestBody.User) objX2, (CommonRequestBody.RequestExt) objX, (RtbRequest) objX3, iY, (u1) null);
    }

    public f getDescriptor() {
        return descriptor;
    }

    public void serialize(ui.f fVar, RtbToken rtbToken) {
        p.g(fVar, "encoder");
        p.g(rtbToken, "value");
        f descriptor2 = getDescriptor();
        d dVarB = fVar.b(descriptor2);
        RtbToken.write$Self(rtbToken, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    static {
        RtbToken$$serializer rtbToken$$serializer = new RtbToken$$serializer();
        INSTANCE = rtbToken$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.RtbToken", rtbToken$$serializer, 5);
        pluginGeneratedSerialDescriptor.k("device", false);
        pluginGeneratedSerialDescriptor.k("user", true);
        pluginGeneratedSerialDescriptor.k("ext", true);
        pluginGeneratedSerialDescriptor.k("request", true);
        pluginGeneratedSerialDescriptor.k("ordinal_view", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    public b<?>[] typeParametersSerializers() {
        return g0.a.a(this);
    }
}
