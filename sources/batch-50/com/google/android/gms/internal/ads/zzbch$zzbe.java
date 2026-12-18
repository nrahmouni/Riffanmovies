package com.google.android.gms.internal.ads;

import com.facebook.ads.AdError;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzbch$zzbe extends zzgyv<zzbch$zzbe, zza> implements zzbch$zzbf {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    public static final int zzd = 4;
    public static final int zze = 5;
    public static final int zzf = 6;
    private static final zzbch$zzbe zzg;
    private static volatile zzhao<zzbch$zzbe> zzh;
    private int zzi;
    private int zzj = AdError.NETWORK_ERROR_CODE;
    private zzbch$zzaw zzk;
    private int zzl;
    private int zzm;
    private int zzn;
    private long zzo;

    /* JADX INFO: Access modifiers changed from: private */
    public void zzQ() {
        this.zzi &= -33;
        this.zzo = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzR() {
        this.zzk = null;
        this.zzi &= -3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzS() {
        this.zzi &= -2;
        this.zzj = AdError.NETWORK_ERROR_CODE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzT() {
        this.zzi &= -17;
        this.zzn = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzU() {
        this.zzi &= -5;
        this.zzl = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzV() {
        this.zzi &= -9;
        this.zzm = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzX(long j) {
        this.zzi |= 32;
        this.zzo = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzaa(int i) {
        this.zzi |= 16;
        this.zzn = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzab(int i) {
        this.zzi |= 4;
        this.zzl = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzac(int i) {
        this.zzi |= 8;
        this.zzm = i;
    }

    public static zzbch$zzbe zzj() {
        return zzg;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzbf
    public int zza() {
        return this.zzn;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzbf
    public int zzb() {
        return this.zzl;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzbf
    public int zzc() {
        return this.zzm;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzbf
    public long zzd() {
        return this.zzo;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzbf
    public boolean zzu() {
        return (this.zzi & 32) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzbf
    public boolean zzv() {
        return (this.zzi & 2) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzbf
    public boolean zzw() {
        return (this.zzi & 1) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzbf
    public boolean zzx() {
        return (this.zzi & 16) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzbf
    public boolean zzy() {
        return (this.zzi & 4) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzbf
    public boolean zzz() {
        return (this.zzi & 8) != 0;
    }

    static {
        zzbch$zzbe zzbch_zzbe = new zzbch$zzbe();
        zzg = zzbch_zzbe;
        zzgyv.zzbZ(zzbch$zzbe.class, zzbch_zzbe);
    }

    public static zzbch$zzbe zzA(ByteBuffer byteBuffer, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzbe) zzgyv.zzbv(zzg, byteBuffer, zzgyfVar);
    }

    public static zzbch$zzbe zzB(byte[] bArr, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzbe) zzgyv.zzbx(zzg, bArr, zzgyfVar);
    }

    public static zzhao<zzbch$zzbe> zzC() {
        return zzg.zzbN();
    }

    public static zza zzg() {
        return (zza) zzg.zzaZ();
    }

    public static zza zzh(zzbch$zzbe zzbch_zzbe) {
        return (zza) zzg.zzba(zzbch_zzbe);
    }

    public static zzbch$zzbe zzk(InputStream inputStream) throws IOException {
        return (zzbch$zzbe) zzgyv.zzbk(zzg, inputStream);
    }

    public static zzbch$zzbe zzl(InputStream inputStream, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzbe) zzgyv.zzbl(zzg, inputStream, zzgyfVar);
    }

    public static zzbch$zzbe zzm(zzgxn zzgxnVar) throws zzgzk {
        return (zzbch$zzbe) zzgyv.zzbm(zzg, zzgxnVar);
    }

    public static zzbch$zzbe zzn(zzgxt zzgxtVar) throws IOException {
        return (zzbch$zzbe) zzgyv.zzbn(zzg, zzgxtVar);
    }

    public static zzbch$zzbe zzo(InputStream inputStream) throws IOException {
        return (zzbch$zzbe) zzgyv.zzbo(zzg, inputStream);
    }

    public static zzbch$zzbe zzp(ByteBuffer byteBuffer) throws zzgzk {
        return (zzbch$zzbe) zzgyv.zzbp(zzg, byteBuffer);
    }

    public static zzbch$zzbe zzq(byte[] bArr) throws zzgzk {
        return (zzbch$zzbe) zzgyv.zzbq(zzg, bArr);
    }

    public static zzbch$zzbe zzr(zzgxn zzgxnVar, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzbe) zzgyv.zzbr(zzg, zzgxnVar, zzgyfVar);
    }

    public static zzbch$zzbe zzs(zzgxt zzgxtVar, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzbe) zzgyv.zzbs(zzg, zzgxtVar, zzgyfVar);
    }

    public static zzbch$zzbe zzt(InputStream inputStream, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzbe) zzgyv.zzbu(zzg, inputStream, zzgyfVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzbf
    public zzbch.zzq zze() {
        zzbch.zzq zzqVarZzb = zzbch.zzq.zzb(this.zzj);
        return zzqVarZzb == null ? zzbch.zzq.zzc : zzqVarZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzbf
    public zzbch$zzaw zzf() {
        zzbch$zzaw zzbch_zzaw = this.zzk;
        return zzbch_zzaw == null ? zzbch$zzaw.zzg() : zzbch_zzaw;
    }

    private zzbch$zzbe() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzW(zzbch$zzaw zzbch_zzaw) {
        zzbch_zzaw.getClass();
        zzbch$zzaw zzbch_zzaw2 = this.zzk;
        if (zzbch_zzaw2 != null && zzbch_zzaw2 != zzbch$zzaw.zzg()) {
            zzbch$zzaw.zza zzaVarZzb = zzbch$zzaw.zzb(zzbch_zzaw2);
            zzaVarZzb.zzbj(zzbch_zzaw);
            zzbch_zzaw = (zzbch$zzaw) zzaVarZzb.zzbs();
        }
        this.zzk = zzbch_zzaw;
        this.zzi |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzY(zzbch$zzaw zzbch_zzaw) {
        zzbch_zzaw.getClass();
        this.zzk = zzbch_zzaw;
        this.zzi |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzZ(zzbch.zzq zzqVar) {
        this.zzj = zzqVar.zza();
        this.zzi |= 1;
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
                                zzhao<zzbch$zzbe> zzgyqVar = zzh;
                                if (zzgyqVar == null) {
                                    synchronized (zzbch$zzbe.class) {
                                        zzgyqVar = zzh;
                                        if (zzgyqVar == null) {
                                            zzgyqVar = new zzgyq<>(zzg);
                                            zzh = zzgyqVar;
                                        }
                                    }
                                }
                                return zzgyqVar;
                            }
                            throw null;
                        }
                        return zzg;
                    }
                    return new zza(null);
                }
                return new zzbch$zzbe();
            }
            return zzgyv.zzbQ(zzg, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004\u0006ဃ\u0005", new Object[]{"zzi", "zzj", zzbch.zzq.zze(), "zzk", "zzl", "zzm", "zzn", "zzo"});
        }
        return (byte) 1;
    }
}
