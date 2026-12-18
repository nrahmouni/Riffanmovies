package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.gms.common.util.Strings;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class zzeoh implements zzetu {

    @Nullable
    private final zzeyr zza;

    public zzeoh(@Nullable zzeyr zzeyrVar) {
        this.zza = zzeyrVar;
    }

    public final int zza() {
        return 15;
    }

    public final o5.i zzb() {
        zzeyr zzeyrVar = this.zza;
        if (zzeyrVar == null) {
            return zzgdb.zzh(new zzeog(null));
        }
        String strZza = zzeyrVar.zza();
        return Strings.isEmptyOrWhitespace(strZza) ? zzgdb.zzh(new zzeog(null)) : zzgdb.zzh(new zzeog(strZza));
    }
}
