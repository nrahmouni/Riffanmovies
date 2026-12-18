package com.vungle.ads.internal.model;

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
import vi.u1;
import vi.z1;
import wh.p;

/* JADX INFO: compiled from: AdPayload.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class AdPayload$TemplateSettings$$serializer implements g0<AdPayload.TemplateSettings> {
    public static final AdPayload$TemplateSettings$$serializer INSTANCE;
    public static final /* synthetic */ f descriptor;

    private AdPayload$TemplateSettings$$serializer() {
    }

    public b<?>[] childSerializers() {
        z1 z1Var = z1.a;
        return new b[]{a.s(new t0(z1Var, z1Var)), a.s(new t0(z1Var, AdPayload$CacheableReplacement$$serializer.INSTANCE))};
    }

    /* JADX INFO: renamed from: deserialize, reason: from bridge method before code generation */
    public AdPayload.TemplateSettings m80deserialize(e eVar) {
        Object objX;
        Object objX2;
        int i;
        p.g(eVar, "decoder");
        f descriptor2 = getDescriptor();
        c cVarB = eVar.b(descriptor2);
        if (cVarB.j()) {
            z1 z1Var = z1.a;
            objX = cVarB.x(descriptor2, 0, new t0(z1Var, z1Var), null);
            objX2 = cVarB.x(descriptor2, 1, new t0(z1Var, AdPayload$CacheableReplacement$$serializer.INSTANCE), null);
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
                    z1 z1Var2 = z1.a;
                    objX = cVarB.x(descriptor2, 0, new t0(z1Var2, z1Var2), objX);
                    i2 |= 1;
                } else {
                    if (iP != 1) {
                        throw new UnknownFieldException(iP);
                    }
                    objX3 = cVarB.x(descriptor2, 1, new t0(z1.a, AdPayload$CacheableReplacement$$serializer.INSTANCE), objX3);
                    i2 |= 2;
                }
            }
            objX2 = objX3;
            i = i2;
        }
        cVarB.c(descriptor2);
        return new AdPayload.TemplateSettings(i, (Map) objX, (Map) objX2, (u1) null);
    }

    public f getDescriptor() {
        return descriptor;
    }

    public void serialize(ui.f fVar, AdPayload.TemplateSettings templateSettings) {
        p.g(fVar, "encoder");
        p.g(templateSettings, "value");
        f descriptor2 = getDescriptor();
        d dVarB = fVar.b(descriptor2);
        AdPayload.TemplateSettings.write$Self(templateSettings, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    static {
        AdPayload$TemplateSettings$$serializer adPayload$TemplateSettings$$serializer = new AdPayload$TemplateSettings$$serializer();
        INSTANCE = adPayload$TemplateSettings$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.AdPayload.TemplateSettings", adPayload$TemplateSettings$$serializer, 2);
        pluginGeneratedSerialDescriptor.k("normal_replacements", true);
        pluginGeneratedSerialDescriptor.k("cacheable_replacements", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    public b<?>[] typeParametersSerializers() {
        return g0.a.a(this);
    }
}
