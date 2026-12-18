package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class zzboy implements zzbok {
    private final zzbom zza;
    private final zzbon zzb;
    private final zzbog zzc;
    private final String zzd;

    public zzboy(zzbog zzbogVar, String str, zzbon zzbonVar, zzbom zzbomVar) {
        this.zzc = zzbogVar;
        this.zzd = str;
        this.zzb = zzbonVar;
        this.zza = zzbomVar;
    }

    public final o5.i zzb(Object obj) {
        zzcai zzcaiVar = new zzcai();
        zzboa zzboaVarZzb = this.zzc.zzb(null);
        com.google.android.gms.ads.internal.util.zze.zza("callJs > getEngine: Promise created");
        zzboaVarZzb.zzj(new zzbov(this, zzboaVarZzb, obj, zzcaiVar), new zzbow(this, zzcaiVar, zzboaVarZzb));
        return zzcaiVar;
    }

    public static /* bridge */ /* synthetic */ void zzd(zzboy zzboyVar, zzboa zzboaVar, zzboh zzbohVar, Object obj, zzcai zzcaiVar) {
        try {
            com.google.android.gms.ads.internal.zzv.zzr();
            String string = UUID.randomUUID().toString();
            zzbkc.zzo.zzc(string, new zzbox(zzboyVar, zzboaVar, zzcaiVar));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", string);
            jSONObject.put("args", zzboyVar.zzb.zzb(obj));
            zzbohVar.zzp(zzboyVar.zzd, jSONObject);
        } catch (Exception e) {
            try {
                zzcaiVar.zzd(e);
                int i = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzh("Unable to invokeJavascript", e);
            } finally {
                zzboaVar.zzb();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgci
    public final o5.i zza(@Nullable Object obj) throws Exception {
        return zzb(obj);
    }
}
