package com.vungle.ads.internal.model;

import io.bidmachine.media3.exoplayer.upstream.CmcdData;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import ri.b;
import ti.f;
import ui.c;
import ui.d;
import ui.e;
import vi.g0;
import vi.p0;
import wh.p;

/* JADX INFO: compiled from: CommonRequestBody.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class CommonRequestBody$AdSizeParam$$serializer implements g0<CommonRequestBody.AdSizeParam> {
    public static final CommonRequestBody$AdSizeParam$$serializer INSTANCE;
    public static final /* synthetic */ f descriptor;

    private CommonRequestBody$AdSizeParam$$serializer() {
    }

    public b<?>[] childSerializers() {
        p0 p0Var = p0.a;
        return new b[]{p0Var, p0Var};
    }

    /* JADX INFO: renamed from: deserialize, reason: from bridge method before code generation */
    public CommonRequestBody.AdSizeParam m33deserialize(e eVar) {
        int iY;
        int iY2;
        int i;
        p.g(eVar, "decoder");
        f descriptor2 = getDescriptor();
        c cVarB = eVar.b(descriptor2);
        if (cVarB.j()) {
            iY = cVarB.y(descriptor2, 0);
            iY2 = cVarB.y(descriptor2, 1);
            i = 3;
        } else {
            boolean z = true;
            iY = 0;
            int iY3 = 0;
            int i2 = 0;
            while (z) {
                int iP = cVarB.p(descriptor2);
                if (iP == -1) {
                    z = false;
                } else if (iP == 0) {
                    iY = cVarB.y(descriptor2, 0);
                    i2 |= 1;
                } else {
                    if (iP != 1) {
                        throw new UnknownFieldException(iP);
                    }
                    iY3 = cVarB.y(descriptor2, 1);
                    i2 |= 2;
                }
            }
            iY2 = iY3;
            i = i2;
        }
        cVarB.c(descriptor2);
        return new CommonRequestBody.AdSizeParam(i, iY, iY2, null);
    }

    public f getDescriptor() {
        return descriptor;
    }

    public void serialize(ui.f fVar, CommonRequestBody.AdSizeParam adSizeParam) {
        p.g(fVar, "encoder");
        p.g(adSizeParam, "value");
        f descriptor2 = getDescriptor();
        d dVarB = fVar.b(descriptor2);
        CommonRequestBody.AdSizeParam.write$Self(adSizeParam, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    static {
        CommonRequestBody$AdSizeParam$$serializer commonRequestBody$AdSizeParam$$serializer = new CommonRequestBody$AdSizeParam$$serializer();
        INSTANCE = commonRequestBody$AdSizeParam$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.CommonRequestBody.AdSizeParam", commonRequestBody$AdSizeParam$$serializer, 2);
        pluginGeneratedSerialDescriptor.k("w", false);
        pluginGeneratedSerialDescriptor.k(CmcdData.Factory.STREAMING_FORMAT_HLS, false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    public b<?>[] typeParametersSerializers() {
        return g0.a.a(this);
    }
}
