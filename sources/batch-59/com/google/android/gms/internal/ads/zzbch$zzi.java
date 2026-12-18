package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzbch$zzi extends zzgyv<zzbch$zzi, zza> implements zzbch$zzj {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    public static final int zzd = 4;
    public static final int zze = 5;
    private static final zzbch$zzi zzf;
    private static volatile zzhao<zzbch$zzi> zzg;
    private int zzh;
    private String zzi = "";
    private zzgzh<zzbch$zzd> zzj = zzgyv.zzbK();
    private int zzk = 1000;
    private int zzl = 1000;
    private int zzm = 1000;

    /* JADX INFO: Access modifiers changed from: private */
    public void zzY() {
        this.zzh &= -9;
        this.zzm = 1000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzaa() {
        this.zzh &= -5;
        this.zzl = 1000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzab() {
        this.zzh &= -3;
        this.zzk = 1000;
    }

    public static zzbch$zzi zzh() {
        return zzf;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzj
    public boolean zzA() {
        return (this.zzh & 8) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzj
    public boolean zzB() {
        return (this.zzh & 1) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzj
    public boolean zzC() {
        return (this.zzh & 4) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzj
    public boolean zzD() {
        return (this.zzh & 2) != 0;
    }

    public List<? extends zzbch$zze> zzF() {
        return this.zzj;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzj
    public String zzy() {
        return this.zzi;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzj
    public List<zzbch$zzd> zzz() {
        return this.zzj;
    }

    static {
        zzbch$zzi zzbch_zzi = new zzbch$zzi();
        zzf = zzbch_zzi;
        zzgyv.zzbZ(zzbch$zzi.class, zzbch_zzi);
    }

    public static zzhao<zzbch$zzi> zzE() {
        return zzf.zzbN();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzZ() {
        this.zzh &= -2;
        this.zzi = zzh().zzy();
    }

    private void zzad() {
        zzgzh<zzbch$zzd> zzgzhVar = this.zzj;
        if (zzgzhVar.zzc()) {
            return;
        }
        this.zzj = zzgyv.zzbL(zzgzhVar);
    }

    public static zza zzd() {
        return (zza) zzf.zzaZ();
    }

    public static zza zzf(zzbch$zzi zzbch_zzi) {
        return (zza) zzf.zzba(zzbch_zzi);
    }

    public static zzbch$zzi zzi(InputStream inputStream) throws IOException {
        return (zzbch$zzi) zzgyv.zzbk(zzf, inputStream);
    }

    public static zzbch$zzi zzj(InputStream inputStream, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzi) zzgyv.zzbl(zzf, inputStream, zzgyfVar);
    }

    public static zzbch$zzi zzk(zzgxn zzgxnVar) throws zzgzk {
        return (zzbch$zzi) zzgyv.zzbm(zzf, zzgxnVar);
    }

    public static zzbch$zzi zzl(zzgxt zzgxtVar) throws IOException {
        return (zzbch$zzi) zzgyv.zzbn(zzf, zzgxtVar);
    }

    public static zzbch$zzi zzm(InputStream inputStream) throws IOException {
        return (zzbch$zzi) zzgyv.zzbo(zzf, inputStream);
    }

    public static zzbch$zzi zzn(ByteBuffer byteBuffer) throws zzgzk {
        return (zzbch$zzi) zzgyv.zzbp(zzf, byteBuffer);
    }

    public static zzbch$zzi zzo(byte[] bArr) throws zzgzk {
        return (zzbch$zzi) zzgyv.zzbq(zzf, bArr);
    }

    public static zzbch$zzi zzp(zzgxn zzgxnVar, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzi) zzgyv.zzbr(zzf, zzgxnVar, zzgyfVar);
    }

    public static zzbch$zzi zzq(zzgxt zzgxtVar, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzi) zzgyv.zzbs(zzf, zzgxtVar, zzgyfVar);
    }

    public static zzbch$zzi zzr(InputStream inputStream, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzi) zzgyv.zzbu(zzf, inputStream, zzgyfVar);
    }

    public static zzbch$zzi zzs(ByteBuffer byteBuffer, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzi) zzgyv.zzbv(zzf, byteBuffer, zzgyfVar);
    }

    public static zzbch$zzi zzt(byte[] bArr, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzi) zzgyv.zzbx(zzf, bArr, zzgyfVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzj
    public int zza() {
        return this.zzj.size();
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzj
    public zzbch$zzd zzb(int i) {
        return (zzbch$zzd) this.zzj.get(i);
    }

    public zzbch$zze zzc(int i) {
        return (zzbch$zze) this.zzj.get(i);
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzj
    public zzbch.zzq zzu() {
        zzbch.zzq zzqVarZzb = zzbch.zzq.zzb(this.zzm);
        return zzqVarZzb == null ? zzbch.zzq.zzc : zzqVarZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzj
    public zzbch.zzq zzv() {
        zzbch.zzq zzqVarZzb = zzbch.zzq.zzb(this.zzl);
        return zzqVarZzb == null ? zzbch.zzq.zzc : zzqVarZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzj
    public zzbch.zzq zzw() {
        zzbch.zzq zzqVarZzb = zzbch.zzq.zzb(this.zzk);
        return zzqVarZzb == null ? zzbch.zzq.zzc : zzqVarZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzj
    public zzgxn zzx() {
        return zzgxn.zzw(this.zzi);
    }

    private zzbch$zzi() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzV(Iterable<? extends zzbch$zzd> iterable) {
        zzad();
        zzgww.zzaQ(iterable, this.zzj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzW(zzbch$zzd zzbch_zzd) {
        zzbch_zzd.getClass();
        zzad();
        this.zzj.add(zzbch_zzd);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzX(int i, zzbch$zzd zzbch_zzd) {
        zzbch_zzd.getClass();
        zzad();
        this.zzj.add(i, zzbch_zzd);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzac() {
        this.zzj = zzgyv.zzbK();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzae(int i) {
        zzad();
        this.zzj.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzaf(zzbch.zzq zzqVar) {
        this.zzm = zzqVar.zza();
        this.zzh |= 8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzag(String str) {
        str.getClass();
        this.zzh |= 1;
        this.zzi = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzah(zzgxn zzgxnVar) {
        this.zzi = zzgxnVar.zzx();
        this.zzh |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzai(zzbch.zzq zzqVar) {
        this.zzl = zzqVar.zza();
        this.zzh |= 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzaj(zzbch.zzq zzqVar) {
        this.zzk = zzqVar.zza();
        this.zzh |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzak(int i, zzbch$zzd zzbch_zzd) {
        zzbch_zzd.getClass();
        zzad();
        this.zzj.set(i, zzbch_zzd);
    }

    public final Object zzdd(zzgyu zzgyuVar, Object obj, Object obj2) {
        int iOrdinal = zzgyuVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    if (iOrdinal != 4) {
                        if (iOrdinal != 5) {
                            if (iOrdinal == 6) {
                                zzhao<zzbch$zzi> zzgyqVar = zzg;
                                if (zzgyqVar == null) {
                                    synchronized (zzbch$zzi.class) {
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
                return new zzbch$zzi();
            }
            return zzgyv.zzbQ(zzf, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b\u0003᠌\u0001\u0004᠌\u0002\u0005᠌\u0003", new Object[]{"zzh", "zzi", "zzj", zzbch$zzd.class, "zzk", zzbch.zzq.zze(), "zzl", zzbch.zzq.zze(), "zzm", zzbch.zzq.zze()});
        }
        return (byte) 1;
    }
}
