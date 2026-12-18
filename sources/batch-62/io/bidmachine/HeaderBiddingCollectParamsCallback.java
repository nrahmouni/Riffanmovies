package io.bidmachine;

import androidx.annotation.NonNull;
import io.bidmachine.utils.BMError;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public interface HeaderBiddingCollectParamsCallback {
    void onCollectFail(@NonNull BMError bMError);

    void onCollectFinished(@NonNull Map<String, String> map);
}
