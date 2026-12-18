package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzbch$zzz extends zzgyv<zzbch$zzz, zza> implements zzbch.zzaa {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    public static final int zzd = 4;
    private static final zzbch$zzz zze;
    private static volatile zzhao<zzbch$zzz> zzf;
    private int zzg;
    private zzbch$zzv zzh;
    private zzgzh<zzbch.zzan> zzi = zzgyv.zzbK();
    private int zzj;
    private zzbch.zzap zzk;

    /* JADX INFO: Access modifiers changed from: private */
    public void zzU() {
        this.zzh = null;
        this.zzg &= -2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzV() {
        this.zzk = null;
        this.zzg &= -5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzW() {
        this.zzg &= -3;
        this.zzj = 0;
    }

    public static zzbch$zzz zzh() {
        return zze;
    }

    public boolean zzA() {
        return (this.zzg & 4) != 0;
    }

    public boolean zzB() {
        return (this.zzg & 2) != 0;
    }

    public List<? extends zzbch.zzao> zzC() {
        return this.zzi;
    }

    public List<zzbch.zzan> zzy() {
        return this.zzi;
    }

    public boolean zzz() {
        return (this.zzg & 1) != 0;
    }

    static {
        zzbch$zzz zzbch_zzz = new zzbch$zzz();
        zze = zzbch_zzz;
        zzgyv.zzbZ(zzbch$zzz.class, zzbch_zzz);
    }

    private void zzY() {
        zzgzh<zzbch.zzan> zzgzhVar = this.zzi;
        if (zzgzhVar.zzc()) {
            return;
        }
        this.zzi = zzgyv.zzbL(zzgzhVar);
    }

    public static zza zzd() {
        return (zza) zze.zzaZ();
    }

    public static zza zzf(zzbch$zzz zzbch_zzz) {
        return (zza) zze.zzba(zzbch_zzz);
    }

    public static zzbch$zzz zzi(InputStream inputStream) throws IOException {
        return (zzbch$zzz) zzgyv.zzbk(zze, inputStream);
    }

    public static zzbch$zzz zzj(InputStream inputStream, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzz) zzgyv.zzbl(zze, inputStream, zzgyfVar);
    }

    public static zzbch$zzz zzk(zzgxn zzgxnVar) throws zzgzk {
        return (zzbch$zzz) zzgyv.zzbm(zze, zzgxnVar);
    }

    public static zzbch$zzz zzl(zzgxt zzgxtVar) throws IOException {
        return (zzbch$zzz) zzgyv.zzbn(zze, zzgxtVar);
    }

    public static zzbch$zzz zzm(InputStream inputStream) throws IOException {
        return (zzbch$zzz) zzgyv.zzbo(zze, inputStream);
    }

    public static zzbch$zzz zzn(ByteBuffer byteBuffer) throws zzgzk {
        return (zzbch$zzz) zzgyv.zzbp(zze, byteBuffer);
    }

    public static zzbch$zzz zzo(byte[] bArr) throws zzgzk {
        return (zzbch$zzz) zzgyv.zzbq(zze, bArr);
    }

    public static zzbch$zzz zzp(zzgxn zzgxnVar, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzz) zzgyv.zzbr(zze, zzgxnVar, zzgyfVar);
    }

    public static zzbch$zzz zzq(zzgxt zzgxtVar, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzz) zzgyv.zzbs(zze, zzgxtVar, zzgyfVar);
    }

    public static zzbch$zzz zzr(InputStream inputStream, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzz) zzgyv.zzbu(zze, inputStream, zzgyfVar);
    }

    public static zzbch$zzz zzs(ByteBuffer byteBuffer, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzz) zzgyv.zzbv(zze, byteBuffer, zzgyfVar);
    }

    public static zzbch$zzz zzt(byte[] bArr, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzz) zzgyv.zzbx(zze, bArr, zzgyfVar);
    }

    public static zzhao<zzbch$zzz> zzv() {
        return zze.zzbN();
    }

    public int zza() {
        return this.zzi.size();
    }

    public zzbch.zzq zzb() {
        zzbch.zzq zzqVarZzb = zzbch.zzq.zzb(this.zzj);
        return zzqVarZzb == null ? zzbch.zzq.zza : zzqVarZzb;
    }

    public zzbch$zzv zzc() {
        zzbch$zzv zzbch_zzv = this.zzh;
        return zzbch_zzv == null ? zzbch$zzv.zzh() : zzbch_zzv;
    }

    public zzbch.zzao zzu(int i) {
        return (zzbch.zzao) this.zzi.get(i);
    }

    public zzbch.zzan zzw(int i) {
        return (zzbch.zzan) this.zzi.get(i);
    }

    public zzbch.zzap zzx() {
        zzbch.zzap zzapVar = this.zzk;
        return zzapVar == null ? zzbch.zzap.zzi() : zzapVar;
    }

    private zzbch$zzz() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzR(Iterable<? extends zzbch.zzan> iterable) {
        zzY();
        zzgww.zzaQ(iterable, this.zzi);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzS(zzbch.zzan zzanVar) {
        zzanVar.getClass();
        zzY();
        this.zzi.add(zzanVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzT(int i, zzbch.zzan zzanVar) {
        zzanVar.getClass();
        zzY();
        this.zzi.add(i, zzanVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzX() {
        this.zzi = zzgyv.zzbK();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzZ(zzbch$zzv zzbch_zzv) {
        zzbch_zzv.getClass();
        zzbch$zzv zzbch_zzv2 = this.zzh;
        if (zzbch_zzv2 != null && zzbch_zzv2 != zzbch$zzv.zzh()) {
            zzbch$zzv.zza zzaVarZzf = zzbch$zzv.zzf(zzbch_zzv2);
            zzaVarZzf.zzbj(zzbch_zzv);
            zzbch_zzv = (zzbch$zzv) zzaVarZzf.zzbo();
        }
        this.zzh = zzbch_zzv;
        this.zzg |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzaa(zzbch.zzap zzapVar) {
        zzapVar.getClass();
        zzbch.zzap zzapVar2 = this.zzk;
        if (zzapVar2 != null && zzapVar2 != zzbch.zzap.zzi()) {
            zzbch.zzap.zza zzaVarZzd = zzbch.zzap.zzd(zzapVar2);
            zzaVarZzd.zzbj(zzapVar);
            zzapVar = (zzbch.zzap) zzaVarZzd.zzbo();
        }
        this.zzk = zzapVar;
        this.zzg |= 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzab(int i) {
        zzY();
        this.zzi.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzac(zzbch$zzv zzbch_zzv) {
        zzbch_zzv.getClass();
        this.zzh = zzbch_zzv;
        this.zzg |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzad(zzbch.zzap zzapVar) {
        zzapVar.getClass();
        this.zzk = zzapVar;
        this.zzg |= 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzae(zzbch.zzq zzqVar) {
        this.zzj = zzqVar.zza();
        this.zzg |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzaf(int i, zzbch.zzan zzanVar) {
        zzanVar.getClass();
        zzY();
        this.zzi.set(i, zzanVar);
    }

    public final Object zzdd(zzgyu zzgyuVar, Object obj, Object obj2) {
        int iOrdinal = zzgyuVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    if (iOrdinal != 4) {
                        if (iOrdinal != 5) {
                            if (iOrdinal == 6) {
                                zzhao<zzbch$zzz> zzgyqVar = zzf;
                                if (zzgyqVar == null) {
                                    synchronized (zzbch$zzz.class) {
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
                return new zzbch$zzz();
            }
            return zzgyv.zzbQ(zze, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001ဉ\u0000\u0002\u001b\u0003᠌\u0001\u0004ဉ\u0002", new Object[]{"zzg", "zzh", "zzi", zzbch.zzan.class, "zzj", zzbch.zzq.zze(), "zzk"});
        }
        return (byte) 1;
    }
}
