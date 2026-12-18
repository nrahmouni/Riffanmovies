package io.bidmachine;

import androidx.annotation.NonNull;
import io.bidmachine.IAd;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public interface AdFullScreenListener<AdType extends IAd> {
    void onAdClosed(@NonNull AdType adtype, boolean z);
}
