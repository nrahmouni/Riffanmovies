package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class zzeho implements zzedg {
    private final Map zza = new HashMap();
    private final zzdps zzb;

    @Override // com.google.android.gms.internal.ads.zzedg
    @Nullable
    public final zzedh zza(String str, JSONObject jSONObject) throws zzfcv {
        zzedh zzedhVar;
        synchronized (this) {
            Map map = this.zza;
            zzedhVar = (zzedh) map.get(str);
            if (zzedhVar == null) {
                zzedhVar = new zzedh(this.zzb.zzc(str, jSONObject), new zzeew(), str);
                map.put(str, zzedhVar);
            }
        }
        return zzedhVar;
    }

    public zzeho(zzdps zzdpsVar) {
        this.zzb = zzdpsVar;
    }
}
