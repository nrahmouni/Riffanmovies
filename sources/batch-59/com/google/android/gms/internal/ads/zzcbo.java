package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzcbo {
    private final Context zza;
    private final zzcbz zzb;
    private final ViewGroup zzc;

    @Nullable
    private final zzdsc zzd;
    private zzcbn zze;

    public final zzcbn zza() {
        return this.zze;
    }

    @Nullable
    public final Integer zzb() {
        zzcbn zzcbnVar = this.zze;
        if (zzcbnVar != null) {
            return zzcbnVar.zzl();
        }
        return null;
    }

    public final void zzd(int i, int i2, int i3, int i4, int i5, boolean z, zzcby zzcbyVar) {
        if (this.zze != null) {
            return;
        }
        zzcbz zzcbzVar = this.zzb;
        zzbdj.zza(zzcbzVar.zzl().zza(), zzcbzVar.zzk(), new String[]{"vpr2"});
        zzcbn zzcbnVar = new zzcbn(this.zza, zzcbzVar, i5, z, zzcbzVar.zzl().zza(), zzcbyVar, this.zzd);
        this.zze = zzcbnVar;
        this.zzc.addView(zzcbnVar, 0, new ViewGroup.LayoutParams(-1, -1));
        this.zze.zzF(i, i2, i3, i4);
        zzcbzVar.zzz(false);
    }

    public final void zzc(int i, int i2, int i3, int i4) {
        Preconditions.checkMainThread("The underlay may only be modified from the UI thread.");
        zzcbn zzcbnVar = this.zze;
        if (zzcbnVar != null) {
            zzcbnVar.zzF(i, i2, i3, i4);
        }
    }

    public final void zze() {
        Preconditions.checkMainThread("onDestroy must be called from the UI thread.");
        zzcbn zzcbnVar = this.zze;
        if (zzcbnVar != null) {
            zzcbnVar.zzq();
            this.zzc.removeView(this.zze);
            this.zze = null;
        }
    }

    public final void zzf() {
        Preconditions.checkMainThread("onPause must be called from the UI thread.");
        zzcbn zzcbnVar = this.zze;
        if (zzcbnVar != null) {
            zzcbnVar.zzu();
        }
    }

    public final void zzg(int i) {
        zzcbn zzcbnVar = this.zze;
        if (zzcbnVar != null) {
            zzcbnVar.zzC(i);
        }
    }

    public zzcbo(Context context, ViewGroup viewGroup, zzcfe zzcfeVar, @Nullable zzdsc zzdscVar) {
        this.zza = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        this.zzc = viewGroup;
        this.zzb = zzcfeVar;
        this.zze = null;
        this.zzd = zzdscVar;
    }
}
