package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzclh implements zzclb {
    private final zzdvb zza;

    public zzclh(zzdvb zzdvbVar) {
        this.zza = zzdvbVar;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0033 */
    @Override // com.google.android.gms.internal.ads.zzclb
    public final void zza(Map map) {
        byte b;
        String str = (String) map.get("gesture");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        int iHashCode = str.hashCode();
        if (iHashCode != 97520651) {
            if (iHashCode == 109399814 && str.equals("shake")) {
                b = 0;
            } else {
                b = -1;
            }
        } else if (str.equals("flick")) {
            b = 1;
        } else {
            b = -1;
        }
        if (b == 0) {
            this.zza.zzm(zzdux.zzb);
        } else if (b != 1) {
            this.zza.zzm(zzdux.zza);
        } else {
            this.zza.zzm(zzdux.zzc);
        }
    }
}
