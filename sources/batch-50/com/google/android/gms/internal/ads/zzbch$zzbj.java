package com.google.android.gms.internal.ads;

import com.facebook.ads.AdError;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzbch$zzbj extends zzgyv<zzbch$zzbj, zza> implements zzbch$zzbk {
    public static final int zza = 1;
    public static final int zzb = 2;
    private static final zzbch$zzbj zzc;
    private static volatile zzhao<zzbch$zzbj> zzd;
    private int zze;
    private int zzf = AdError.NETWORK_ERROR_CODE;
    private zzbch$zzaw zzg;

    /* JADX INFO: Access modifiers changed from: private */
    public void zzB() {
        this.zzg = null;
        this.zze &= -3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzC() {
        this.zze &= -2;
        this.zzf = AdError.NETWORK_ERROR_CODE;
    }

    public static zzbch$zzbj zzg() {
        return zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzbk
    public boolean zzi() {
        return (this.zze & 2) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzbk
    public boolean zzj() {
        return (this.zze & 1) != 0;
    }

    static {
        zzbch$zzbj zzbch_zzbj = new zzbch$zzbj();
        zzc = zzbch_zzbj;
        zzgyv.zzbZ(zzbch$zzbj.class, zzbch_zzbj);
    }

    public static zza zzc() {
        return (zza) zzc.zzaZ();
    }

    public static zza zzd(zzbch$zzbj zzbch_zzbj) {
        return (zza) zzc.zzba(zzbch_zzbj);
    }

    public static zzbch$zzbj zzh(InputStream inputStream) throws IOException {
        return (zzbch$zzbj) zzgyv.zzbk(zzc, inputStream);
    }

    public static zzbch$zzbj zzk(InputStream inputStream, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzbj) zzgyv.zzbl(zzc, inputStream, zzgyfVar);
    }

    public static zzbch$zzbj zzl(zzgxn zzgxnVar) throws zzgzk {
        return (zzbch$zzbj) zzgyv.zzbm(zzc, zzgxnVar);
    }

    public static zzbch$zzbj zzm(zzgxt zzgxtVar) throws IOException {
        return (zzbch$zzbj) zzgyv.zzbn(zzc, zzgxtVar);
    }

    public static zzbch$zzbj zzn(InputStream inputStream) throws IOException {
        return (zzbch$zzbj) zzgyv.zzbo(zzc, inputStream);
    }

    public static zzbch$zzbj zzo(ByteBuffer byteBuffer) throws zzgzk {
        return (zzbch$zzbj) zzgyv.zzbp(zzc, byteBuffer);
    }

    public static zzbch$zzbj zzp(byte[] bArr) throws zzgzk {
        return (zzbch$zzbj) zzgyv.zzbq(zzc, bArr);
    }

    public static zzbch$zzbj zzq(zzgxn zzgxnVar, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzbj) zzgyv.zzbr(zzc, zzgxnVar, zzgyfVar);
    }

    public static zzbch$zzbj zzr(zzgxt zzgxtVar, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzbj) zzgyv.zzbs(zzc, zzgxtVar, zzgyfVar);
    }

    public static zzbch$zzbj zzs(InputStream inputStream, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzbj) zzgyv.zzbu(zzc, inputStream, zzgyfVar);
    }

    public static zzbch$zzbj zzt(ByteBuffer byteBuffer, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzbj) zzgyv.zzbv(zzc, byteBuffer, zzgyfVar);
    }

    public static zzbch$zzbj zzu(byte[] bArr, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzbj) zzgyv.zzbx(zzc, bArr, zzgyfVar);
    }

    public static zzhao<zzbch$zzbj> zzv() {
        return zzc.zzbN();
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzbk
    public zzbch.zzq zza() {
        zzbch.zzq zzqVarZzb = zzbch.zzq.zzb(this.zzf);
        return zzqVarZzb == null ? zzbch.zzq.zzc : zzqVarZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzbk
    public zzbch$zzaw zzb() {
        zzbch$zzaw zzbch_zzaw = this.zzg;
        return zzbch_zzaw == null ? zzbch$zzaw.zzg() : zzbch_zzaw;
    }

    private zzbch$zzbj() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzD(zzbch$zzaw zzbch_zzaw) {
        zzbch_zzaw.getClass();
        zzbch$zzaw zzbch_zzaw2 = this.zzg;
        if (zzbch_zzaw2 != null && zzbch_zzaw2 != zzbch$zzaw.zzg()) {
            zzbch$zzaw.zza zzaVarZzb = zzbch$zzaw.zzb(zzbch_zzaw2);
            zzaVarZzb.zzbj(zzbch_zzaw);
            zzbch_zzaw = (zzbch$zzaw) zzaVarZzb.zzbs();
        }
        this.zzg = zzbch_zzaw;
        this.zze |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzE(zzbch$zzaw zzbch_zzaw) {
        zzbch_zzaw.getClass();
        this.zzg = zzbch_zzaw;
        this.zze |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzF(zzbch.zzq zzqVar) {
        this.zzf = zzqVar.zza();
        this.zze |= 1;
    }

    @Override // com.google.android.gms.internal.ads.zzgyv
    public final Object zzdd(zzgyu zzgyuVar, Object obj, Object obj2) {
        int iOrdinal = zzgyuVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    if (iOrdinal != 4) {
                        if (iOrdinal != 5) {
                            if (iOrdinal == 6) {
                                zzhao<zzbch$zzbj> zzgyqVar = zzd;
                                if (zzgyqVar == null) {
                                    synchronized (zzbch$zzbj.class) {
                                        zzgyqVar = zzd;
                                        if (zzgyqVar == null) {
                                            zzgyqVar = new zzgyq<>(zzc);
                                            zzd = zzgyqVar;
                                        }
                                    }
                                }
                                return zzgyqVar;
                            }
                            throw null;
                        }
                        return zzc;
                    }
                    return new zza(null);
                }
                return new zzbch$zzbj();
            }
            return zzgyv.zzbQ(zzc, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001", new Object[]{"zze", "zzf", zzbch.zzq.zze(), "zzg"});
        }
        return (byte) 1;
    }
}
