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
import vi.i;
import vi.u1;
import wh.p;

/* JADX INFO: compiled from: AdPayload.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class AdPayload$WebViewSettings$$serializer implements g0<AdPayload.WebViewSettings> {
    public static final AdPayload$WebViewSettings$$serializer INSTANCE;
    public static final /* synthetic */ f descriptor;

    private AdPayload$WebViewSettings$$serializer() {
    }

    public b<?>[] childSerializers() {
        i iVar = i.a;
        return new b[]{a.s(iVar), a.s(iVar)};
    }

    /* JADX INFO: renamed from: deserialize, reason: from bridge method before code generation */
    public AdPayload.WebViewSettings m83deserialize(e eVar) {
        Object objX;
        Object objX2;
        int i;
        p.g(eVar, "decoder");
        f descriptor2 = getDescriptor();
        c cVarB = eVar.b(descriptor2);
        if (cVarB.j()) {
            i iVar = i.a;
            objX2 = cVarB.x(descriptor2, 0, iVar, null);
            objX = cVarB.x(descriptor2, 1, iVar, null);
            i = 3;
        } else {
            objX = null;
            Object objX3 = null;
            int i2 = 0;
            boolean z = true;
            while (z) {
                int iP = cVarB.p(descriptor2);
                if (iP == -1) {
                    z = false;
                } else if (iP == 0) {
                    objX3 = cVarB.x(descriptor2, 0, i.a, objX3);
                    i2 |= 1;
                } else {
                    if (iP != 1) {
                        throw new UnknownFieldException(iP);
                    }
                    objX = cVarB.x(descriptor2, 1, i.a, objX);
                    i2 |= 2;
                }
            }
            objX2 = objX3;
            i = i2;
        }
        cVarB.c(descriptor2);
        return new AdPayload.WebViewSettings(i, (Boolean) objX2, (Boolean) objX, (u1) null);
    }

    public f getDescriptor() {
        return descriptor;
    }

    public void serialize(ui.f fVar, AdPayload.WebViewSettings webViewSettings) {
        p.g(fVar, "encoder");
        p.g(webViewSettings, "value");
        f descriptor2 = getDescriptor();
        d dVarB = fVar.b(descriptor2);
        AdPayload.WebViewSettings.write$Self(webViewSettings, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    static {
        AdPayload$WebViewSettings$$serializer adPayload$WebViewSettings$$serializer = new AdPayload$WebViewSettings$$serializer();
        INSTANCE = adPayload$WebViewSettings$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.AdPayload.WebViewSettings", adPayload$WebViewSettings$$serializer, 2);
        pluginGeneratedSerialDescriptor.k("allow_file_access_from_file_urls", true);
        pluginGeneratedSerialDescriptor.k("allow_universal_access_from_file_urls", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    public b<?>[] typeParametersSerializers() {
        return g0.a.a(this);
    }
}
