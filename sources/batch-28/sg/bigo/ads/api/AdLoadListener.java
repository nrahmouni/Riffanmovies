package sg.bigo.ads.api;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import sg.bigo.ads.api.Ad;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public interface AdLoadListener<T extends Ad> {
    @MainThread
    void onAdLoaded(@NonNull T t);

    @MainThread
    void onError(@NonNull AdError adError);
}
