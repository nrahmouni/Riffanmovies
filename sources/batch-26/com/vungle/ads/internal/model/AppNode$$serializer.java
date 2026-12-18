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

/* JADX INFO: compiled from: AppNode.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class AppNode$$serializer implements g0<AppNode> {
    public static final AppNode$$serializer INSTANCE;
    public static final /* synthetic */ f descriptor;

    private AppNode$$serializer() {
    }

    public b<?>[] childSerializers() {
        z1 z1Var = z1.a;
        return new b[]{z1Var, z1Var, z1Var};
    }

    /* JADX INFO: renamed from: deserialize, reason: from bridge method before code generation */
    public AppNode m243deserialize(e eVar) {
        String str;
        String strU;
        String str2;
        int i;
        p.g(eVar, "decoder");
        f descriptor2 = getDescriptor();
        c cVarB = eVar.b(descriptor2);
        if (cVarB.j()) {
            String strU2 = cVarB.u(descriptor2, 0);
            String strU3 = cVarB.u(descriptor2, 1);
            str = strU2;
            strU = cVarB.u(descriptor2, 2);
            str2 = strU3;
            i = 7;
        } else {
            String strU4 = null;
            String strU5 = null;
            String strU6 = null;
            int i2 = 0;
            boolean z = true;
            while (z) {
                int iP = cVarB.p(descriptor2);
                if (iP == -1) {
                    z = false;
                } else if (iP == 0) {
                    strU4 = cVarB.u(descriptor2, 0);
                    i2 |= 1;
                } else if (iP == 1) {
                    strU6 = cVarB.u(descriptor2, 1);
                    i2 |= 2;
                } else {
                    if (iP != 2) {
                        throw new UnknownFieldException(iP);
                    }
                    strU5 = cVarB.u(descriptor2, 2);
                    i2 |= 4;
                }
            }
            str = strU4;
            strU = strU5;
            str2 = strU6;
            i = i2;
        }
        cVarB.c(descriptor2);
        return new AppNode(i, str, str2, strU, null);
    }

    public f getDescriptor() {
        return descriptor;
    }

    public void serialize(ui.f fVar, AppNode appNode) {
        p.g(fVar, "encoder");
        p.g(appNode, "value");
        f descriptor2 = getDescriptor();
        d dVarB = fVar.b(descriptor2);
        AppNode.write$Self(appNode, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    static {
        AppNode$$serializer appNode$$serializer = new AppNode$$serializer();
        INSTANCE = appNode$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.AppNode", appNode$$serializer, 3);
        pluginGeneratedSerialDescriptor.k("bundle", false);
        pluginGeneratedSerialDescriptor.k("ver", false);
        pluginGeneratedSerialDescriptor.k("id", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    public b<?>[] typeParametersSerializers() {
        return g0.a.a(this);
    }
}
