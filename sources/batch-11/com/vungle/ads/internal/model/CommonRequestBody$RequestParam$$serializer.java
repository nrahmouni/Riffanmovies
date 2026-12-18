package com.vungle.ads.internal.model;

import java.util.List;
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
public final class CommonRequestBody$RequestParam$$serializer implements g0<CommonRequestBody.RequestParam> {
    public static final CommonRequestBody$RequestParam$$serializer INSTANCE;
    public static final /* synthetic */ f descriptor;

    private CommonRequestBody$RequestParam$$serializer() {
    }

    public b<?>[] childSerializers() {
        z1 z1Var = z1.a;
        return new b[]{a.s(new vi.f(z1Var)), a.s(CommonRequestBody$AdSizeParam$$serializer.INSTANCE), a.s(z0.a), a.s(z1Var), a.s(z1Var), a.s(z1Var)};
    }

    /* JADX INFO: renamed from: deserialize, reason: from bridge method before code generation */
    public CommonRequestBody.RequestParam m39deserialize(e eVar) {
        Object objX;
        Object objX2;
        Object objX3;
        Object objX4;
        Object objX5;
        int i;
        Object objX6;
        p.g(eVar, "decoder");
        f descriptor2 = getDescriptor();
        c cVarB = eVar.b(descriptor2);
        int i2 = 5;
        Object objX7 = null;
        if (cVarB.j()) {
            z1 z1Var = z1.a;
            objX6 = cVarB.x(descriptor2, 0, new vi.f(z1Var), null);
            objX = cVarB.x(descriptor2, 1, CommonRequestBody$AdSizeParam$$serializer.INSTANCE, null);
            objX2 = cVarB.x(descriptor2, 2, z0.a, null);
            objX3 = cVarB.x(descriptor2, 3, z1Var, null);
            objX4 = cVarB.x(descriptor2, 4, z1Var, null);
            objX5 = cVarB.x(descriptor2, 5, z1Var, null);
            i = 63;
        } else {
            int i3 = 0;
            boolean z = true;
            Object objX8 = null;
            Object objX9 = null;
            Object objX10 = null;
            Object objX11 = null;
            Object objX12 = null;
            while (z) {
                int iP = cVarB.p(descriptor2);
                switch (iP) {
                    case -1:
                        z = false;
                        i2 = 5;
                        break;
                    case 0:
                        objX7 = cVarB.x(descriptor2, 0, new vi.f(z1.a), objX7);
                        i3 |= 1;
                        i2 = 5;
                        break;
                    case 1:
                        objX8 = cVarB.x(descriptor2, 1, CommonRequestBody$AdSizeParam$$serializer.INSTANCE, objX8);
                        i3 |= 2;
                        break;
                    case 2:
                        objX9 = cVarB.x(descriptor2, 2, z0.a, objX9);
                        i3 |= 4;
                        break;
                    case 3:
                        objX10 = cVarB.x(descriptor2, 3, z1.a, objX10);
                        i3 |= 8;
                        break;
                    case 4:
                        objX11 = cVarB.x(descriptor2, 4, z1.a, objX11);
                        i3 |= 16;
                        break;
                    case 5:
                        objX12 = cVarB.x(descriptor2, i2, z1.a, objX12);
                        i3 |= 32;
                        break;
                    default:
                        throw new UnknownFieldException(iP);
                }
            }
            objX = objX8;
            objX2 = objX9;
            objX3 = objX10;
            objX4 = objX11;
            objX5 = objX12;
            Object obj = objX7;
            i = i3;
            objX6 = obj;
        }
        cVarB.c(descriptor2);
        return new CommonRequestBody.RequestParam(i, (List) objX6, (CommonRequestBody.AdSizeParam) objX, (Long) objX2, (String) objX3, (String) objX4, (String) objX5, (u1) null);
    }

    public f getDescriptor() {
        return descriptor;
    }

    public void serialize(ui.f fVar, CommonRequestBody.RequestParam requestParam) {
        p.g(fVar, "encoder");
        p.g(requestParam, "value");
        f descriptor2 = getDescriptor();
        d dVarB = fVar.b(descriptor2);
        CommonRequestBody.RequestParam.write$Self(requestParam, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    static {
        CommonRequestBody$RequestParam$$serializer commonRequestBody$RequestParam$$serializer = new CommonRequestBody$RequestParam$$serializer();
        INSTANCE = commonRequestBody$RequestParam$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.CommonRequestBody.RequestParam", commonRequestBody$RequestParam$$serializer, 6);
        pluginGeneratedSerialDescriptor.k("placements", true);
        pluginGeneratedSerialDescriptor.k("ad_size", true);
        pluginGeneratedSerialDescriptor.k("ad_start_time", true);
        pluginGeneratedSerialDescriptor.k("app_id", true);
        pluginGeneratedSerialDescriptor.k("placement_reference_id", true);
        pluginGeneratedSerialDescriptor.k("user", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    public b<?>[] typeParametersSerializers() {
        return g0.a.a(this);
    }
}
