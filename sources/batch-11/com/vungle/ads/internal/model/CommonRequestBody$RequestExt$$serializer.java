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
import vi.z0;
import vi.z1;
import wh.p;

/* JADX INFO: compiled from: CommonRequestBody.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class CommonRequestBody$RequestExt$$serializer implements g0<CommonRequestBody.RequestExt> {
    public static final CommonRequestBody$RequestExt$$serializer INSTANCE;
    public static final /* synthetic */ f descriptor;

    private CommonRequestBody$RequestExt$$serializer() {
    }

    public b<?>[] childSerializers() {
        z1 z1Var = z1.a;
        return new b[]{a.s(z1Var), a.s(z1Var), a.s(z0.a)};
    }

    /* JADX INFO: renamed from: deserialize, reason: from bridge method before code generation */
    public CommonRequestBody.RequestExt m38deserialize(e eVar) {
        Object objX;
        Object obj;
        Object objX2;
        int i;
        p.g(eVar, "decoder");
        f descriptor2 = getDescriptor();
        c cVarB = eVar.b(descriptor2);
        Object objX3 = null;
        if (cVarB.j()) {
            z1 z1Var = z1.a;
            Object objX4 = cVarB.x(descriptor2, 0, z1Var, null);
            objX = cVarB.x(descriptor2, 1, z1Var, null);
            objX2 = cVarB.x(descriptor2, 2, z0.a, null);
            i = 7;
            obj = objX4;
        } else {
            objX = null;
            Object objX5 = null;
            int i2 = 0;
            boolean z = true;
            while (z) {
                int iP = cVarB.p(descriptor2);
                if (iP == -1) {
                    z = false;
                } else if (iP == 0) {
                    objX3 = cVarB.x(descriptor2, 0, z1.a, objX3);
                    i2 |= 1;
                } else if (iP == 1) {
                    objX = cVarB.x(descriptor2, 1, z1.a, objX);
                    i2 |= 2;
                } else {
                    if (iP != 2) {
                        throw new UnknownFieldException(iP);
                    }
                    objX5 = cVarB.x(descriptor2, 2, z0.a, objX5);
                    i2 |= 4;
                }
            }
            obj = objX3;
            objX2 = objX5;
            i = i2;
        }
        cVarB.c(descriptor2);
        return new CommonRequestBody.RequestExt(i, (String) obj, (String) objX, (Long) objX2, (u1) null);
    }

    public f getDescriptor() {
        return descriptor;
    }

    public void serialize(ui.f fVar, CommonRequestBody.RequestExt requestExt) {
        p.g(fVar, "encoder");
        p.g(requestExt, "value");
        f descriptor2 = getDescriptor();
        d dVarB = fVar.b(descriptor2);
        CommonRequestBody.RequestExt.write$Self(requestExt, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    static {
        CommonRequestBody$RequestExt$$serializer commonRequestBody$RequestExt$$serializer = new CommonRequestBody$RequestExt$$serializer();
        INSTANCE = commonRequestBody$RequestExt$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.CommonRequestBody.RequestExt", commonRequestBody$RequestExt$$serializer, 3);
        pluginGeneratedSerialDescriptor.k("config_extension", true);
        pluginGeneratedSerialDescriptor.k("signals", true);
        pluginGeneratedSerialDescriptor.k("config_last_validated_ts", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    public b<?>[] typeParametersSerializers() {
        return g0.a.a(this);
    }
}
