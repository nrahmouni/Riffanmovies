package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
final class zzeik implements zzcxa {
    public boolean zza = false;
    public final /* synthetic */ zzedh zzb;
    public final /* synthetic */ zzcai zzc;

    public zzeik(zzeil zzeilVar, zzedh zzedhVar, zzcai zzcaiVar) {
        this.zzb = zzedhVar;
        this.zzc = zzcaiVar;
    }

    private final synchronized void zze(com.google.android.gms.ads.internal.client.zze zzeVar) {
        int i = 1;
        if (true == ((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzfJ)).booleanValue()) {
            i = 3;
        }
        this.zzc.zzd(new zzedi(i, zzeVar));
    }

    public final synchronized void zza(int i) {
        if (this.zza) {
            return;
        }
        this.zza = true;
        zze(new com.google.android.gms.ads.internal.client.zze(i, zzeil.zze(this.zzb.zza, i), "undefined", null, null));
    }

    public final synchronized void zzb(com.google.android.gms.ads.internal.client.zze zzeVar) {
        if (this.zza) {
            return;
        }
        this.zza = true;
        zze(zzeVar);
    }

    public final synchronized void zzc(int i, @Nullable String str) {
        if (this.zza) {
            return;
        }
        this.zza = true;
        if (str == null) {
            str = zzeil.zze(this.zzb.zza, i);
        }
        zze(new com.google.android.gms.ads.internal.client.zze(i, str, "undefined", null, null));
    }

    public final synchronized void zzd() {
        this.zzc.zzc(null);
    }
}
