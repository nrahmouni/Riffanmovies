package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
final class zzgxh extends zzgxk {
    private final int zzc;
    private final int zzd;

    @Override // com.google.android.gms.internal.ads.zzgxk
    public final int zzc() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzgxk, com.google.android.gms.internal.ads.zzgxn
    public final int zzd() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzgxk, com.google.android.gms.internal.ads.zzgxn
    public final byte zza(int i) {
        zzgxn.zzy(i, this.zzd);
        return ((zzgxk) this).zza[this.zzc + i];
    }

    @Override // com.google.android.gms.internal.ads.zzgxk, com.google.android.gms.internal.ads.zzgxn
    public final byte zzb(int i) {
        return ((zzgxk) this).zza[this.zzc + i];
    }

    @Override // com.google.android.gms.internal.ads.zzgxk, com.google.android.gms.internal.ads.zzgxn
    public final void zze(byte[] bArr, int i, int i2, int i3) {
        System.arraycopy(((zzgxk) this).zza, this.zzc + i, bArr, i2, i3);
    }

    public zzgxh(byte[] bArr, int i, int i2) {
        super(bArr);
        zzgxn.zzq(i, i + i2, bArr.length);
        this.zzc = i;
        this.zzd = i2;
    }
}
