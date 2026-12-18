package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: compiled from: com.google.android.ump:user-messaging-platform@@3.2.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
final class zzaj implements zzaw {
    private final zzah zza;
    private zzbq zzb;

    public /* synthetic */ zzaj(zzah zzahVar, zzal zzalVar) {
        this.zza = zzahVar;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzaw
    public final /* bridge */ /* synthetic */ zzaw zza(zzbq zzbqVar) {
        this.zzb = zzbqVar;
        return this;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzaw
    public final zzax zzb() {
        zzdq.zzb(this.zzb, zzbq.class);
        return new zzak(this.zza, this.zzb);
    }
}
