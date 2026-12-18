package com.google.android.gms.internal.ads;

import android.content.DialogInterface;
import android.content.Intent;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
final class zzbsh implements DialogInterface.OnClickListener {
    public final /* synthetic */ zzbsj zza;

    public zzbsh(zzbsj zzbsjVar) {
        this.zza = zzbsjVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        zzbsj zzbsjVar = this.zza;
        Intent intentZzb = zzbsjVar.zzb();
        com.google.android.gms.ads.internal.zzv.zzr();
        com.google.android.gms.ads.internal.util.zzs.zzU(zzbsjVar.zzb, intentZzb);
    }
}
