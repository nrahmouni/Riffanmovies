package com.vungle.ads.internal.model;

import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import ri.b;
import ti.f;
import ui.c;
import ui.d;
import ui.e;
import vi.g0;
import vi.z1;
import wh.p;

/* JADX INFO: compiled from: CommonRequestBody.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class CommonRequestBody$CCPA$$serializer implements g0<CommonRequestBody.CCPA> {
    public static final CommonRequestBody$CCPA$$serializer INSTANCE;
    public static final /* synthetic */ f descriptor;

    private CommonRequestBody$CCPA$$serializer() {
    }

    public b<?>[] childSerializers() {
        return new b[]{z1.a};
    }

    /* JADX INFO: renamed from: deserialize, reason: from bridge method before code generation */
    public CommonRequestBody.CCPA m34deserialize(e eVar) {
        String strU;
        p.g(eVar, "decoder");
        f descriptor2 = getDescriptor();
        c cVarB = eVar.b(descriptor2);
        int i = 1;
        if (cVarB.j()) {
            strU = cVarB.u(descriptor2, 0);
        } else {
            strU = null;
            int i2 = 0;
            while (i != 0) {
                int iP = cVarB.p(descriptor2);
                if (iP == -1) {
                    i = 0;
                } else {
                    if (iP != 0) {
                        throw new UnknownFieldException(iP);
                    }
                    strU = cVarB.u(descriptor2, 0);
                    i2 |= 1;
                }
            }
            i = i2;
        }
        cVarB.c(descriptor2);
        return new CommonRequestBody.CCPA(i, strU, null);
    }

    public f getDescriptor() {
        return descriptor;
    }

    public void serialize(ui.f fVar, CommonRequestBody.CCPA ccpa) {
        p.g(fVar, "encoder");
        p.g(ccpa, "value");
        f descriptor2 = getDescriptor();
        d dVarB = fVar.b(descriptor2);
        CommonRequestBody.CCPA.write$Self(ccpa, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    static {
        CommonRequestBody$CCPA$$serializer commonRequestBody$CCPA$$serializer = new CommonRequestBody$CCPA$$serializer();
        INSTANCE = commonRequestBody$CCPA$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.CommonRequestBody.CCPA", commonRequestBody$CCPA$$serializer, 1);
        pluginGeneratedSerialDescriptor.k("status", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    public b<?>[] typeParametersSerializers() {
        return g0.a.a(this);
    }
}
