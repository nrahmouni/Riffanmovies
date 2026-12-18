package com.google.android.gms.internal.ads;

import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class zzbpg implements zzgci {
    private final String zza = "google.afma.activeView.handleUpdate";
    private final o5.i zzb;

    public zzbpg(o5.i iVar, String str, zzbon zzbonVar, zzbom zzbomVar) {
        this.zzb = iVar;
    }

    public static /* synthetic */ o5.i zzb(zzbpg zzbpgVar, Object obj, zzboh zzbohVar) throws JSONException {
        zzcai zzcaiVar = new zzcai();
        com.google.android.gms.ads.internal.zzv.zzr();
        String string = UUID.randomUUID().toString();
        zzbkc.zzo.zzc(string, new zzbpf(zzbpgVar, zzcaiVar));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("id", string);
        jSONObject.put("args", (JSONObject) obj);
        zzbohVar.zzp(zzbpgVar.zza, jSONObject);
        return zzcaiVar;
    }

    public final o5.i zzc(final Object obj) {
        return zzgdb.zzn(this.zzb, new zzgci() { // from class: com.google.android.gms.internal.ads.zzbpe
            @Override // com.google.android.gms.internal.ads.zzgci
            public final o5.i zza(Object obj2) {
                return zzbpg.zzb(this.zza, obj, (zzboh) obj2);
            }
        }, zzcad.zzg);
    }

    @Override // com.google.android.gms.internal.ads.zzgci
    public final o5.i zza(Object obj) throws Exception {
        return zzc(obj);
    }
}
