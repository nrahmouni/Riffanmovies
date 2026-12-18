package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class zzaz extends IOException {
    public final boolean zza;
    public final int zzb;

    public static zzaz zza(@Nullable String str, @Nullable Throwable th) {
        return new zzaz(str, th, true, 1);
    }

    public static zzaz zzb(@Nullable String str, @Nullable Throwable th) {
        return new zzaz(str, th, true, 0);
    }

    public static zzaz zzc(@Nullable String str) {
        return new zzaz(str, null, false, 1);
    }

    public zzaz(@Nullable String str, @Nullable Throwable th, boolean z, int i) {
        super(str, th);
        this.zza = z;
        this.zzb = i;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        String strConcat;
        String message = super.getMessage();
        if (message != null) {
            strConcat = message.concat(" ");
        } else {
            strConcat = "";
        }
        return strConcat + "{contentIsMalformed=" + this.zza + ", dataType=" + this.zzb + "}";
    }
}
