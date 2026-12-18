package com.google.android.gms.internal.ads;

import com.facebook.ads.AdError;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzbch$zzbc extends zzgyv<zzbch$zzbc, zza> implements zzbch$zzbd {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    private static final zzbch$zzbc zzd;
    private static volatile zzhao<zzbch$zzbc> zze;
    private int zzf;
    private int zzg = AdError.NETWORK_ERROR_CODE;
    private zzbch$zzaw zzh;
    private zzbch$zzap zzi;

    /* JADX INFO: Access modifiers changed from: private */
    public void zzG() {
        this.zzh = null;
        this.zzf &= -3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzH() {
        this.zzi = null;
        this.zzf &= -5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzI() {
        this.zzf &= -2;
        this.zzg = AdError.NETWORK_ERROR_CODE;
    }

    public static zzbch$zzbc zzh() {
        return zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzbd
    public boolean zzn() {
        return (this.zzf & 2) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzbd
    public boolean zzo() {
        return (this.zzf & 4) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzbd
    public boolean zzp() {
        return (this.zzf & 1) != 0;
    }

    static {
        zzbch$zzbc zzbch_zzbc = new zzbch$zzbc();
        zzd = zzbch_zzbc;
        zzgyv.zzbZ(zzbch$zzbc.class, zzbch_zzbc);
    }

    public static zza zzd() {
        return (zza) zzd.zzaZ();
    }

    public static zza zzf(zzbch$zzbc zzbch_zzbc) {
        return (zza) zzd.zzba(zzbch_zzbc);
    }

    public static zzbch$zzbc zzi(InputStream inputStream) throws IOException {
        return (zzbch$zzbc) zzgyv.zzbk(zzd, inputStream);
    }

    public static zzbch$zzbc zzj(InputStream inputStream, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzbc) zzgyv.zzbl(zzd, inputStream, zzgyfVar);
    }

    public static zzbch$zzbc zzk(zzgxn zzgxnVar) throws zzgzk {
        return (zzbch$zzbc) zzgyv.zzbm(zzd, zzgxnVar);
    }

    public static zzbch$zzbc zzl(zzgxt zzgxtVar) throws IOException {
        return (zzbch$zzbc) zzgyv.zzbn(zzd, zzgxtVar);
    }

    public static zzbch$zzbc zzm(InputStream inputStream) throws IOException {
        return (zzbch$zzbc) zzgyv.zzbo(zzd, inputStream);
    }

    public static zzbch$zzbc zzq(ByteBuffer byteBuffer) throws zzgzk {
        return (zzbch$zzbc) zzgyv.zzbp(zzd, byteBuffer);
    }

    public static zzbch$zzbc zzr(byte[] bArr) throws zzgzk {
        return (zzbch$zzbc) zzgyv.zzbq(zzd, bArr);
    }

    public static zzbch$zzbc zzs(zzgxn zzgxnVar, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzbc) zzgyv.zzbr(zzd, zzgxnVar, zzgyfVar);
    }

    public static zzbch$zzbc zzt(zzgxt zzgxtVar, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzbc) zzgyv.zzbs(zzd, zzgxtVar, zzgyfVar);
    }

    public static zzbch$zzbc zzu(InputStream inputStream, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzbc) zzgyv.zzbu(zzd, inputStream, zzgyfVar);
    }

    public static zzbch$zzbc zzv(ByteBuffer byteBuffer, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzbc) zzgyv.zzbv(zzd, byteBuffer, zzgyfVar);
    }

    public static zzbch$zzbc zzw(byte[] bArr, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzbc) zzgyv.zzbx(zzd, bArr, zzgyfVar);
    }

    public static zzhao<zzbch$zzbc> zzx() {
        return zzd.zzbN();
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzbd
    public zzbch.zzq zza() {
        zzbch.zzq zzqVarZzb = zzbch.zzq.zzb(this.zzg);
        return zzqVarZzb == null ? zzbch.zzq.zzc : zzqVarZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzbd
    public zzbch$zzap zzb() {
        zzbch$zzap zzbch_zzap = this.zzi;
        return zzbch_zzap == null ? zzbch$zzap.zzi() : zzbch_zzap;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzbd
    public zzbch$zzaw zzc() {
        zzbch$zzaw zzbch_zzaw = this.zzh;
        return zzbch_zzaw == null ? zzbch$zzaw.zzg() : zzbch_zzaw;
    }

    private zzbch$zzbc() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzJ(zzbch$zzaw zzbch_zzaw) {
        zzbch_zzaw.getClass();
        zzbch$zzaw zzbch_zzaw2 = this.zzh;
        if (zzbch_zzaw2 != null && zzbch_zzaw2 != zzbch$zzaw.zzg()) {
            zzbch$zzaw.zza zzaVarZzb = zzbch$zzaw.zzb(zzbch_zzaw2);
            zzaVarZzb.zzbj(zzbch_zzaw);
            zzbch_zzaw = (zzbch$zzaw) zzaVarZzb.zzbs();
        }
        this.zzh = zzbch_zzaw;
        this.zzf |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzK(zzbch$zzap zzbch_zzap) {
        zzbch_zzap.getClass();
        zzbch$zzap zzbch_zzap2 = this.zzi;
        if (zzbch_zzap2 != null && zzbch_zzap2 != zzbch$zzap.zzi()) {
            zzbch$zzap.zza zzaVarZzd = zzbch$zzap.zzd(zzbch_zzap2);
            zzaVarZzd.zzbj(zzbch_zzap);
            zzbch_zzap = (zzbch$zzap) zzaVarZzd.zzbs();
        }
        this.zzi = zzbch_zzap;
        this.zzf |= 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzL(zzbch$zzaw zzbch_zzaw) {
        zzbch_zzaw.getClass();
        this.zzh = zzbch_zzaw;
        this.zzf |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzM(zzbch$zzap zzbch_zzap) {
        zzbch_zzap.getClass();
        this.zzi = zzbch_zzap;
        this.zzf |= 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzN(zzbch.zzq zzqVar) {
        this.zzg = zzqVar.zza();
        this.zzf |= 1;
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
                                zzhao<zzbch$zzbc> zzgyqVar = zze;
                                if (zzgyqVar == null) {
                                    synchronized (zzbch$zzbc.class) {
                                        zzgyqVar = zze;
                                        if (zzgyqVar == null) {
                                            zzgyqVar = new zzgyq<>(zzd);
                                            zze = zzgyqVar;
                                        }
                                    }
                                }
                                return zzgyqVar;
                            }
                            throw null;
                        }
                        return zzd;
                    }
                    return new zza(null);
                }
                return new zzbch$zzbc();
            }
            return zzgyv.zzbQ(zzd, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"zzf", "zzg", zzbch.zzq.zze(), "zzh", "zzi"});
        }
        return (byte) 1;
    }
}
