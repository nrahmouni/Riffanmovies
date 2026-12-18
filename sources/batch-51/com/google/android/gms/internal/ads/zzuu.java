package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzuu implements zzvg {
    private final zzut zza;
    private final zzakp zzb;

    public zzuu(Context context, zzady zzadyVar) {
        zzgp zzgpVar = new zzgp(context);
        zzakk zzakkVar = new zzakk();
        this.zzb = zzakkVar;
        zzut zzutVar = new zzut(zzadyVar, zzakkVar);
        this.zza = zzutVar;
        zzutVar.zza(zzgpVar);
    }
}
