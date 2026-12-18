package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class zzetx {
    private final Context zza;
    private final Set zzb;
    private final Executor zzc;
    private final zzfhm zzd;
    private final zzdsc zze;
    private long zzf = 0L;

    @GuardedBy("this")
    private int zzg = 0;

    public zzetx(Context context, Executor executor, Set set, zzfhm zzfhmVar, zzdsc zzdscVar) {
        this.zza = context;
        this.zzc = executor;
        this.zzb = set;
        this.zzd = zzfhmVar;
        this.zze = zzdscVar;
    }

    public final o5.i zza(final Object obj, @Nullable final Bundle bundle, final boolean z) {
        zzfhb zzfhbVarZza = zzfha.zza(this.zza, 8);
        zzfhbVarZza.zzi();
        Set<zzetu> set = this.zzb;
        final ArrayList arrayList = new ArrayList(set.size());
        List arrayList2 = new ArrayList();
        zzbct zzbctVar = zzbdc.zzlW;
        if (!((String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbctVar)).isEmpty()) {
            arrayList2 = Arrays.asList(((String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbctVar)).split(","));
        }
        List list = arrayList2;
        this.zzf = com.google.android.gms.ads.internal.zzv.zzD().elapsedRealtime();
        final Bundle bundle2 = new Bundle();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzco)).booleanValue() && bundle != null) {
            long jCurrentTimeMillis = com.google.android.gms.ads.internal.zzv.zzD().currentTimeMillis();
            if (obj instanceof zzcut) {
                bundle.putLong(zzdrk.zze.zza(), jCurrentTimeMillis);
            } else {
                bundle.putLong(zzdrk.zzh.zza(), jCurrentTimeMillis);
            }
        }
        for (final zzetu zzetuVar : set) {
            if (!list.contains(String.valueOf(zzetuVar.zza()))) {
                final long jElapsedRealtime = com.google.android.gms.ads.internal.zzv.zzD().elapsedRealtime();
                o5.i iVarZzb = zzetuVar.zzb();
                iVarZzb.addListener(new Runnable() { // from class: com.google.android.gms.internal.ads.zzetv
                    @Override // java.lang.Runnable
                    public final void run() {
                        zzetx.zzb(this.zza, jElapsedRealtime, zzetuVar, bundle2);
                    }
                }, zzcad.zzg);
                arrayList.add(iVarZzb);
            }
        }
        o5.i iVarZza = zzgdb.zzb(arrayList).zza(new Callable() { // from class: com.google.android.gms.internal.ads.zzetw
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Object obj2;
                Bundle bundle3;
                Iterator it = arrayList.iterator();
                while (true) {
                    obj2 = obj;
                    if (!it.hasNext()) {
                        break;
                    }
                    zzett zzettVar = (zzett) ((o5.i) it.next()).get();
                    if (zzettVar != null) {
                        boolean z2 = z;
                        zzettVar.zzb(obj2);
                        if (z2) {
                            zzettVar.zza(obj2);
                        }
                    }
                }
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzco)).booleanValue() && (bundle3 = bundle) != null) {
                    Bundle bundle4 = bundle2;
                    long jCurrentTimeMillis2 = com.google.android.gms.ads.internal.zzv.zzD().currentTimeMillis();
                    if (obj2 instanceof zzcut) {
                        bundle3.putLong(zzdrk.zzf.zza(), jCurrentTimeMillis2);
                        bundle3.putBundle("client_sig_latency_key", bundle4);
                    } else {
                        bundle3.putLong(zzdrk.zzi.zza(), jCurrentTimeMillis2);
                        bundle3.putBundle("gms_sig_latency_key", bundle4);
                    }
                }
                return obj2;
            }
        }, this.zzc);
        if (zzfhp.zza()) {
            zzfhl.zza(iVarZza, this.zzd, zzfhbVarZza);
        }
        return iVarZza;
    }

    public static /* synthetic */ void zzb(zzetx zzetxVar, long j, zzetu zzetuVar, Bundle bundle) {
        long jElapsedRealtime = com.google.android.gms.ads.internal.zzv.zzD().elapsedRealtime() - j;
        if (((Boolean) zzbfe.zza.zze()).booleanValue()) {
            com.google.android.gms.ads.internal.util.zze.zza("Signal runtime (ms) : " + zzfvv.zzc(zzetuVar.getClass().getCanonicalName()) + " = " + jElapsedRealtime);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzco)).booleanValue()) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzcu)).booleanValue()) {
                synchronized (zzetxVar) {
                    bundle.putLong("sig" + zzetuVar.zza(), jElapsedRealtime);
                }
            }
        }
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzcm)).booleanValue()) {
            return;
        }
        zzdsb zzdsbVarZza = zzetxVar.zze.zza();
        zzdsbVarZza.zzb("action", "lat_ms");
        zzdsbVarZza.zzb("lat_grp", "sig_lat_grp");
        zzdsbVarZza.zzb("lat_id", String.valueOf(zzetuVar.zza()));
        zzdsbVarZza.zzb("clat_ms", String.valueOf(jElapsedRealtime));
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzcn)).booleanValue()) {
            synchronized (zzetxVar) {
                zzetxVar.zzg++;
            }
            zzdsbVarZza.zzb("seq_num", com.google.android.gms.ads.internal.zzv.zzp().zzh().zzd());
            synchronized (zzetxVar) {
                if (zzetxVar.zzg == zzetxVar.zzb.size() && zzetxVar.zzf != 0) {
                    zzetxVar.zzg = 0;
                    String strValueOf = String.valueOf(com.google.android.gms.ads.internal.zzv.zzD().elapsedRealtime() - zzetxVar.zzf);
                    if (zzetuVar.zza() > 39 && zzetuVar.zza() < 52) {
                        zzdsbVarZza.zzb("lat_gmssg", strValueOf);
                    } else {
                        zzdsbVarZza.zzb("lat_clsg", strValueOf);
                    }
                }
            }
        }
        zzdsbVarZza.zzk();
    }
}
