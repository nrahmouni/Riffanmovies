package io.bidmachine.ads.networks.gam_dynamic;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.explorestack.protobuf.Struct;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public abstract class NetworkParamsImpl implements NetworkParams {

    @NonNull
    private final String networkKey;

    @NonNull
    private final String networkName;

    @Nullable
    public abstract /* synthetic */ Struct getExt(@NonNull Context context);

    @NonNull
    public String getNetworkKey() {
        return this.networkKey;
    }

    @NonNull
    public String getNetworkName() {
        return this.networkName;
    }

    public NetworkParamsImpl(@NonNull String str, @NonNull String str2) {
        this.networkKey = str;
        this.networkName = str2;
    }
}
