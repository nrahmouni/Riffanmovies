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
import vi.u1;
import vi.z1;
import wh.p;

/* JADX INFO: compiled from: RtbToken.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class RtbRequest$$serializer implements g0<RtbRequest> {
    public static final RtbRequest$$serializer INSTANCE;
    public static final /* synthetic */ f descriptor;

    private RtbRequest$$serializer() {
    }

    public b<?>[] childSerializers() {
        return new b[]{a.s(z1.a)};
    }

    /* JADX INFO: renamed from: deserialize, reason: from bridge method before code generation */
    public RtbRequest m63deserialize(e eVar) {
        Object objX;
        p.g(eVar, "decoder");
        f descriptor2 = getDescriptor();
        c cVarB = eVar.b(descriptor2);
        int i = 1;
        if (cVarB.j()) {
            objX = cVarB.x(descriptor2, 0, z1.a, null);
        } else {
            objX = null;
            int i2 = 0;
            while (i != 0) {
                int iP = cVarB.p(descriptor2);
                if (iP == -1) {
                    i = 0;
                } else {
                    if (iP != 0) {
                        throw new UnknownFieldException(iP);
                    }
                    objX = cVarB.x(descriptor2, 0, z1.a, objX);
                    i2 |= 1;
                }
            }
            i = i2;
        }
        cVarB.c(descriptor2);
        return new RtbRequest(i, (String) objX, (u1) null);
    }

    public f getDescriptor() {
        return descriptor;
    }

    public void serialize(ui.f fVar, RtbRequest rtbRequest) {
        p.g(fVar, "encoder");
        p.g(rtbRequest, "value");
        f descriptor2 = getDescriptor();
        d dVarB = fVar.b(descriptor2);
        RtbRequest.write$Self(rtbRequest, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    static {
        RtbRequest$$serializer rtbRequest$$serializer = new RtbRequest$$serializer();
        INSTANCE = rtbRequest$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.RtbRequest", rtbRequest$$serializer, 1);
        pluginGeneratedSerialDescriptor.k("sdk_user_agent", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    public b<?>[] typeParametersSerializers() {
        return g0.a.a(this);
    }
}
