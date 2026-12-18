package com.google.android.gms.internal.ads;

import android.content.SharedPreferences;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
final class zzbyq implements SharedPreferences.OnSharedPreferenceChangeListener {
    public final /* synthetic */ zzbyr zza;
    private final String zzb;

    public zzbyq(zzbyr zzbyrVar, String str) {
        this.zza = zzbyrVar;
        this.zzb = str;
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        zzbyr zzbyrVar = this.zza;
        synchronized (zzbyrVar) {
            for (zzbyp zzbypVar : zzbyrVar.zzb) {
                zzbyr.zzb(zzbypVar.zza, zzbypVar.zzb, sharedPreferences, this.zzb, str);
            }
        }
    }
}
