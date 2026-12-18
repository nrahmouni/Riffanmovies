package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Binder;
import androidx.annotation.Nullable;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzbbw {

    @Nullable
    private zzbbl zza;
    private boolean zzb;
    private final Context zzc;
    private final Object zzd = new Object();

    public zzbbw(Context context) {
        this.zzc = context;
    }

    public static /* bridge */ /* synthetic */ void zze(zzbbw zzbbwVar) {
        synchronized (zzbbwVar.zzd) {
            zzbbl zzbblVar = zzbbwVar.zza;
            if (zzbblVar == null) {
                return;
            }
            zzbblVar.disconnect();
            zzbbwVar.zza = null;
            Binder.flushPendingCommands();
        }
    }

    public final Future zzc(zzbbm zzbbmVar) {
        zzbbq zzbbqVar = new zzbbq(this);
        zzbbu zzbbuVar = new zzbbu(this, zzbbmVar, zzbbqVar);
        zzbbv zzbbvVar = new zzbbv(this, zzbbqVar);
        synchronized (this.zzd) {
            zzbbl zzbblVar = new zzbbl(this.zzc, com.google.android.gms.ads.internal.zzv.zzv().zzb(), zzbbuVar, zzbbvVar);
            this.zza = zzbblVar;
            zzbblVar.checkAvailabilityAndConnect();
        }
        return zzbbqVar;
    }
}
