package com.vungle.ads.fpd;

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
import wh.p;

/* JADX INFO: compiled from: Demographic.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class Demographic$$serializer implements g0<Demographic> {
    public static final Demographic$$serializer INSTANCE;
    public static final /* synthetic */ f descriptor;

    private Demographic$$serializer() {
    }

    public b<?>[] childSerializers() {
        p0 p0Var = p0.a;
        return new b[]{a.s(p0Var), a.s(p0Var), a.s(p0Var), a.s(p0Var)};
    }

    /* JADX INFO: renamed from: deserialize, reason: from bridge method before code generation */
    public Demographic m43deserialize(e eVar) {
        Object objX;
        int i;
        Object objX2;
        Object objX3;
        Object objX4;
        p.g(eVar, "decoder");
        f descriptor2 = getDescriptor();
        c cVarB = eVar.b(descriptor2);
        Object objX5 = null;
        if (cVarB.j()) {
            p0 p0Var = p0.a;
            objX2 = cVarB.x(descriptor2, 0, p0Var, null);
            objX3 = cVarB.x(descriptor2, 1, p0Var, null);
            Object objX6 = cVarB.x(descriptor2, 2, p0Var, null);
            objX4 = cVarB.x(descriptor2, 3, p0Var, null);
            objX = objX6;
            i = 15;
        } else {
            Object objX7 = null;
            objX = null;
            Object objX8 = null;
            int i2 = 0;
            boolean z = true;
            while (z) {
                int iP = cVarB.p(descriptor2);
                if (iP == -1) {
                    z = false;
                } else if (iP == 0) {
                    objX5 = cVarB.x(descriptor2, 0, p0.a, objX5);
                    i2 |= 1;
                } else if (iP == 1) {
                    objX7 = cVarB.x(descriptor2, 1, p0.a, objX7);
                    i2 |= 2;
                } else if (iP == 2) {
                    objX = cVarB.x(descriptor2, 2, p0.a, objX);
                    i2 |= 4;
                } else {
                    if (iP != 3) {
                        throw new UnknownFieldException(iP);
                    }
                    objX8 = cVarB.x(descriptor2, 3, p0.a, objX8);
                    i2 |= 8;
                }
            }
            i = i2;
            objX2 = objX5;
            objX3 = objX7;
            objX4 = objX8;
        }
        cVarB.c(descriptor2);
        return new Demographic(i, (Integer) objX2, (Integer) objX3, (Integer) objX, (Integer) objX4, null);
    }

    public f getDescriptor() {
        return descriptor;
    }

    public void serialize(ui.f fVar, Demographic demographic) {
        p.g(fVar, "encoder");
        p.g(demographic, "value");
        f descriptor2 = getDescriptor();
        d dVarB = fVar.b(descriptor2);
        Demographic.write$Self(demographic, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    static {
        Demographic$$serializer demographic$$serializer = new Demographic$$serializer();
        INSTANCE = demographic$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.vungle.ads.fpd.Demographic", demographic$$serializer, 4);
        pluginGeneratedSerialDescriptor.k("age_range", true);
        pluginGeneratedSerialDescriptor.k("length_of_residence", true);
        pluginGeneratedSerialDescriptor.k("median_home_value_usd", true);
        pluginGeneratedSerialDescriptor.k("monthly_housing_payment_usd", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    public b<?>[] typeParametersSerializers() {
        return g0.a.a(this);
    }
}
