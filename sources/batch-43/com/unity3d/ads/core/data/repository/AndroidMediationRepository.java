package com.unity3d.ads.core.data.repository;

import com.unity3d.ads.core.data.datasource.MediationDataSource;
import fi.y;
import gatewayprotocol.v1.ClientInfoOuterClass;
import vh.a;
import wh.p;

/* JADX INFO: compiled from: AndroidMediationRepository.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class AndroidMediationRepository implements MediationRepository {
    private final MediationDataSource mediationDataSource;

    public AndroidMediationRepository(MediationDataSource mediationDataSource) {
        p.g(mediationDataSource, "mediationDataSource");
        this.mediationDataSource = mediationDataSource;
    }

    public a<ClientInfoOuterClass.MediationProvider> getMediationProvider() {
        return new a<ClientInfoOuterClass.MediationProvider>() { // from class: com.unity3d.ads.core.data.repository.AndroidMediationRepository$mediationProvider$1
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final ClientInfoOuterClass.MediationProvider m6invoke() {
                ClientInfoOuterClass.MediationProvider mediationProvider;
                String name = this.this$0.getName();
                if (name != null) {
                    if (y.O(name, "AppLovinSdk_", false, 2, null)) {
                        mediationProvider = ClientInfoOuterClass.MediationProvider.MEDIATION_PROVIDER_MAX;
                    } else if (y.B(name, "AdMob", true)) {
                        mediationProvider = ClientInfoOuterClass.MediationProvider.MEDIATION_PROVIDER_ADMOB;
                    } else if (y.B(name, "MAX", true)) {
                        mediationProvider = ClientInfoOuterClass.MediationProvider.MEDIATION_PROVIDER_MAX;
                    } else {
                        mediationProvider = y.B(name, "ironSource", true) ? ClientInfoOuterClass.MediationProvider.MEDIATION_PROVIDER_LEVELPLAY : ClientInfoOuterClass.MediationProvider.MEDIATION_PROVIDER_CUSTOM;
                    }
                    if (mediationProvider != null) {
                        return mediationProvider;
                    }
                }
                return ClientInfoOuterClass.MediationProvider.MEDIATION_PROVIDER_UNSPECIFIED;
            }
        };
    }

    public String getName() {
        return this.mediationDataSource.getName();
    }

    public String getVersion() {
        return this.mediationDataSource.getVersion();
    }
}
