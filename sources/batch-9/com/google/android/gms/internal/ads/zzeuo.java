package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class zzeuo implements zzetu {
    private final com.google.android.gms.ads.internal.util.zzg zza;
    private final Context zzb;
    private final zzgdm zzc;
    private final ScheduledExecutorService zzd;
    private final zzedc zze;
    private final zzfco zzf;
    private final VersionInfoParcel zzg;

    public zzeuo(com.google.android.gms.ads.internal.util.zzg zzgVar, Context context, zzgdm zzgdmVar, ScheduledExecutorService scheduledExecutorService, zzedc zzedcVar, zzfco zzfcoVar, VersionInfoParcel versionInfoParcel) {
        this.zza = zzgVar;
        this.zzb = context;
        this.zzc = zzgdmVar;
        this.zzd = scheduledExecutorService;
        this.zze = zzedcVar;
        this.zzf = zzfcoVar;
        this.zzg = versionInfoParcel;
    }

    @Override // com.google.android.gms.internal.ads.zzetu
    public final int zza() {
        return 56;
    }

    public static /* synthetic */ o5.i zzc(zzeuo zzeuoVar, final Throwable th) {
        zzeuq zzeuqVar;
        zzeuoVar.zzc.zza(new Runnable() { // from class: com.google.android.gms.internal.ads.zzeul
            @Override // java.lang.Runnable
            public final void run() {
                boolean zBooleanValue = ((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzkH)).booleanValue();
                Throwable th2 = th;
                if (zBooleanValue) {
                    com.google.android.gms.ads.internal.zzv.zzp().zzx(th2, "TopicsSignalUnsampled.fetchTopicsSignal");
                } else {
                    com.google.android.gms.ads.internal.zzv.zzp().zzv(th2, "TopicsSignal.fetchTopicsSignal");
                }
            }
        });
        if (th instanceof SecurityException) {
            zzeuqVar = new zzeuq("", 2, null);
        } else if (th instanceof IllegalStateException) {
            zzeuqVar = new zzeuq("", 3, null);
        } else if (th instanceof IllegalArgumentException) {
            zzeuqVar = new zzeuq("", 4, null);
        } else {
            zzeuqVar = th instanceof TimeoutException ? new zzeuq("", 5, null) : new zzeuq("", 0, null);
        }
        return zzgdb.zzh(zzeuqVar);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x003a */
    /* JADX WARN: Code duplicated, block: B:12:0x0050 */
    /* JADX WARN: Code duplicated, block: B:14:0x0064 */
    /* JADX WARN: Code duplicated, block: B:17:0x0077 */
    /* JADX WARN: Code duplicated, block: B:20:0x008a */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x009e, code lost:
    
        if (java.util.Arrays.asList(r0.split(",")).contains(r5.zzb.getPackageName()) != false) goto L30;
     */
    @Override // com.google.android.gms.internal.ads.zzetu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final o5.i zzb() {
        /*
            Method dump skipped, instruction units count: 268
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzeuo.zzb():o5.i");
    }
}
