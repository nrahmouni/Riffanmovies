package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class zzerc implements zzetu {
    private final zzgdm zza;
    private final zzfco zzb;

    public zzerc(zzgdm zzgdmVar, zzfco zzfcoVar) {
        this.zza = zzgdmVar;
        this.zzb = zzfcoVar;
    }

    @Override // com.google.android.gms.internal.ads.zzetu
    public final int zza() {
        return 21;
    }

    public static /* synthetic */ zzerd zzc(zzerc zzercVar) {
        return new zzerd("requester_type_2".equals(com.google.android.gms.ads.nonagon.signalgeneration.zzaa.zzc(zzercVar.zzb.zzd)));
    }

    @Override // com.google.android.gms.internal.ads.zzetu
    public final o5.i zzb() {
        return this.zza.zzb(new zzerb(this));
    }
}
