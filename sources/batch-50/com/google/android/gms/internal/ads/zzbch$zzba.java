package com.google.android.gms.internal.ads;

import com.facebook.ads.AdError;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzbch$zzba extends zzgyv<zzbch$zzba, zza> implements zzbch$zzbb {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    public static final int zzd = 4;
    public static final int zze = 5;
    private static final zzbch$zzba zzf;
    private static volatile zzhao<zzbch$zzba> zzg;
    private int zzh;
    private int zzi = AdError.NETWORK_ERROR_CODE;
    private zzbch$zzaw zzj;
    private int zzk;
    private int zzl;
    private int zzm;

    /* JADX INFO: Access modifiers changed from: private */
    public void zzM() {
        this.zzj = null;
        this.zzh &= -3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzN() {
        this.zzh &= -2;
        this.zzi = AdError.NETWORK_ERROR_CODE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzO() {
        this.zzh &= -17;
        this.zzm = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzP() {
        this.zzh &= -5;
        this.zzk = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzQ() {
        this.zzh &= -9;
        this.zzl = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzU(int i) {
        this.zzh |= 16;
        this.zzm = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzV(int i) {
        this.zzh |= 4;
        this.zzk = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzW(int i) {
        this.zzh |= 8;
        this.zzl = i;
    }

    public static zzbch$zzba zzi() {
        return zzf;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzbb
    public int zza() {
        return this.zzm;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzbb
    public int zzb() {
        return this.zzk;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzbb
    public int zzc() {
        return this.zzl;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzbb
    public boolean zzr() {
        return (this.zzh & 2) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzbb
    public boolean zzs() {
        return (this.zzh & 1) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzbb
    public boolean zzt() {
        return (this.zzh & 16) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzbb
    public boolean zzu() {
        return (this.zzh & 4) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzbb
    public boolean zzv() {
        return (this.zzh & 8) != 0;
    }

    static {
        zzbch$zzba zzbch_zzba = new zzbch$zzba();
        zzf = zzbch_zzba;
        zzgyv.zzbZ(zzbch$zzba.class, zzbch_zzba);
    }

    public static zzhao<zzbch$zzba> zzA() {
        return zzf.zzbN();
    }

    public static zza zzf() {
        return (zza) zzf.zzaZ();
    }

    public static zza zzg(zzbch$zzba zzbch_zzba) {
        return (zza) zzf.zzba(zzbch_zzba);
    }

    public static zzbch$zzba zzj(InputStream inputStream) throws IOException {
        return (zzbch$zzba) zzgyv.zzbk(zzf, inputStream);
    }

    public static zzbch$zzba zzk(InputStream inputStream, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzba) zzgyv.zzbl(zzf, inputStream, zzgyfVar);
    }

    public static zzbch$zzba zzl(zzgxn zzgxnVar) throws zzgzk {
        return (zzbch$zzba) zzgyv.zzbm(zzf, zzgxnVar);
    }

    public static zzbch$zzba zzm(zzgxt zzgxtVar) throws IOException {
        return (zzbch$zzba) zzgyv.zzbn(zzf, zzgxtVar);
    }

    public static zzbch$zzba zzn(InputStream inputStream) throws IOException {
        return (zzbch$zzba) zzgyv.zzbo(zzf, inputStream);
    }

    public static zzbch$zzba zzo(ByteBuffer byteBuffer) throws zzgzk {
        return (zzbch$zzba) zzgyv.zzbp(zzf, byteBuffer);
    }

    public static zzbch$zzba zzp(byte[] bArr) throws zzgzk {
        return (zzbch$zzba) zzgyv.zzbq(zzf, bArr);
    }

    public static zzbch$zzba zzq(zzgxn zzgxnVar, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzba) zzgyv.zzbr(zzf, zzgxnVar, zzgyfVar);
    }

    public static zzbch$zzba zzw(zzgxt zzgxtVar, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzba) zzgyv.zzbs(zzf, zzgxtVar, zzgyfVar);
    }

    public static zzbch$zzba zzx(InputStream inputStream, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzba) zzgyv.zzbu(zzf, inputStream, zzgyfVar);
    }

    public static zzbch$zzba zzy(ByteBuffer byteBuffer, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzba) zzgyv.zzbv(zzf, byteBuffer, zzgyfVar);
    }

    public static zzbch$zzba zzz(byte[] bArr, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzba) zzgyv.zzbx(zzf, bArr, zzgyfVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzbb
    public zzbch.zzq zzd() {
        zzbch.zzq zzqVarZzb = zzbch.zzq.zzb(this.zzi);
        return zzqVarZzb == null ? zzbch.zzq.zzc : zzqVarZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzbb
    public zzbch$zzaw zze() {
        zzbch$zzaw zzbch_zzaw = this.zzj;
        return zzbch_zzaw == null ? zzbch$zzaw.zzg() : zzbch_zzaw;
    }

    private zzbch$zzba() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzR(zzbch$zzaw zzbch_zzaw) {
        zzbch_zzaw.getClass();
        zzbch$zzaw zzbch_zzaw2 = this.zzj;
        if (zzbch_zzaw2 != null && zzbch_zzaw2 != zzbch$zzaw.zzg()) {
            zzbch$zzaw.zza zzaVarZzb = zzbch$zzaw.zzb(zzbch_zzaw2);
            zzaVarZzb.zzbj(zzbch_zzaw);
            zzbch_zzaw = (zzbch$zzaw) zzaVarZzb.zzbs();
        }
        this.zzj = zzbch_zzaw;
        this.zzh |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzS(zzbch$zzaw zzbch_zzaw) {
        zzbch_zzaw.getClass();
        this.zzj = zzbch_zzaw;
        this.zzh |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzT(zzbch.zzq zzqVar) {
        this.zzi = zzqVar.zza();
        this.zzh |= 1;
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
                                zzhao<zzbch$zzba> zzgyqVar = zzg;
                                if (zzgyqVar == null) {
                                    synchronized (zzbch$zzba.class) {
                                        zzgyqVar = zzg;
                                        if (zzgyqVar == null) {
                                            zzgyqVar = new zzgyq<>(zzf);
                                            zzg = zzgyqVar;
                                        }
                                    }
                                }
                                return zzgyqVar;
                            }
                            throw null;
                        }
                        return zzf;
                    }
                    return new zza(null);
                }
                return new zzbch$zzba();
            }
            return zzgyv.zzbQ(zzf, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004", new Object[]{"zzh", "zzi", zzbch.zzq.zze(), "zzj", "zzk", "zzl", "zzm"});
        }
        return (byte) 1;
    }
}
