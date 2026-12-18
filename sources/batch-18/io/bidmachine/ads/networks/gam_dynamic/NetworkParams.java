package io.bidmachine.ads.networks.gam_dynamic;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.explorestack.protobuf.Struct;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public interface NetworkParams {
    @Nullable
    Struct getExt(@NonNull Context context);

    @NonNull
    String getNetworkKey();

    @NonNull
    String getNetworkName();
}
