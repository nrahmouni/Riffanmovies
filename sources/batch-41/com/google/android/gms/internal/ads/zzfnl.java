package com.google.android.gms.internal.ads;

import android.os.AsyncTask;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class zzfnl extends AsyncTask {
    private zzfnm zza;
    public final zzfnd zzd;

    public final void zzb(zzfnm zzfnmVar) {
        this.zza = zzfnmVar;
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: zza, reason: from bridge method before code generation */
    public void onPostExecute(String str) {
        zzfnm zzfnmVar = this.zza;
        if (zzfnmVar != null) {
            zzfnmVar.zza(this);
        }
    }

    public zzfnl(zzfnd zzfndVar) {
        this.zzd = zzfndVar;
    }
}
