package com.vungle.ads.internal.model;

import com.vungle.ads.fpd.FirstPartyData;
import com.vungle.ads.fpd.FirstPartyData$;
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
import wh.p;

/* JADX INFO: compiled from: CommonRequestBody.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class CommonRequestBody$User$$serializer implements g0<CommonRequestBody.User> {
    public static final CommonRequestBody$User$$serializer INSTANCE;
    public static final /* synthetic */ f descriptor;

    private CommonRequestBody$User$$serializer() {
    }

    public b<?>[] childSerializers() {
        return new b[]{a.s(CommonRequestBody$GDPR$$serializer.INSTANCE), a.s(CommonRequestBody$CCPA$$serializer.INSTANCE), a.s(CommonRequestBody$COPPA$$serializer.INSTANCE), a.s(FirstPartyData$.serializer.INSTANCE), a.s(CommonRequestBody$IAB$$serializer.INSTANCE)};
    }

    /* JADX INFO: renamed from: deserialize, reason: from bridge method before code generation */
    public CommonRequestBody.User m40deserialize(e eVar) {
        Object objX;
        int i;
        Object objX2;
        Object objX3;
        Object objX4;
        Object objX5;
        p.g(eVar, "decoder");
        f descriptor2 = getDescriptor();
        c cVarB = eVar.b(descriptor2);
        if (cVarB.j()) {
            objX = cVarB.x(descriptor2, 0, CommonRequestBody$GDPR$$serializer.INSTANCE, null);
            objX2 = cVarB.x(descriptor2, 1, CommonRequestBody$CCPA$$serializer.INSTANCE, null);
            objX3 = cVarB.x(descriptor2, 2, CommonRequestBody$COPPA$$serializer.INSTANCE, null);
            objX4 = cVarB.x(descriptor2, 3, FirstPartyData$.serializer.INSTANCE, null);
            objX5 = cVarB.x(descriptor2, 4, CommonRequestBody$IAB$$serializer.INSTANCE, null);
            i = 31;
        } else {
            objX = null;
            Object objX6 = null;
            Object objX7 = null;
            Object objX8 = null;
            Object objX9 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iP = cVarB.p(descriptor2);
                if (iP == -1) {
                    z = false;
                } else if (iP == 0) {
                    objX = cVarB.x(descriptor2, 0, CommonRequestBody$GDPR$$serializer.INSTANCE, objX);
                    i2 |= 1;
                } else if (iP == 1) {
                    objX6 = cVarB.x(descriptor2, 1, CommonRequestBody$CCPA$$serializer.INSTANCE, objX6);
                    i2 |= 2;
                } else if (iP == 2) {
                    objX7 = cVarB.x(descriptor2, 2, CommonRequestBody$COPPA$$serializer.INSTANCE, objX7);
                    i2 |= 4;
                } else if (iP == 3) {
                    objX8 = cVarB.x(descriptor2, 3, FirstPartyData$.serializer.INSTANCE, objX8);
                    i2 |= 8;
                } else {
                    if (iP != 4) {
                        throw new UnknownFieldException(iP);
                    }
                    objX9 = cVarB.x(descriptor2, 4, CommonRequestBody$IAB$$serializer.INSTANCE, objX9);
                    i2 |= 16;
                }
            }
            i = i2;
            objX2 = objX6;
            objX3 = objX7;
            objX4 = objX8;
            objX5 = objX9;
        }
        cVarB.c(descriptor2);
        return new CommonRequestBody.User(i, (CommonRequestBody.GDPR) objX, (CommonRequestBody.CCPA) objX2, (CommonRequestBody.COPPA) objX3, (FirstPartyData) objX4, (CommonRequestBody.IAB) objX5, (u1) null);
    }

    public f getDescriptor() {
        return descriptor;
    }

    public void serialize(ui.f fVar, CommonRequestBody.User user) {
        p.g(fVar, "encoder");
        p.g(user, "value");
        f descriptor2 = getDescriptor();
        d dVarB = fVar.b(descriptor2);
        CommonRequestBody.User.write$Self(user, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    static {
        CommonRequestBody$User$$serializer commonRequestBody$User$$serializer = new CommonRequestBody$User$$serializer();
        INSTANCE = commonRequestBody$User$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.CommonRequestBody.User", commonRequestBody$User$$serializer, 5);
        pluginGeneratedSerialDescriptor.k("gdpr", true);
        pluginGeneratedSerialDescriptor.k("ccpa", true);
        pluginGeneratedSerialDescriptor.k("coppa", true);
        pluginGeneratedSerialDescriptor.k("fpd", true);
        pluginGeneratedSerialDescriptor.k("iab", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    public b<?>[] typeParametersSerializers() {
        return g0.a.a(this);
    }
}
