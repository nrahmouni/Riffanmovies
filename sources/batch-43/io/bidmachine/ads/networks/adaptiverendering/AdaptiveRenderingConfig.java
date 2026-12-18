package io.bidmachine.ads.networks.adaptiverendering;

import io.bidmachine.NetworkAdapter;
import io.bidmachine.NetworkConfig;
import wh.i;

/* JADX INFO: compiled from: AdaptiveRenderingConfig.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class AdaptiveRenderingConfig extends NetworkConfig {
    public static final Companion Companion = new Companion(null);
    public static final String NATIVE_FEATURES_KEY = "features";

    /* JADX INFO: compiled from: AdaptiveRenderingConfig.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }
    }

    public AdaptiveRenderingConfig() {
        super("adaptive_rendering", null);
    }

    @Override // io.bidmachine.NetworkConfig
    public NetworkAdapter createNetworkAdapter() {
        return new AdaptiveRenderingAdapter();
    }
}
