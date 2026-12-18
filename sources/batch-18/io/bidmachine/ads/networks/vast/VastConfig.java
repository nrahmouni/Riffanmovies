package io.bidmachine.ads.networks.vast;

import androidx.annotation.NonNull;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import io.bidmachine.NetworkAdapter;
import io.bidmachine.NetworkConfig;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class VastConfig extends NetworkConfig {
    public VastConfig() {
        super(CreativeInfo.r, null);
    }

    @NonNull
    public NetworkAdapter createNetworkAdapter() {
        return new VastAdapter();
    }
}
