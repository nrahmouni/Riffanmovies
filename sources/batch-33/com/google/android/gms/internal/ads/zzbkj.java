package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class zzbkj implements zzbkd {
    private final Context zza;
    private final Map zzb;

    public zzbkj(Context context, Map map) {
        this.zza = context;
        this.zzb = map;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0051 */
    @Override // com.google.android.gms.internal.ads.zzbkd
    public final void zza(Object obj, Map map) {
        byte b;
        zzbym zzbymVarZzo = com.google.android.gms.ads.internal.zzv.zzo();
        Context context = this.zza;
        if (!zzbymVarZzo.zzp(context)) {
            return;
        }
        String str = (String) map.get("eventName");
        String str2 = (String) map.get("eventId");
        int iHashCode = str.hashCode();
        if (iHashCode != 94399) {
            if (iHashCode != 94401) {
                if (iHashCode == 94407 && str.equals("_ai")) {
                    b = 1;
                } else {
                    b = -1;
                }
            } else if (str.equals("_ac")) {
                b = 0;
            } else {
                b = -1;
            }
        } else if (str.equals("_aa")) {
            b = 2;
        } else {
            b = -1;
        }
        if (b != 0) {
            if (b != 1) {
                if (b != 2) {
                    int i = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzg("logScionEvent gmsg contained unsupported eventName");
                    return;
                } else {
                    com.google.android.gms.ads.internal.zzv.zzo().zzh(context, str2);
                    return;
                }
            }
            com.google.android.gms.ads.internal.zzv.zzo().zzk(context, str2, (Map) this.zzb.get("_ai"));
            return;
        }
        com.google.android.gms.ads.internal.zzv.zzo().zzj(context, str2, (Map) this.zzb.get("_ac"));
    }
}
