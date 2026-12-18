package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class zzext extends zzexb {
    @Override // com.google.android.gms.internal.ads.zzexb
    public final /* bridge */ /* synthetic */ zzcuw zze(zzcok zzcokVar, zzcva zzcvaVar, zzdbp zzdbpVar) {
        zzcoa zzcoaVarZzc = this.zza.zzc();
        zzcoaVarZzc.zzd(zzcvaVar);
        zzcoaVarZzc.zzc(zzdbpVar);
        return zzcoaVarZzc;
    }

    public zzext(Context context, Executor executor, zzcgz zzcgzVar, zzezk zzezkVar, zzexr zzexrVar, zzfcm zzfcmVar, VersionInfoParcel versionInfoParcel) {
        super(context, executor, zzcgzVar, zzezkVar, zzexrVar, zzfcmVar, versionInfoParcel);
    }
}
