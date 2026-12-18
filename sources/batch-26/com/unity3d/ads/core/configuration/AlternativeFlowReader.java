package com.unity3d.ads.core.configuration;

import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.services.core.configuration.ConfigurationReader;
import ki.h;
import ki.r;
import org.json.JSONObject;
import wh.p;

/* JADX INFO: compiled from: AlternativeFlowReader.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class AlternativeFlowReader {
    private final ConfigurationReader configurationReader;
    private final h<Boolean> isAlternativeFlowEnabled;
    private final h<Boolean> isAlternativeFlowRead;
    private final MediationTraitsMetadataReader mediationMetadataReader;
    private final SessionRepository sessionRepository;

    public AlternativeFlowReader(ConfigurationReader configurationReader, SessionRepository sessionRepository, MediationTraitsMetadataReader mediationTraitsMetadataReader) {
        p.g(configurationReader, "configurationReader");
        p.g(sessionRepository, "sessionRepository");
        p.g(mediationTraitsMetadataReader, "mediationMetadataReader");
        this.configurationReader = configurationReader;
        this.sessionRepository = sessionRepository;
        this.mediationMetadataReader = mediationTraitsMetadataReader;
        Boolean bool = Boolean.FALSE;
        this.isAlternativeFlowRead = r.a(bool);
        this.isAlternativeFlowEnabled = r.a(bool);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0039 */
    public final boolean invoke() {
        if (((Boolean) this.isAlternativeFlowRead.getValue()).booleanValue()) {
            return ((Boolean) this.isAlternativeFlowEnabled.getValue()).booleanValue();
        }
        MediationTraitsMetadataReader mediationTraitsMetadataReader = this.mediationMetadataReader;
        Object obj = mediationTraitsMetadataReader.getJsonStorage().get(mediationTraitsMetadataReader.getKey());
        if (obj != null) {
            p.f(obj, "get(key)");
            if (!(obj instanceof JSONObject)) {
                obj = null;
            }
            if (obj == null) {
                obj = null;
            }
        } else {
            obj = null;
        }
        JSONObject jSONObject = (JSONObject) obj;
        if (jSONObject != null) {
            JSONObject jSONObject2 = jSONObject.has(MediationTraitsMetadataReader.BOLD_SDK_ENABLED) ? jSONObject : null;
            if (jSONObject2 != null) {
                this.isAlternativeFlowEnabled.setValue(Boolean.valueOf(jSONObject2.optBoolean(MediationTraitsMetadataReader.BOLD_SDK_ENABLED)));
                this.isAlternativeFlowRead.setValue(Boolean.TRUE);
            }
        }
        if (!((Boolean) this.isAlternativeFlowRead.getValue()).booleanValue()) {
            this.isAlternativeFlowEnabled.setValue(Boolean.valueOf(this.configurationReader.getCurrentConfiguration().getExperiments().isBoldSdkNextSessionEnabled() || this.sessionRepository.getNativeConfiguration().getFeatureFlags().getBoldSdkNextSessionEnabled()));
            this.isAlternativeFlowRead.setValue(Boolean.TRUE);
        }
        return ((Boolean) this.isAlternativeFlowEnabled.getValue()).booleanValue();
    }
}
