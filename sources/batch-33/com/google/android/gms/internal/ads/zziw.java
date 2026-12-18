package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Build;
import android.os.Looper;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class zziw {
    public final Context zza;
    public zzdj zzb;
    public zzfvw zzc;
    public zzfvw zzd;
    public zzfvw zze;
    public zzfvw zzf;
    public zzfvw zzg;
    public zzfut zzh;
    public Looper zzi;
    public int zzj;
    public zze zzk;
    public int zzl;
    public boolean zzm;
    public zzmi zzn;
    public zzmh zzo;
    public long zzp;
    public long zzq;
    public boolean zzr;
    public boolean zzs;
    public String zzt;
    public zzig zzu;

    public zziw(final Context context, zzcek zzcekVar) {
        zzip zzipVar = new zzip(zzcekVar);
        zziq zziqVar = new zziq(context);
        zzfvw zzfvwVar = new zzfvw() { // from class: com.google.android.gms.internal.ads.zzir
            @Override // com.google.android.gms.internal.ads.zzfvw
            public final Object zza() {
                return new zzyu(context);
            }
        };
        zzfvw zzfvwVar2 = new zzfvw() { // from class: com.google.android.gms.internal.ads.zzis
            @Override // com.google.android.gms.internal.ads.zzfvw
            public final Object zza() {
                return new zzij();
            }
        };
        zzit zzitVar = new zzit(context);
        zzfut zzfutVar = new zzfut() { // from class: com.google.android.gms.internal.ads.zziu
            @Override // com.google.android.gms.internal.ads.zzfut
            public final Object apply(Object obj) {
                return new zzot((zzdj) obj);
            }
        };
        context.getClass();
        this.zza = context;
        this.zzc = zzipVar;
        this.zzd = zziqVar;
        this.zze = zzfvwVar;
        this.zzf = zzfvwVar2;
        this.zzg = zzitVar;
        this.zzh = zzfutVar;
        this.zzi = zzex.zzz();
        this.zzk = zze.zza;
        this.zzl = 1;
        this.zzm = true;
        this.zzn = zzmi.zzb;
        this.zzo = zzmh.zza;
        this.zzu = new zzig(0.97f, 1.03f, 1000L, 1.0E-7f, zzex.zzs(20L), zzex.zzs(500L), 0.999f, null);
        this.zzb = zzdj.zza;
        this.zzp = 500L;
        this.zzq = 2000L;
        this.zzr = true;
        this.zzt = "";
        this.zzj = -1000;
        if (Build.VERSION.SDK_INT >= 35) {
            int i = zzim.zza;
        }
    }

    public static /* synthetic */ zzvg zza(Context context) {
        return new zzuu(context, new zzado());
    }
}
