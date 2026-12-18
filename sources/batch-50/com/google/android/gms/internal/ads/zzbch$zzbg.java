package com.google.android.gms.internal.ads;

import com.facebook.ads.AdError;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzbch$zzbg extends zzgyv<zzbch$zzbg, zza> implements zzbch$zzbh {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    private static final zzbch$zzbg zzd;
    private static volatile zzhao<zzbch$zzbg> zze;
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

    public static zzbch$zzbg zzh() {
        return zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzbh
    public boolean zzn() {
        return (this.zzf & 2) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzbh
    public boolean zzo() {
        return (this.zzf & 4) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzbh
    public boolean zzp() {
        return (this.zzf & 1) != 0;
    }

    static {
        zzbch$zzbg zzbch_zzbg = new zzbch$zzbg();
        zzd = zzbch_zzbg;
        zzgyv.zzbZ(zzbch$zzbg.class, zzbch_zzbg);
    }

    public static zza zzd() {
        return (zza) zzd.zzaZ();
    }

    public static zza zzf(zzbch$zzbg zzbch_zzbg) {
        return (zza) zzd.zzba(zzbch_zzbg);
    }

    public static zzbch$zzbg zzi(InputStream inputStream) throws IOException {
        return (zzbch$zzbg) zzgyv.zzbk(zzd, inputStream);
    }

    public static zzbch$zzbg zzj(InputStream inputStream, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzbg) zzgyv.zzbl(zzd, inputStream, zzgyfVar);
    }

    public static zzbch$zzbg zzk(zzgxn zzgxnVar) throws zzgzk {
        return (zzbch$zzbg) zzgyv.zzbm(zzd, zzgxnVar);
    }

    public static zzbch$zzbg zzl(zzgxt zzgxtVar) throws IOException {
        return (zzbch$zzbg) zzgyv.zzbn(zzd, zzgxtVar);
    }

    public static zzbch$zzbg zzm(InputStream inputStream) throws IOException {
        return (zzbch$zzbg) zzgyv.zzbo(zzd, inputStream);
    }

    public static zzbch$zzbg zzq(ByteBuffer byteBuffer) throws zzgzk {
        return (zzbch$zzbg) zzgyv.zzbp(zzd, byteBuffer);
    }

    public static zzbch$zzbg zzr(byte[] bArr) throws zzgzk {
        return (zzbch$zzbg) zzgyv.zzbq(zzd, bArr);
    }

    public static zzbch$zzbg zzs(zzgxn zzgxnVar, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzbg) zzgyv.zzbr(zzd, zzgxnVar, zzgyfVar);
    }

    public static zzbch$zzbg zzt(zzgxt zzgxtVar, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzbg) zzgyv.zzbs(zzd, zzgxtVar, zzgyfVar);
    }

    public static zzbch$zzbg zzu(InputStream inputStream, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzbg) zzgyv.zzbu(zzd, inputStream, zzgyfVar);
    }

    public static zzbch$zzbg zzv(ByteBuffer byteBuffer, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzbg) zzgyv.zzbv(zzd, byteBuffer, zzgyfVar);
    }

    public static zzbch$zzbg zzw(byte[] bArr, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzbg) zzgyv.zzbx(zzd, bArr, zzgyfVar);
    }

    public static zzhao<zzbch$zzbg> zzx() {
        return zzd.zzbN();
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzbh
    public zzbch.zzq zza() {
        zzbch.zzq zzqVarZzb = zzbch.zzq.zzb(this.zzg);
        return zzqVarZzb == null ? zzbch.zzq.zzc : zzqVarZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzbh
    public zzbch$zzap zzb() {
        zzbch$zzap zzbch_zzap = this.zzi;
        return zzbch_zzap == null ? zzbch$zzap.zzi() : zzbch_zzap;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzbh
    public zzbch$zzaw zzc() {
        zzbch$zzaw zzbch_zzaw = this.zzh;
        return zzbch_zzaw == null ? zzbch$zzaw.zzg() : zzbch_zzaw;
    }

    private zzbch$zzbg() {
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
                                zzhao<zzbch$zzbg> zzgyqVar = zze;
                                if (zzgyqVar == null) {
                                    synchronized (zzbch$zzbg.class) {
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
                return new zzbch$zzbg();
            }
            return zzgyv.zzbQ(zzd, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"zzf", "zzg", zzbch.zzq.zze(), "zzh", "zzi"});
        }
        return (byte) 1;
    }
}
