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

/* JADX INFO: compiled from: OmSdkData.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class OmSdkData$$serializer implements g0<OmSdkData> {
    public static final OmSdkData$$serializer INSTANCE;
    public static final /* synthetic */ f descriptor;

    private OmSdkData$$serializer() {
    }

    public b<?>[] childSerializers() {
        z1 z1Var = z1.a;
        return new b[]{a.s(z1Var), a.s(z1Var), a.s(z1Var)};
    }

    /* JADX INFO: renamed from: deserialize, reason: from bridge method before code generation */
    public OmSdkData m93deserialize(e eVar) {
        Object objX;
        int i;
        Object objX2;
        Object objX3;
        p.g(eVar, "decoder");
        f descriptor2 = getDescriptor();
        c cVarB = eVar.b(descriptor2);
        if (cVarB.j()) {
            z1 z1Var = z1.a;
            objX = cVarB.x(descriptor2, 0, z1Var, null);
            objX2 = cVarB.x(descriptor2, 1, z1Var, null);
            objX3 = cVarB.x(descriptor2, 2, z1Var, null);
            i = 7;
        } else {
            Object objX4 = null;
            Object objX5 = null;
            Object objX6 = null;
            int i2 = 0;
            boolean z = true;
            while (z) {
                int iP = cVarB.p(descriptor2);
                if (iP == -1) {
                    z = false;
                } else if (iP == 0) {
                    objX4 = cVarB.x(descriptor2, 0, z1.a, objX4);
                    i2 |= 1;
                } else if (iP == 1) {
                    objX5 = cVarB.x(descriptor2, 1, z1.a, objX5);
                    i2 |= 2;
                } else {
                    if (iP != 2) {
                        throw new UnknownFieldException(iP);
                    }
                    objX6 = cVarB.x(descriptor2, 2, z1.a, objX6);
                    i2 |= 4;
                }
            }
            objX = objX4;
            i = i2;
            objX2 = objX5;
            objX3 = objX6;
        }
        cVarB.c(descriptor2);
        return new OmSdkData(i, (String) objX, (String) objX2, (String) objX3, (u1) null);
    }

    public f getDescriptor() {
        return descriptor;
    }

    public void serialize(ui.f fVar, OmSdkData omSdkData) {
        p.g(fVar, "encoder");
        p.g(omSdkData, "value");
        f descriptor2 = getDescriptor();
        d dVarB = fVar.b(descriptor2);
        OmSdkData.write$Self(omSdkData, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    static {
        OmSdkData$$serializer omSdkData$$serializer = new OmSdkData$$serializer();
        INSTANCE = omSdkData$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.OmSdkData", omSdkData$$serializer, 3);
        pluginGeneratedSerialDescriptor.k("params", true);
        pluginGeneratedSerialDescriptor.k("vendorKey", true);
        pluginGeneratedSerialDescriptor.k("vendorURL", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    public b<?>[] typeParametersSerializers() {
        return g0.a.a(this);
    }
}
