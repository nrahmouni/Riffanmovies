package sg.bigo.ads.api;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public interface AdLoader<T> {

    public interface Builder<T extends Ad, S extends Builder, U extends AdLoader> {
        @NonNull
        U build();

        @NonNull
        S withAdLoadListener(@Nullable AdLoadListener<T> adLoadListener);

        @NonNull
        S withExt(String str);
    }
}
