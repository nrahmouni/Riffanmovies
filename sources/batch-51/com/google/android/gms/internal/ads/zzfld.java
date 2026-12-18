package com.google.android.gms.internal.ads;

import android.view.View;
import androidx.annotation.Nullable;
import java.util.UUID;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class zzfld {
    public abstract void zzb(View view, zzflk zzflkVar, @Nullable String str);

    public abstract void zzc();

    public abstract void zzd(@Nullable View view);

    public abstract void zze();

    public static zzfld zza(zzfle zzfleVar, zzflf zzflfVar) {
        zzfmz.zza();
        return new zzflh(zzfleVar, zzflfVar, UUID.randomUUID().toString());
    }
}
