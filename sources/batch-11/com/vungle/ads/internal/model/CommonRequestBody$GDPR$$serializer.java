package com.vungle.ads.internal.model;

import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import ri.b;
import ti.f;
import ui.c;
import ui.d;
import ui.e;
import vi.g0;
import vi.z0;
import vi.z1;
import wh.p;

/* JADX INFO: compiled from: CommonRequestBody.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class CommonRequestBody$GDPR$$serializer implements g0<CommonRequestBody.GDPR> {
    public static final CommonRequestBody$GDPR$$serializer INSTANCE;
    public static final /* synthetic */ f descriptor;

    private CommonRequestBody$GDPR$$serializer() {
    }

    public b<?>[] childSerializers() {
        z1 z1Var = z1.a;
        return new b[]{z1Var, z1Var, z0.a, z1Var};
    }

    /* JADX INFO: renamed from: deserialize, reason: from bridge method before code generation */
    public CommonRequestBody.GDPR m36deserialize(e eVar) {
        String str;
        String strU;
        int i;
        String str2;
        long j;
        p.g(eVar, "decoder");
        f descriptor2 = getDescriptor();
        c cVarB = eVar.b(descriptor2);
        if (cVarB.j()) {
            String strU2 = cVarB.u(descriptor2, 0);
            String strU3 = cVarB.u(descriptor2, 1);
            long jR = cVarB.r(descriptor2, 2);
            str = strU2;
            strU = cVarB.u(descriptor2, 3);
            i = 15;
            str2 = strU3;
            j = jR;
        } else {
            String strU4 = null;
            String strU5 = null;
            boolean z = true;
            long jR2 = 0;
            String strU6 = null;
            int i2 = 0;
            while (z) {
                int iP = cVarB.p(descriptor2);
                if (iP == -1) {
                    z = false;
                } else if (iP == 0) {
                    strU4 = cVarB.u(descriptor2, 0);
                    i2 |= 1;
                } else if (iP == 1) {
                    strU5 = cVarB.u(descriptor2, 1);
                    i2 |= 2;
                } else if (iP == 2) {
                    jR2 = cVarB.r(descriptor2, 2);
                    i2 |= 4;
                } else {
                    if (iP != 3) {
                        throw new UnknownFieldException(iP);
                    }
                    strU6 = cVarB.u(descriptor2, 3);
                    i2 |= 8;
                }
            }
            str = strU4;
            strU = strU6;
            i = i2;
            str2 = strU5;
            j = jR2;
        }
        cVarB.c(descriptor2);
        return new CommonRequestBody.GDPR(i, str, str2, j, strU, null);
    }

    public f getDescriptor() {
        return descriptor;
    }

    public void serialize(ui.f fVar, CommonRequestBody.GDPR gdpr) {
        p.g(fVar, "encoder");
        p.g(gdpr, "value");
        f descriptor2 = getDescriptor();
        d dVarB = fVar.b(descriptor2);
        CommonRequestBody.GDPR.write$Self(gdpr, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    static {
        CommonRequestBody$GDPR$$serializer commonRequestBody$GDPR$$serializer = new CommonRequestBody$GDPR$$serializer();
        INSTANCE = commonRequestBody$GDPR$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.CommonRequestBody.GDPR", commonRequestBody$GDPR$$serializer, 4);
        pluginGeneratedSerialDescriptor.k("consent_status", false);
        pluginGeneratedSerialDescriptor.k("consent_source", false);
        pluginGeneratedSerialDescriptor.k("consent_timestamp", false);
        pluginGeneratedSerialDescriptor.k("consent_message_version", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    public b<?>[] typeParametersSerializers() {
        return g0.a.a(this);
    }
}
