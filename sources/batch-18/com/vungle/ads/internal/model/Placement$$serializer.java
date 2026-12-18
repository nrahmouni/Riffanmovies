package com.vungle.ads.internal.model;

import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import ri.b;
import si.a;
import ti.f;
import ui.c;
import ui.d;
import ui.e;
import vi.g0;
import vi.i;
import vi.u1;
import vi.z1;
import wh.p;

/* JADX INFO: compiled from: ConfigPayload.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class Placement$$serializer implements g0<Placement> {
    public static final Placement$$serializer INSTANCE;
    public static final /* synthetic */ f descriptor;

    private Placement$$serializer() {
    }

    public b<?>[] childSerializers() {
        z1 z1Var = z1.a;
        return new b[]{z1Var, i.a, a.s(z1Var)};
    }

    /* JADX INFO: renamed from: deserialize, reason: from bridge method before code generation */
    public Placement m94deserialize(e eVar) {
        String str;
        int i;
        boolean z;
        Object objX;
        p.g(eVar, "decoder");
        f descriptor2 = getDescriptor();
        c cVarB = eVar.b(descriptor2);
        String strU = null;
        if (cVarB.j()) {
            String strU2 = cVarB.u(descriptor2, 0);
            boolean zF = cVarB.F(descriptor2, 1);
            objX = cVarB.x(descriptor2, 2, z1.a, null);
            str = strU2;
            i = 7;
            z = zF;
        } else {
            Object objX2 = null;
            int i2 = 0;
            boolean zF2 = false;
            boolean z2 = true;
            while (z2) {
                int iP = cVarB.p(descriptor2);
                if (iP == -1) {
                    z2 = false;
                } else if (iP == 0) {
                    strU = cVarB.u(descriptor2, 0);
                    i2 |= 1;
                } else if (iP == 1) {
                    zF2 = cVarB.F(descriptor2, 1);
                    i2 |= 2;
                } else {
                    if (iP != 2) {
                        throw new UnknownFieldException(iP);
                    }
                    objX2 = cVarB.x(descriptor2, 2, z1.a, objX2);
                    i2 |= 4;
                }
            }
            str = strU;
            i = i2;
            z = zF2;
            objX = objX2;
        }
        cVarB.c(descriptor2);
        return new Placement(i, str, z, (String) objX, (u1) null);
    }

    public f getDescriptor() {
        return descriptor;
    }

    public void serialize(ui.f fVar, Placement placement) {
        p.g(fVar, "encoder");
        p.g(placement, "value");
        f descriptor2 = getDescriptor();
        d dVarB = fVar.b(descriptor2);
        Placement.write$Self(placement, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    static {
        Placement$$serializer placement$$serializer = new Placement$$serializer();
        INSTANCE = placement$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.Placement", placement$$serializer, 3);
        pluginGeneratedSerialDescriptor.k("placement_ref_id", false);
        pluginGeneratedSerialDescriptor.k("is_hb", true);
        pluginGeneratedSerialDescriptor.k(HandleInvocationsFromAdViewer.KEY_AD_TYPE, true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    public b<?>[] typeParametersSerializers() {
        return g0.a.a(this);
    }
}
