package io.bidmachine.ads.networks.gam_dynamic;

import androidx.annotation.NonNull;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public interface InternalAdData {
    @NonNull
    String getAdUnitId();

    @NonNull
    Map<String, Object> getCustomParamsMap();

    double getPrice();
}
