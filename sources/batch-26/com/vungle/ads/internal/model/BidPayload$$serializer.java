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
import vi.p0;
import vi.z1;
import wh.p;

/* JADX INFO: compiled from: BidPayload.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class BidPayload$$serializer implements g0<BidPayload> {
    public static final BidPayload$$serializer INSTANCE;
    public static final /* synthetic */ f descriptor;

    private BidPayload$$serializer() {
    }

    public b<?>[] childSerializers() {
        z1 z1Var = z1.a;
        return new b[]{a.s(p0.a), a.s(z1Var), a.s(new vi.f(z1Var)), a.s(AdPayload$.serializer.INSTANCE)};
    }

    /* JADX INFO: renamed from: deserialize, reason: from bridge method before code generation */
    public BidPayload m244deserialize(e eVar) {
        Object objX;
        int i;
        Object objX2;
        Object objX3;
        Object objX4;
        p.g(eVar, "decoder");
        f descriptor2 = getDescriptor();
        c cVarB = eVar.b(descriptor2);
        if (cVarB.j()) {
            objX = cVarB.x(descriptor2, 0, p0.a, null);
            z1 z1Var = z1.a;
            objX2 = cVarB.x(descriptor2, 1, z1Var, null);
            objX3 = cVarB.x(descriptor2, 2, new vi.f(z1Var), null);
            objX4 = cVarB.x(descriptor2, 3, AdPayload$.serializer.INSTANCE, null);
            i = 15;
        } else {
            objX = null;
            Object objX5 = null;
            Object objX6 = null;
            Object objX7 = null;
            int i2 = 0;
            boolean z = true;
            while (z) {
                int iP = cVarB.p(descriptor2);
                if (iP == -1) {
                    z = false;
                } else if (iP == 0) {
                    objX = cVarB.x(descriptor2, 0, p0.a, objX);
                    i2 |= 1;
                } else if (iP == 1) {
                    objX5 = cVarB.x(descriptor2, 1, z1.a, objX5);
                    i2 |= 2;
                } else if (iP == 2) {
                    objX6 = cVarB.x(descriptor2, 2, new vi.f(z1.a), objX6);
                    i2 |= 4;
                } else {
                    if (iP != 3) {
                        throw new UnknownFieldException(iP);
                    }
                    objX7 = cVarB.x(descriptor2, 3, AdPayload$.serializer.INSTANCE, objX7);
                    i2 |= 8;
                }
            }
            i = i2;
            objX2 = objX5;
            objX3 = objX6;
            objX4 = objX7;
        }
        cVarB.c(descriptor2);
        return new BidPayload(i, (Integer) objX, (String) objX2, (List) objX3, (AdPayload) objX4, null);
    }

    public f getDescriptor() {
        return descriptor;
    }

    public void serialize(ui.f fVar, BidPayload bidPayload) {
        p.g(fVar, "encoder");
        p.g(bidPayload, "value");
        f descriptor2 = getDescriptor();
        d dVarB = fVar.b(descriptor2);
        BidPayload.write$Self(bidPayload, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    static {
        BidPayload$$serializer bidPayload$$serializer = new BidPayload$$serializer();
        INSTANCE = bidPayload$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.BidPayload", bidPayload$$serializer, 4);
        pluginGeneratedSerialDescriptor.k("version", true);
        pluginGeneratedSerialDescriptor.k("adunit", true);
        pluginGeneratedSerialDescriptor.k("impression", true);
        pluginGeneratedSerialDescriptor.k("ad", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    public b<?>[] typeParametersSerializers() {
        return g0.a.a(this);
    }
}
