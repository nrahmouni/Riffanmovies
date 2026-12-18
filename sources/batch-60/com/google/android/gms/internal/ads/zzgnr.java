package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class zzgnr {
    private final zzgws zza;
    private final Class zzb;

    public /* synthetic */ zzgnr(zzgws zzgwsVar, Class cls, zzgnq zzgnqVar) {
        this.zza = zzgwsVar;
        this.zzb = cls;
    }

    public static zzgnr zzb(zzgnp zzgnpVar, zzgws zzgwsVar, Class cls) {
        return new zzgno(zzgwsVar, cls, zzgnpVar);
    }

    public abstract zzgfa zza(zzgop zzgopVar) throws GeneralSecurityException;

    public final zzgws zzc() {
        return this.zza;
    }

    public final Class zzd() {
        return this.zzb;
    }
}
