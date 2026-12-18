package com.google.android.gms.internal.ads;

import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
final class zzeml implements zzett {
    private final ArrayList zza;

    public /* synthetic */ zzeml(ArrayList arrayList, zzemm zzemmVar) {
        this.zza = arrayList;
    }

    public final /* bridge */ /* synthetic */ void zza(Object obj) {
        ((zzcut) obj).zzb.putStringArrayList("ad_types", this.zza);
    }

    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        ((zzcut) obj).zza.putStringArrayList("ad_types", this.zza);
    }
}
