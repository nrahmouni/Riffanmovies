package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class zzfuy {
    private final String zza;
    private final zzfux zzb;
    private zzfux zzc;

    public final String toString() {
        StringBuilder sb = new StringBuilder(32);
        sb.append(this.zza);
        sb.append('{');
        zzfux zzfuxVar = this.zzb.zzb;
        String str = "";
        while (zzfuxVar != null) {
            Object obj = zzfuxVar.zza;
            sb.append(str);
            if (obj == null || !obj.getClass().isArray()) {
                sb.append(obj);
            } else {
                String strDeepToString = Arrays.deepToString(new Object[]{obj});
                sb.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
            }
            zzfuxVar = zzfuxVar.zzb;
            str = ", ";
        }
        sb.append('}');
        return sb.toString();
    }

    public final zzfuy zza(Object obj) {
        zzfux zzfuxVar = new zzfux();
        this.zzc.zzb = zzfuxVar;
        this.zzc = zzfuxVar;
        zzfuxVar.zza = obj;
        return this;
    }

    public /* synthetic */ zzfuy(String str, zzfuz zzfuzVar) {
        zzfux zzfuxVar = new zzfux();
        this.zzb = zzfuxVar;
        this.zzc = zzfuxVar;
        str.getClass();
        this.zza = str;
    }
}
