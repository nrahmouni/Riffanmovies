package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class zzbch$zzb$zza extends zzgyv<zzbch$zzb$zza, zza> implements zzbch$zzb$zzb {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    private static final zzbch$zzb$zza zzd;
    private static volatile zzhao<zzbch$zzb$zza> zze;
    private int zzf;
    private int zzg;
    private zzbch$zzb$zze zzh;
    private zzbch$zzb$zzg zzi;

    /* JADX INFO: Access modifiers changed from: private */
    public void zzG() {
        this.zzf &= -2;
        this.zzg = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzH() {
        this.zzh = null;
        this.zzf &= -3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzI() {
        this.zzi = null;
        this.zzf &= -5;
    }

    public static zzbch$zzb$zza zzd() {
        return zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzb$zzb
    public boolean zzn() {
        return (this.zzf & 1) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzb$zzb
    public boolean zzo() {
        return (this.zzf & 2) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzb$zzb
    public boolean zzp() {
        return (this.zzf & 4) != 0;
    }

    static {
        zzbch$zzb$zza zzbch_zzb_zza = new zzbch$zzb$zza();
        zzd = zzbch_zzb_zza;
        zzgyv.zzbZ(zzbch$zzb$zza.class, zzbch_zzb_zza);
    }

    public static zza zza() {
        return (zza) zzd.zzaZ();
    }

    public static zza zzb(zzbch$zzb$zza zzbch_zzb_zza) {
        return (zza) zzd.zzba(zzbch_zzb_zza);
    }

    public static zzbch$zzb$zza zzf(InputStream inputStream) throws IOException {
        return (zzbch$zzb$zza) zzgyv.zzbk(zzd, inputStream);
    }

    public static zzbch$zzb$zza zzg(InputStream inputStream, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzb$zza) zzgyv.zzbl(zzd, inputStream, zzgyfVar);
    }

    public static zzbch$zzb$zza zzh(zzgxn zzgxnVar) throws zzgzk {
        return (zzbch$zzb$zza) zzgyv.zzbm(zzd, zzgxnVar);
    }

    public static zzbch$zzb$zza zzi(zzgxt zzgxtVar) throws IOException {
        return (zzbch$zzb$zza) zzgyv.zzbn(zzd, zzgxtVar);
    }

    public static zzbch$zzb$zza zzj(InputStream inputStream) throws IOException {
        return (zzbch$zzb$zza) zzgyv.zzbo(zzd, inputStream);
    }

    public static zzbch$zzb$zza zzq(ByteBuffer byteBuffer) throws zzgzk {
        return (zzbch$zzb$zza) zzgyv.zzbp(zzd, byteBuffer);
    }

    public static zzbch$zzb$zza zzr(byte[] bArr) throws zzgzk {
        return (zzbch$zzb$zza) zzgyv.zzbq(zzd, bArr);
    }

    public static zzbch$zzb$zza zzs(zzgxn zzgxnVar, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzb$zza) zzgyv.zzbr(zzd, zzgxnVar, zzgyfVar);
    }

    public static zzbch$zzb$zza zzt(zzgxt zzgxtVar, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzb$zza) zzgyv.zzbs(zzd, zzgxtVar, zzgyfVar);
    }

    public static zzbch$zzb$zza zzu(InputStream inputStream, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzb$zza) zzgyv.zzbu(zzd, inputStream, zzgyfVar);
    }

    public static zzbch$zzb$zza zzv(ByteBuffer byteBuffer, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzb$zza) zzgyv.zzbv(zzd, byteBuffer, zzgyfVar);
    }

    public static zzbch$zzb$zza zzw(byte[] bArr, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzb$zza) zzgyv.zzbx(zzd, bArr, zzgyfVar);
    }

    public static zzhao<zzbch$zzb$zza> zzx() {
        return zzd.zzbN();
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzb$zzb
    public zzbch$zzb$zzd zzk() {
        zzbch$zzb$zzd zzbch_zzb_zzdZzb = zzbch$zzb$zzd.zzb(this.zzg);
        return zzbch_zzb_zzdZzb == null ? zzbch$zzb$zzd.UNSPECIFIED : zzbch_zzb_zzdZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzb$zzb
    public zzbch$zzb$zze zzl() {
        zzbch$zzb$zze zzbch_zzb_zze = this.zzh;
        return zzbch_zzb_zze == null ? zzbch$zzb$zze.zzi() : zzbch_zzb_zze;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzb$zzb
    public zzbch$zzb$zzg zzm() {
        zzbch$zzb$zzg zzbch_zzb_zzg = this.zzi;
        return zzbch_zzb_zzg == null ? zzbch$zzb$zzg.zzf() : zzbch_zzb_zzg;
    }

    private zzbch$zzb$zza() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzJ(zzbch$zzb$zze zzbch_zzb_zze) {
        zzbch_zzb_zze.getClass();
        zzbch$zzb$zze zzbch_zzb_zze2 = this.zzh;
        if (zzbch_zzb_zze2 != null && zzbch_zzb_zze2 != zzbch$zzb$zze.zzi()) {
            zzbch$zzb$zze.zza zzaVarZzc = zzbch$zzb$zze.zzc(zzbch_zzb_zze2);
            zzaVarZzc.zzbj(zzbch_zzb_zze);
            zzbch_zzb_zze = (zzbch$zzb$zze) zzaVarZzc.zzbo();
        }
        this.zzh = zzbch_zzb_zze;
        this.zzf |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzK(zzbch$zzb$zzg zzbch_zzb_zzg) {
        zzbch_zzb_zzg.getClass();
        zzbch$zzb$zzg zzbch_zzb_zzg2 = this.zzi;
        if (zzbch_zzb_zzg2 != null && zzbch_zzb_zzg2 != zzbch$zzb$zzg.zzf()) {
            zzbch$zzb$zzg.zza zzaVarZzc = zzbch$zzb$zzg.zzc(zzbch_zzb_zzg2);
            zzaVarZzc.zzbj(zzbch_zzb_zzg);
            zzbch_zzb_zzg = (zzbch$zzb$zzg) zzaVarZzc.zzbo();
        }
        this.zzi = zzbch_zzb_zzg;
        this.zzf |= 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzL(zzbch$zzb$zzd zzbch_zzb_zzd) {
        this.zzg = zzbch_zzb_zzd.zza();
        this.zzf |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzM(zzbch$zzb$zze zzbch_zzb_zze) {
        zzbch_zzb_zze.getClass();
        this.zzh = zzbch_zzb_zze;
        this.zzf |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzN(zzbch$zzb$zzg zzbch_zzb_zzg) {
        zzbch_zzb_zzg.getClass();
        this.zzi = zzbch_zzb_zzg;
        this.zzf |= 4;
    }

    public final Object zzdd(zzgyu zzgyuVar, Object obj, Object obj2) {
        int iOrdinal = zzgyuVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    if (iOrdinal != 4) {
                        if (iOrdinal != 5) {
                            if (iOrdinal == 6) {
                                zzhao<zzbch$zzb$zza> zzgyqVar = zze;
                                if (zzgyqVar == null) {
                                    synchronized (zzbch$zzb$zza.class) {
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
                return new zzbch$zzb$zza();
            }
            return zzgyv.zzbQ(zzd, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"zzf", "zzg", zzbch$zzb$zzd.zze(), "zzh", "zzi"});
        }
        return (byte) 1;
    }
}
