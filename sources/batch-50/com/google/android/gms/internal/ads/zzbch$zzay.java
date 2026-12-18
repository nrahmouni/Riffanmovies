package com.google.android.gms.internal.ads;

import com.facebook.ads.AdError;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzbch$zzay extends zzgyv<zzbch$zzay, zza> implements zzbch$zzaz {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    public static final int zzd = 4;
    private static final zzbch$zzay zze;
    private static volatile zzhao<zzbch$zzay> zzf;
    private int zzg;
    private zzbch$zzar zzh;
    private int zzi = AdError.NETWORK_ERROR_CODE;
    private zzbch$zzaw zzj;
    private zzbch$zzap zzk;

    /* JADX INFO: Access modifiers changed from: private */
    public void zzL() {
        this.zzj = null;
        this.zzg &= -5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzM() {
        this.zzk = null;
        this.zzg &= -9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzN() {
        this.zzg &= -3;
        this.zzi = AdError.NETWORK_ERROR_CODE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzO() {
        this.zzh = null;
        this.zzg &= -2;
    }

    public static zzbch$zzay zzi() {
        return zze;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzaz
    public boolean zzs() {
        return (this.zzg & 4) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzaz
    public boolean zzt() {
        return (this.zzg & 8) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzaz
    public boolean zzu() {
        return (this.zzg & 2) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzaz
    public boolean zzv() {
        return (this.zzg & 1) != 0;
    }

    static {
        zzbch$zzay zzbch_zzay = new zzbch$zzay();
        zze = zzbch_zzay;
        zzgyv.zzbZ(zzbch$zzay.class, zzbch_zzay);
    }

    public static zza zzf() {
        return (zza) zze.zzaZ();
    }

    public static zza zzg(zzbch$zzay zzbch_zzay) {
        return (zza) zze.zzba(zzbch_zzay);
    }

    public static zzbch$zzay zzj(InputStream inputStream) throws IOException {
        return (zzbch$zzay) zzgyv.zzbk(zze, inputStream);
    }

    public static zzbch$zzay zzk(InputStream inputStream, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzay) zzgyv.zzbl(zze, inputStream, zzgyfVar);
    }

    public static zzbch$zzay zzl(zzgxn zzgxnVar) throws zzgzk {
        return (zzbch$zzay) zzgyv.zzbm(zze, zzgxnVar);
    }

    public static zzbch$zzay zzm(zzgxt zzgxtVar) throws IOException {
        return (zzbch$zzay) zzgyv.zzbn(zze, zzgxtVar);
    }

    public static zzbch$zzay zzn(InputStream inputStream) throws IOException {
        return (zzbch$zzay) zzgyv.zzbo(zze, inputStream);
    }

    public static zzbch$zzay zzo(ByteBuffer byteBuffer) throws zzgzk {
        return (zzbch$zzay) zzgyv.zzbp(zze, byteBuffer);
    }

    public static zzbch$zzay zzp(byte[] bArr) throws zzgzk {
        return (zzbch$zzay) zzgyv.zzbq(zze, bArr);
    }

    public static zzbch$zzay zzq(zzgxn zzgxnVar, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzay) zzgyv.zzbr(zze, zzgxnVar, zzgyfVar);
    }

    public static zzbch$zzay zzr(zzgxt zzgxtVar, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzay) zzgyv.zzbs(zze, zzgxtVar, zzgyfVar);
    }

    public static zzbch$zzay zzw(InputStream inputStream, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzay) zzgyv.zzbu(zze, inputStream, zzgyfVar);
    }

    public static zzbch$zzay zzx(ByteBuffer byteBuffer, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzay) zzgyv.zzbv(zze, byteBuffer, zzgyfVar);
    }

    public static zzbch$zzay zzy(byte[] bArr, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzay) zzgyv.zzbx(zze, bArr, zzgyfVar);
    }

    public static zzhao<zzbch$zzay> zzz() {
        return zze.zzbN();
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzaz
    public zzbch.zzq zza() {
        zzbch.zzq zzqVarZzb = zzbch.zzq.zzb(this.zzi);
        return zzqVarZzb == null ? zzbch.zzq.zzc : zzqVarZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzaz
    public zzbch$zzap zzb() {
        zzbch$zzap zzbch_zzap = this.zzk;
        return zzbch_zzap == null ? zzbch$zzap.zzi() : zzbch_zzap;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzaz
    public zzbch$zzar zzc() {
        zzbch$zzar zzbch_zzar = this.zzh;
        return zzbch_zzar == null ? zzbch$zzar.zzh() : zzbch_zzar;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzaz
    public zzbch$zzaw zzd() {
        zzbch$zzaw zzbch_zzaw = this.zzj;
        return zzbch_zzaw == null ? zzbch$zzaw.zzg() : zzbch_zzaw;
    }

    private zzbch$zzay() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzP(zzbch$zzaw zzbch_zzaw) {
        zzbch_zzaw.getClass();
        zzbch$zzaw zzbch_zzaw2 = this.zzj;
        if (zzbch_zzaw2 != null && zzbch_zzaw2 != zzbch$zzaw.zzg()) {
            zzbch$zzaw.zza zzaVarZzb = zzbch$zzaw.zzb(zzbch_zzaw2);
            zzaVarZzb.zzbj(zzbch_zzaw);
            zzbch_zzaw = (zzbch$zzaw) zzaVarZzb.zzbs();
        }
        this.zzj = zzbch_zzaw;
        this.zzg |= 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzQ(zzbch$zzap zzbch_zzap) {
        zzbch_zzap.getClass();
        zzbch$zzap zzbch_zzap2 = this.zzk;
        if (zzbch_zzap2 != null && zzbch_zzap2 != zzbch$zzap.zzi()) {
            zzbch$zzap.zza zzaVarZzd = zzbch$zzap.zzd(zzbch_zzap2);
            zzaVarZzd.zzbj(zzbch_zzap);
            zzbch_zzap = (zzbch$zzap) zzaVarZzd.zzbs();
        }
        this.zzk = zzbch_zzap;
        this.zzg |= 8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzR(zzbch$zzar zzbch_zzar) {
        zzbch_zzar.getClass();
        zzbch$zzar zzbch_zzar2 = this.zzh;
        if (zzbch_zzar2 != null && zzbch_zzar2 != zzbch$zzar.zzh()) {
            zzbch$zzar.zza zzaVarZzf = zzbch$zzar.zzf(zzbch_zzar2);
            zzaVarZzf.zzbj(zzbch_zzar);
            zzbch_zzar = (zzbch$zzar) zzaVarZzf.zzbs();
        }
        this.zzh = zzbch_zzar;
        this.zzg |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzS(zzbch$zzaw zzbch_zzaw) {
        zzbch_zzaw.getClass();
        this.zzj = zzbch_zzaw;
        this.zzg |= 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzT(zzbch$zzap zzbch_zzap) {
        zzbch_zzap.getClass();
        this.zzk = zzbch_zzap;
        this.zzg |= 8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzU(zzbch.zzq zzqVar) {
        this.zzi = zzqVar.zza();
        this.zzg |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzV(zzbch$zzar zzbch_zzar) {
        zzbch_zzar.getClass();
        this.zzh = zzbch_zzar;
        this.zzg |= 1;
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
                                zzhao<zzbch$zzay> zzgyqVar = zzf;
                                if (zzgyqVar == null) {
                                    synchronized (zzbch$zzay.class) {
                                        zzgyqVar = zzf;
                                        if (zzgyqVar == null) {
                                            zzgyqVar = new zzgyq<>(zze);
                                            zzf = zzgyqVar;
                                        }
                                    }
                                }
                                return zzgyqVar;
                            }
                            throw null;
                        }
                        return zze;
                    }
                    return new zza(null);
                }
                return new zzbch$zzay();
            }
            return zzgyv.zzbQ(zze, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002᠌\u0001\u0003ဉ\u0002\u0004ဉ\u0003", new Object[]{"zzg", "zzh", "zzi", zzbch.zzq.zze(), "zzj", "zzk"});
        }
        return (byte) 1;
    }
}
