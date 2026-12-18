package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class zzgk extends IOException {
    public final int zza;

    public zzgk(int i) {
        this.zza = i;
    }

    public zzgk(@Nullable String str, int i) {
        super(str);
        this.zza = i;
    }

    public zzgk(@Nullable String str, @Nullable Throwable th, int i) {
        super(str, th);
        this.zza = i;
    }

    public zzgk(@Nullable Throwable th, int i) {
        super(th);
        this.zza = i;
    }
}
