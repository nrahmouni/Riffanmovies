package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzbch$zzk extends zzgyv<zzbch$zzk, zza> implements zzbch$zzl {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    public static final int zzd = 4;
    public static final int zze = 5;
    public static final int zzf = 6;
    private static final zzbch$zzk zzg;
    private static volatile zzhao<zzbch$zzk> zzh;
    private int zzi;
    private int zzj;
    private zzbch.zzap zzk;
    private zzbch.zzap zzl;
    private zzbch.zzap zzm;
    private zzgzh<zzbch.zzap> zzn = zzgyv.zzbK();
    private int zzo;

    /* JADX INFO: Access modifiers changed from: private */
    public void zzad() {
        this.zzi &= -2;
        this.zzj = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzae() {
        this.zzl = null;
        this.zzi &= -5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzaf() {
        this.zzk = null;
        this.zzi &= -3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzah() {
        this.zzm = null;
        this.zzi &= -9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzai() {
        this.zzi &= -17;
        this.zzo = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzao(int i) {
        this.zzi |= 1;
        this.zzj = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzat(int i) {
        this.zzi |= 16;
        this.zzo = i;
    }

    public static zzbch$zzk zzh() {
        return zzg;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzl
    public List<zzbch.zzap> zzG() {
        return this.zzn;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzl
    public boolean zzH() {
        return (this.zzi & 1) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzl
    public boolean zzI() {
        return (this.zzi & 4) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzl
    public boolean zzJ() {
        return (this.zzi & 2) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzl
    public boolean zzK() {
        return (this.zzi & 8) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzl
    public boolean zzL() {
        return (this.zzi & 16) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzl
    public int zza() {
        return this.zzj;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzl
    public int zzc() {
        return this.zzo;
    }

    public List<? extends zzbch.zzaq> zzw() {
        return this.zzn;
    }

    static {
        zzbch$zzk zzbch_zzk = new zzbch$zzk();
        zzg = zzbch_zzk;
        zzgyv.zzbZ(zzbch$zzk.class, zzbch_zzk);
    }

    private void zzaj() {
        zzgzh<zzbch.zzap> zzgzhVar = this.zzn;
        if (zzgzhVar.zzc()) {
            return;
        }
        this.zzn = zzgyv.zzbL(zzgzhVar);
    }

    public static zza zzd() {
        return (zza) zzg.zzaZ();
    }

    public static zza zzf(zzbch$zzk zzbch_zzk) {
        return (zza) zzg.zzba(zzbch_zzk);
    }

    public static zzbch$zzk zzi(InputStream inputStream) throws IOException {
        return (zzbch$zzk) zzgyv.zzbk(zzg, inputStream);
    }

    public static zzbch$zzk zzj(InputStream inputStream, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzk) zzgyv.zzbl(zzg, inputStream, zzgyfVar);
    }

    public static zzbch$zzk zzk(zzgxn zzgxnVar) throws zzgzk {
        return (zzbch$zzk) zzgyv.zzbm(zzg, zzgxnVar);
    }

    public static zzbch$zzk zzl(zzgxt zzgxtVar) throws IOException {
        return (zzbch$zzk) zzgyv.zzbn(zzg, zzgxtVar);
    }

    public static zzbch$zzk zzm(InputStream inputStream) throws IOException {
        return (zzbch$zzk) zzgyv.zzbo(zzg, inputStream);
    }

    public static zzbch$zzk zzn(ByteBuffer byteBuffer) throws zzgzk {
        return (zzbch$zzk) zzgyv.zzbp(zzg, byteBuffer);
    }

    public static zzbch$zzk zzo(byte[] bArr) throws zzgzk {
        return (zzbch$zzk) zzgyv.zzbq(zzg, bArr);
    }

    public static zzbch$zzk zzp(zzgxn zzgxnVar, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzk) zzgyv.zzbr(zzg, zzgxnVar, zzgyfVar);
    }

    public static zzbch$zzk zzq(zzgxt zzgxtVar, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzk) zzgyv.zzbs(zzg, zzgxtVar, zzgyfVar);
    }

    public static zzbch$zzk zzr(InputStream inputStream, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzk) zzgyv.zzbu(zzg, inputStream, zzgyfVar);
    }

    public static zzbch$zzk zzs(ByteBuffer byteBuffer, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzk) zzgyv.zzbv(zzg, byteBuffer, zzgyfVar);
    }

    public static zzbch$zzk zzt(byte[] bArr, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzk) zzgyv.zzbx(zzg, bArr, zzgyfVar);
    }

    public static zzhao<zzbch$zzk> zzv() {
        return zzg.zzbN();
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzl
    public zzbch.zzap zzC() {
        zzbch.zzap zzapVar = this.zzl;
        return zzapVar == null ? zzbch.zzap.zzi() : zzapVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzl
    public zzbch.zzap zzD() {
        zzbch.zzap zzapVar = this.zzk;
        return zzapVar == null ? zzbch.zzap.zzi() : zzapVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzl
    public zzbch.zzap zzE(int i) {
        return (zzbch.zzap) this.zzn.get(i);
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzl
    public zzbch.zzap zzF() {
        zzbch.zzap zzapVar = this.zzm;
        return zzapVar == null ? zzbch.zzap.zzi() : zzapVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzl
    public int zzb() {
        return this.zzn.size();
    }

    public zzbch.zzaq zzu(int i) {
        return (zzbch.zzaq) this.zzn.get(i);
    }

    private zzbch$zzk() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzaa(zzbch.zzap zzapVar) {
        zzapVar.getClass();
        zzaj();
        this.zzn.add(zzapVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzab(int i, zzbch.zzap zzapVar) {
        zzapVar.getClass();
        zzaj();
        this.zzn.add(i, zzapVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzac(Iterable<? extends zzbch.zzap> iterable) {
        zzaj();
        zzgww.zzaQ(iterable, this.zzn);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzag() {
        this.zzn = zzgyv.zzbK();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzak(zzbch.zzap zzapVar) {
        zzapVar.getClass();
        zzbch.zzap zzapVar2 = this.zzl;
        if (zzapVar2 != null && zzapVar2 != zzbch.zzap.zzi()) {
            zzbch.zzap.zza zzaVarZzd = zzbch.zzap.zzd(zzapVar2);
            zzaVarZzd.zzbj(zzapVar);
            zzapVar = (zzbch.zzap) zzaVarZzd.zzbo();
        }
        this.zzl = zzapVar;
        this.zzi |= 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzal(zzbch.zzap zzapVar) {
        zzapVar.getClass();
        zzbch.zzap zzapVar2 = this.zzk;
        if (zzapVar2 != null && zzapVar2 != zzbch.zzap.zzi()) {
            zzbch.zzap.zza zzaVarZzd = zzbch.zzap.zzd(zzapVar2);
            zzaVarZzd.zzbj(zzapVar);
            zzapVar = (zzbch.zzap) zzaVarZzd.zzbo();
        }
        this.zzk = zzapVar;
        this.zzi |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzam(zzbch.zzap zzapVar) {
        zzapVar.getClass();
        zzbch.zzap zzapVar2 = this.zzm;
        if (zzapVar2 != null && zzapVar2 != zzbch.zzap.zzi()) {
            zzbch.zzap.zza zzaVarZzd = zzbch.zzap.zzd(zzapVar2);
            zzaVarZzd.zzbj(zzapVar);
            zzapVar = (zzbch.zzap) zzaVarZzd.zzbo();
        }
        this.zzm = zzapVar;
        this.zzi |= 8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzan(int i) {
        zzaj();
        this.zzn.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzap(zzbch.zzap zzapVar) {
        zzapVar.getClass();
        this.zzl = zzapVar;
        this.zzi |= 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzaq(zzbch.zzap zzapVar) {
        zzapVar.getClass();
        this.zzk = zzapVar;
        this.zzi |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzar(int i, zzbch.zzap zzapVar) {
        zzapVar.getClass();
        zzaj();
        this.zzn.set(i, zzapVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzas(zzbch.zzap zzapVar) {
        zzapVar.getClass();
        this.zzm = zzapVar;
        this.zzi |= 8;
    }

    public final Object zzdd(zzgyu zzgyuVar, Object obj, Object obj2) {
        int iOrdinal = zzgyuVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    if (iOrdinal != 4) {
                        if (iOrdinal != 5) {
                            if (iOrdinal == 6) {
                                zzhao<zzbch$zzk> zzgyqVar = zzh;
                                if (zzgyqVar == null) {
                                    synchronized (zzbch$zzk.class) {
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
                return new zzbch$zzk();
            }
            return zzgyv.zzbQ(zzg, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001င\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဉ\u0003\u0005\u001b\u0006င\u0004", new Object[]{"zzi", "zzj", "zzk", "zzl", "zzm", "zzn", zzbch.zzap.class, "zzo"});
        }
        return (byte) 1;
    }
}
