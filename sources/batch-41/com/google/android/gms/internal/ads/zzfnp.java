package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class zzfnp extends zzfnk {
    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ Object doInBackground(Object[] objArr) {
        zzfnd zzfndVar = this.zzd;
        JSONObject jSONObject = this.zzb;
        if (zzfmv.zzg(jSONObject, zzfndVar.zza())) {
            return null;
        }
        zzfndVar.zze(jSONObject);
        return jSONObject.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzfnl, android.os.AsyncTask
    public final /* bridge */ /* synthetic */ void onPostExecute(Object obj) {
        onPostExecute((String) obj);
    }

    public zzfnp(zzfnd zzfndVar, HashSet hashSet, JSONObject jSONObject, long j) {
        super(zzfndVar, hashSet, jSONObject, j);
    }

    @Override // com.google.android.gms.internal.ads.zzfnl
    /* JADX INFO: renamed from: zza */
    public final void onPostExecute(String str) {
        zzflz zzflzVarZza;
        if (!TextUtils.isEmpty(str) && (zzflzVarZza = zzflz.zza()) != null) {
            for (zzflh zzflhVar : zzflzVarZza.zzc()) {
                if (((zzfnk) this).zza.contains(zzflhVar.zzh())) {
                    zzflhVar.zzg().zzh(str, this.zzc);
                }
            }
        }
        super.onPostExecute(str);
    }
}
