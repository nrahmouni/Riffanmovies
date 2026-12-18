package com.google.android.gms.internal.ads;

import android.media.MediaPlayer;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
final class zzcav implements Runnable {
    public final /* synthetic */ MediaPlayer zza;
    public final /* synthetic */ zzcbd zzb;

    public zzcav(zzcbd zzcbdVar, MediaPlayer mediaPlayer) {
        this.zza = mediaPlayer;
        this.zzb = zzcbdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzcbd zzcbdVar = this.zzb;
        zzcbd.zzm(zzcbdVar, this.zza);
        if (zzcbdVar.zzr != null) {
            zzcbdVar.zzr.zzf();
        }
    }
}
