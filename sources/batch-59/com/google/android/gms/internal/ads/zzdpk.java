package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzdpk implements zzcwm {

    @Nullable
    private final zzcfe zza;

    public zzdpk(@Nullable zzcfe zzcfeVar) {
        this.zza = zzcfeVar;
    }

    public final void zzdj(@Nullable Context context) {
        zzcfe zzcfeVar = this.zza;
        if (zzcfeVar != null) {
            zzcfeVar.destroy();
        }
    }

    public final void zzdl(@Nullable Context context) {
        zzcfe zzcfeVar = this.zza;
        if (zzcfeVar != null) {
            zzcfeVar.onPause();
        }
    }

    public final void zzdm(@Nullable Context context) {
        zzcfe zzcfeVar = this.zza;
        if (zzcfeVar != null) {
            zzcfeVar.onResume();
        }
    }
}
