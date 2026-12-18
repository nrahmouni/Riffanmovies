package io.bidmachine.ads.networks.nast;

import androidx.annotation.NonNull;
import io.bidmachine.NetworkAdapter;
import io.bidmachine.NetworkConfig;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class NastConfig extends NetworkConfig {
    public NastConfig() {
        super("nast", null);
    }

    @NonNull
    public NetworkAdapter createNetworkAdapter() {
        return new NastAdapter();
    }
}
