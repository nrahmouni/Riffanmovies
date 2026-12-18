package com.google.android.gms.internal.ads;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class zzak {
    public final Uri zza;

    @Nullable
    public final String zzb;

    @Nullable
    public final zzah zzc;

    @Nullable
    public final zzac zzd;
    public final List zze;

    @Nullable
    public final String zzf;
    public final zzfyf zzg;

    @Nullable
    public final Object zzh;
    public final long zzi;

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzak)) {
            return false;
        }
        zzak zzakVar = (zzak) obj;
        return this.zza.equals(zzakVar.zza) && this.zze.equals(zzakVar.zze) && this.zzg.equals(zzakVar.zzg);
    }

    static {
        String str = zzex.zza;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
        Integer.toString(5, 36);
        Integer.toString(6, 36);
        Integer.toString(7, 36);
    }

    public final int hashCode() {
        return (int) ((((long) (((((this.zza.hashCode() * 923521) + this.zze.hashCode()) * 961) + this.zzg.hashCode()) * 31)) * 31) - Long.MAX_VALUE);
    }

    public /* synthetic */ zzak(Uri uri, String str, zzah zzahVar, zzac zzacVar, List list, String str2, zzfyf zzfyfVar, Object obj, long j, zzao zzaoVar) {
        this.zza = uri;
        int i = zzay.zza;
        this.zzb = null;
        this.zzc = null;
        this.zzd = null;
        this.zze = list;
        this.zzf = null;
        this.zzg = zzfyfVar;
        int i2 = zzfyf.zzd;
        zzfyc zzfycVar = new zzfyc();
        if (zzfyfVar.size() <= 0) {
            zzfycVar.zzi();
            this.zzh = null;
            this.zzi = -9223372036854775807L;
            return;
        }
        throw null;
    }
}
