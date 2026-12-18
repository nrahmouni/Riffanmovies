package x2;

import androidx.annotation.NonNull;
import com.google.android.gms.ads.AdError;

/* JADX INFO: compiled from: MintegralConstants.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class b {
    @NonNull
    public static AdError a(int i, @NonNull String str) {
        return new AdError(i, str, "com.google.ads.mediation.mintegral");
    }

    @NonNull
    public static AdError b(int i, @NonNull String str) {
        return new AdError(i, str, "com.mbridge.msdk");
    }
}
