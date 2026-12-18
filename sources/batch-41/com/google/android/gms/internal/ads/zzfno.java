package com.google.android.gms.internal.ads;

import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class zzfno extends zzfnk {
    @Override // android.os.AsyncTask
    public final /* synthetic */ Object doInBackground(Object[] objArr) {
        return this.zzb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzfnl, android.os.AsyncTask
    public final /* synthetic */ void onPostExecute(Object obj) {
        String str = (String) obj;
        zzc(str);
        super.onPostExecute(str);
    }

    public zzfno(zzfnd zzfndVar, HashSet hashSet, JSONObject jSONObject, long j) {
        super(zzfndVar, hashSet, jSONObject, j);
    }

    private final void zzc(String str) {
        zzflz zzflzVarZza = zzflz.zza();
        if (zzflzVarZza != null) {
            for (zzflh zzflhVar : zzflzVarZza.zzc()) {
                if (((zzfnk) this).zza.contains(zzflhVar.zzh())) {
                    zzflhVar.zzg().zzd(str, this.zzc);
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfnl
    /* JADX INFO: renamed from: zza */
    public final void onPostExecute(String str) {
        zzc(str);
        super.onPostExecute(str);
    }
}
