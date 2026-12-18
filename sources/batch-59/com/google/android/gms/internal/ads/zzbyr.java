package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import androidx.annotation.GuardedBy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
final class zzbyr {

    @GuardedBy("this")
    private final Map zza = new HashMap();

    @GuardedBy("this")
    private final List zzb = new ArrayList();
    private final Context zzc;
    private final zzbyd zzd;

    public final synchronized void zzc(String str) {
        Map map = this.zza;
        if (map.containsKey(str)) {
            return;
        }
        SharedPreferences defaultSharedPreferences = Objects.equals(str, "__default__") ? PreferenceManager.getDefaultSharedPreferences(this.zzc) : this.zzc.getSharedPreferences(str, 0);
        zzbyq zzbyqVar = new zzbyq(this, str);
        map.put(str, zzbyqVar);
        defaultSharedPreferences.registerOnSharedPreferenceChangeListener(zzbyqVar);
    }

    public final synchronized void zzd(zzbyp zzbypVar) {
        this.zzb.add(zzbypVar);
    }

    public zzbyr(Context context, zzbyd zzbydVar) {
        this.zzc = context;
        this.zzd = zzbydVar;
    }

    public static /* synthetic */ void zzb(zzbyr zzbyrVar, Map map, SharedPreferences sharedPreferences, String str, String str2) {
        if (map.containsKey(str) && ((Set) map.get(str)).contains(str2)) {
            zzbyrVar.zzd.zzd();
        }
    }
}
