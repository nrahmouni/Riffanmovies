package com.vungle.ads.fpd;

import java.util.Map;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import ri.b;
import si.a;
import ti.f;
import ui.c;
import ui.d;
import ui.e;
import vi.g0;
import vi.t0;
import vi.z1;
import wh.p;

/* JADX INFO: compiled from: FirstPartyData.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class FirstPartyData$$serializer implements g0<FirstPartyData> {
    public static final FirstPartyData$$serializer INSTANCE;
    public static final /* synthetic */ f descriptor;

    private FirstPartyData$$serializer() {
    }

    public b<?>[] childSerializers() {
        z1 z1Var = z1.a;
        return new b[]{a.s(SessionContext$.serializer.INSTANCE), a.s(Demographic$$serializer.INSTANCE), a.s(Location$.serializer.INSTANCE), a.s(Revenue$.serializer.INSTANCE), a.s(new t0(z1Var, z1Var))};
    }

    /* JADX INFO: renamed from: deserialize, reason: from bridge method before code generation */
    public FirstPartyData m44deserialize(e eVar) {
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
            objX = cVarB.x(descriptor2, 0, SessionContext$.serializer.INSTANCE, null);
            objX2 = cVarB.x(descriptor2, 1, Demographic$$serializer.INSTANCE, null);
            objX3 = cVarB.x(descriptor2, 2, Location$.serializer.INSTANCE, null);
            objX4 = cVarB.x(descriptor2, 3, Revenue$.serializer.INSTANCE, null);
            z1 z1Var = z1.a;
            objX5 = cVarB.x(descriptor2, 4, new t0(z1Var, z1Var), null);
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
                    objX = cVarB.x(descriptor2, 0, SessionContext$.serializer.INSTANCE, objX);
                    i2 |= 1;
                } else if (iP == 1) {
                    objX6 = cVarB.x(descriptor2, 1, Demographic$$serializer.INSTANCE, objX6);
                    i2 |= 2;
                } else if (iP == 2) {
                    objX7 = cVarB.x(descriptor2, 2, Location$.serializer.INSTANCE, objX7);
                    i2 |= 4;
                } else if (iP == 3) {
                    objX8 = cVarB.x(descriptor2, 3, Revenue$.serializer.INSTANCE, objX8);
                    i2 |= 8;
                } else {
                    if (iP != 4) {
                        throw new UnknownFieldException(iP);
                    }
                    z1 z1Var2 = z1.a;
                    objX9 = cVarB.x(descriptor2, 4, new t0(z1Var2, z1Var2), objX9);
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
        return new FirstPartyData(i, (SessionContext) objX, (Demographic) objX2, (Location) objX3, (Revenue) objX4, (Map) objX5, null);
    }

    public f getDescriptor() {
        return descriptor;
    }

    public void serialize(ui.f fVar, FirstPartyData firstPartyData) {
        p.g(fVar, "encoder");
        p.g(firstPartyData, "value");
        f descriptor2 = getDescriptor();
        d dVarB = fVar.b(descriptor2);
        FirstPartyData.write$Self(firstPartyData, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    static {
        FirstPartyData$$serializer firstPartyData$$serializer = new FirstPartyData$$serializer();
        INSTANCE = firstPartyData$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.vungle.ads.fpd.FirstPartyData", firstPartyData$$serializer, 5);
        pluginGeneratedSerialDescriptor.k("session_context", true);
        pluginGeneratedSerialDescriptor.k("demographic", true);
        pluginGeneratedSerialDescriptor.k("location", true);
        pluginGeneratedSerialDescriptor.k("revenue", true);
        pluginGeneratedSerialDescriptor.k("custom_data", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    public b<?>[] typeParametersSerializers() {
        return g0.a.a(this);
    }
}
