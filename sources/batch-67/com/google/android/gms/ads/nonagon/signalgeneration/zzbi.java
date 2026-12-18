package com.google.android.gms.ads.nonagon.signalgeneration;

import android.os.Bundle;
import android.util.JsonReader;
import com.google.android.gms.internal.ads.zzbvo;
import com.google.android.gms.internal.ads.zzdxg;
import com.google.android.gms.internal.ads.zzdyq;
import com.google.android.gms.internal.ads.zzgci;
import com.google.android.gms.internal.ads.zzgdb;
import java.io.InputStreamReader;
import java.util.concurrent.Executor;
import o5.i;
import org.json.JSONException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class zzbi implements zzgci {
    private final Executor zza;
    private final zzdxg zzb;

    public zzbi(Executor executor, zzdxg zzdxgVar) {
        this.zza = executor;
        this.zzb = zzdxgVar;
    }

    public final /* bridge */ /* synthetic */ i zza(Object obj) throws Exception {
        final zzbvo zzbvoVar = (zzbvo) obj;
        return zzgdb.zzn(this.zzb.zzc(zzbvoVar), new zzgci() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.zzbh
            public final i zza(Object obj2) {
                zzdyq zzdyqVar = (zzdyq) obj2;
                zzbk zzbkVar = new zzbk(new JsonReader(new InputStreamReader(zzdyqVar.zzb())), zzdyqVar.zza());
                zzbvo zzbvoVar2 = zzbvoVar;
                try {
                    zzbkVar.zzb = com.google.android.gms.ads.internal.client.zzbb.zzb().zzn(zzbvoVar2.zza).toString();
                } catch (JSONException unused) {
                    zzbkVar.zzb = "{}";
                }
                Bundle bundle = zzbvoVar2.zzn;
                if (!bundle.isEmpty()) {
                    try {
                        zzbkVar.zzc = com.google.android.gms.ads.internal.client.zzbb.zzb().zzn(bundle).toString();
                    } catch (JSONException unused2) {
                    }
                }
                return zzgdb.zzh(zzbkVar);
            }
        }, this.zza);
    }
}
