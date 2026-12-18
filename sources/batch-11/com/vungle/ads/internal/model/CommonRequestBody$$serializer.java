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
import wh.p;

/* JADX INFO: compiled from: CommonRequestBody.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class CommonRequestBody$$serializer implements g0<CommonRequestBody> {
    public static final CommonRequestBody$$serializer INSTANCE;
    public static final /* synthetic */ f descriptor;

    private CommonRequestBody$$serializer() {
    }

    public b<?>[] childSerializers() {
        return new b[]{DeviceNode$$serializer.INSTANCE, a.s(AppNode$.serializer.INSTANCE), a.s(CommonRequestBody$User$$serializer.INSTANCE), a.s(CommonRequestBody$RequestExt$$serializer.INSTANCE), a.s(CommonRequestBody$RequestParam$$serializer.INSTANCE)};
    }

    /* JADX INFO: renamed from: deserialize, reason: from bridge method before code generation */
    public CommonRequestBody m32deserialize(e eVar) {
        Object objA;
        int i;
        Object objX;
        Object objX2;
        Object objX3;
        Object objX4;
        p.g(eVar, "decoder");
        f descriptor2 = getDescriptor();
        c cVarB = eVar.b(descriptor2);
        if (cVarB.j()) {
            objA = cVarB.A(descriptor2, 0, DeviceNode$$serializer.INSTANCE, null);
            objX = cVarB.x(descriptor2, 1, AppNode$.serializer.INSTANCE, null);
            objX2 = cVarB.x(descriptor2, 2, CommonRequestBody$User$$serializer.INSTANCE, null);
            objX3 = cVarB.x(descriptor2, 3, CommonRequestBody$RequestExt$$serializer.INSTANCE, null);
            objX4 = cVarB.x(descriptor2, 4, CommonRequestBody$RequestParam$$serializer.INSTANCE, null);
            i = 31;
        } else {
            objA = null;
            Object objX5 = null;
            Object objX6 = null;
            Object objX7 = null;
            Object objX8 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iP = cVarB.p(descriptor2);
                if (iP == -1) {
                    z = false;
                } else if (iP == 0) {
                    objA = cVarB.A(descriptor2, 0, DeviceNode$$serializer.INSTANCE, objA);
                    i2 |= 1;
                } else if (iP == 1) {
                    objX5 = cVarB.x(descriptor2, 1, AppNode$.serializer.INSTANCE, objX5);
                    i2 |= 2;
                } else if (iP == 2) {
                    objX6 = cVarB.x(descriptor2, 2, CommonRequestBody$User$$serializer.INSTANCE, objX6);
                    i2 |= 4;
                } else if (iP == 3) {
                    objX7 = cVarB.x(descriptor2, 3, CommonRequestBody$RequestExt$$serializer.INSTANCE, objX7);
                    i2 |= 8;
                } else {
                    if (iP != 4) {
                        throw new UnknownFieldException(iP);
                    }
                    objX8 = cVarB.x(descriptor2, 4, CommonRequestBody$RequestParam$$serializer.INSTANCE, objX8);
                    i2 |= 16;
                }
            }
            i = i2;
            objX = objX5;
            objX2 = objX6;
            objX3 = objX7;
            objX4 = objX8;
        }
        cVarB.c(descriptor2);
        return new CommonRequestBody(i, (DeviceNode) objA, (AppNode) objX, (CommonRequestBody.User) objX2, (CommonRequestBody.RequestExt) objX3, (CommonRequestBody.RequestParam) objX4, (u1) null);
    }

    public f getDescriptor() {
        return descriptor;
    }

    public void serialize(ui.f fVar, CommonRequestBody commonRequestBody) {
        p.g(fVar, "encoder");
        p.g(commonRequestBody, "value");
        f descriptor2 = getDescriptor();
        d dVarB = fVar.b(descriptor2);
        CommonRequestBody.write$Self(commonRequestBody, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    static {
        CommonRequestBody$$serializer commonRequestBody$$serializer = new CommonRequestBody$$serializer();
        INSTANCE = commonRequestBody$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.CommonRequestBody", commonRequestBody$$serializer, 5);
        pluginGeneratedSerialDescriptor.k("device", false);
        pluginGeneratedSerialDescriptor.k("app", true);
        pluginGeneratedSerialDescriptor.k("user", true);
        pluginGeneratedSerialDescriptor.k("ext", true);
        pluginGeneratedSerialDescriptor.k("request", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    public b<?>[] typeParametersSerializers() {
        return g0.a.a(this);
    }
}
