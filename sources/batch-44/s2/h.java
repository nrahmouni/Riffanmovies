package s2;

import androidx.annotation.NonNull;
import com.google.android.gms.ads.AdError;

/* JADX INFO: compiled from: InMobiConstants.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class h {
    @NonNull
    public static AdError a(int i, @NonNull String str) {
        return new AdError(i, str, "com.google.ads.mediation.inmobi");
    }

    @NonNull
    public static AdError b(int i, @NonNull String str) {
        return new AdError(i, str, "com.inmobi.sdk");
    }
}
