package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzbch$zzt extends zzgyv<zzbch$zzt, zza> implements zzbch$zzu {
    public static final int zza = 9;
    public static final int zzb = 10;
    public static final int zzc = 11;
    public static final int zzd = 12;
    public static final int zze = 13;
    public static final int zzf = 14;
    public static final int zzg = 15;
    public static final int zzh = 16;
    public static final int zzi = 17;
    public static final int zzj = 18;
    public static final int zzk = 19;
    public static final int zzl = 20;
    public static final int zzm = 21;
    private static final zzbch$zzt zzn;
    private static volatile zzhao<zzbch$zzt> zzo;
    private zzbch$zzm zzA;
    private zzbch$zzo zzB;
    private zzbch.zzab zzC;
    private zzbch$zza zzD;
    private zzbch.zzaf zzE;
    private zzbch.zzbl zzF;
    private zzbch$zzb zzG;
    private int zzp;
    private int zzu;
    private int zzw;
    private zzbch.zzar zzy;
    private String zzv = "";
    private int zzx = 1000;
    private zzgzg zzz = zzgyv.zzbI();

    /* JADX INFO: Access modifiers changed from: private */
    public void zzaG() {
        this.zzD = null;
        this.zzp &= -257;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzaH() {
        this.zzG = null;
        this.zzp &= -2049;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzaI() {
        this.zzA = null;
        this.zzp &= -33;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzaJ() {
        this.zzB = null;
        this.zzp &= -65;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcE(int i) {
        this.zzp |= 1;
        this.zzu = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcI(int i) {
        this.zzp |= 4;
        this.zzw = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcg() {
        this.zzp &= -9;
        this.zzx = 1000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzch() {
        this.zzp &= -2;
        this.zzu = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzci() {
        this.zzC = null;
        this.zzp &= -129;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcj() {
        this.zzE = null;
        this.zzp &= -513;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzck() {
        this.zzy = null;
        this.zzp &= -17;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcl() {
        this.zzp &= -5;
        this.zzw = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcm() {
        this.zzF = null;
        this.zzp &= -1025;
    }

    public static zzbch$zzt zzm() {
        return zzn;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzu
    public String zzah() {
        return this.zzv;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzu
    public List<Long> zzai() {
        return this.zzz;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzu
    public boolean zzaj() {
        return (this.zzp & 256) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzu
    public boolean zzak() {
        return (this.zzp & 2048) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzu
    public boolean zzal() {
        return (this.zzp & 32) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzu
    public boolean zzam() {
        return (this.zzp & 64) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzu
    public boolean zzan() {
        return (this.zzp & 2) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzu
    public boolean zzao() {
        return (this.zzp & 8) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzu
    public boolean zzap() {
        return (this.zzp & 1) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzu
    public boolean zzaq() {
        return (this.zzp & 128) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzu
    public boolean zzar() {
        return (this.zzp & 512) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzu
    public boolean zzas() {
        return (this.zzp & 16) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzu
    public boolean zzat() {
        return (this.zzp & 4) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzu
    public boolean zzau() {
        return (this.zzp & 1024) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzu
    public int zzb() {
        return this.zzu;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzu
    public int zzc() {
        return this.zzw;
    }

    static {
        zzbch$zzt zzbch_zzt = new zzbch$zzt();
        zzn = zzbch_zzt;
        zzgyv.zzbZ(zzbch$zzt.class, zzbch_zzt);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzaK() {
        this.zzp &= -3;
        this.zzv = zzm().zzah();
    }

    private void zzcn() {
        zzgzg zzgzgVar = this.zzz;
        if (zzgzgVar.zzc()) {
            return;
        }
        this.zzz = zzgyv.zzbJ(zzgzgVar);
    }

    public static zza zzj() {
        return (zza) zzn.zzaZ();
    }

    public static zza zzk(zzbch$zzt zzbch_zzt) {
        return (zza) zzn.zzba(zzbch_zzt);
    }

    public static zzbch$zzt zzn(InputStream inputStream) throws IOException {
        return (zzbch$zzt) zzgyv.zzbk(zzn, inputStream);
    }

    public static zzbch$zzt zzo(InputStream inputStream, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzt) zzgyv.zzbl(zzn, inputStream, zzgyfVar);
    }

    public static zzbch$zzt zzp(zzgxn zzgxnVar) throws zzgzk {
        return (zzbch$zzt) zzgyv.zzbm(zzn, zzgxnVar);
    }

    public static zzbch$zzt zzq(zzgxt zzgxtVar) throws IOException {
        return (zzbch$zzt) zzgyv.zzbn(zzn, zzgxtVar);
    }

    public static zzbch$zzt zzr(InputStream inputStream) throws IOException {
        return (zzbch$zzt) zzgyv.zzbo(zzn, inputStream);
    }

    public static zzbch$zzt zzs(ByteBuffer byteBuffer) throws zzgzk {
        return (zzbch$zzt) zzgyv.zzbp(zzn, byteBuffer);
    }

    public static zzbch$zzt zzt(byte[] bArr) throws zzgzk {
        return (zzbch$zzt) zzgyv.zzbq(zzn, bArr);
    }

    public static zzbch$zzt zzu(zzgxn zzgxnVar, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzt) zzgyv.zzbr(zzn, zzgxnVar, zzgyfVar);
    }

    public static zzbch$zzt zzv(zzgxt zzgxtVar, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzt) zzgyv.zzbs(zzn, zzgxtVar, zzgyfVar);
    }

    public static zzbch$zzt zzw(InputStream inputStream, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzt) zzgyv.zzbu(zzn, inputStream, zzgyfVar);
    }

    public static zzbch$zzt zzx(ByteBuffer byteBuffer, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzt) zzgyv.zzbv(zzn, byteBuffer, zzgyfVar);
    }

    public static zzbch$zzt zzy(byte[] bArr, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzt) zzgyv.zzbx(zzn, bArr, zzgyfVar);
    }

    public static zzhao<zzbch$zzt> zzz() {
        return zzn.zzbN();
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzu
    public int zza() {
        return this.zzz.size();
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzu
    public zzbch.zzab zzac() {
        zzbch.zzab zzabVar = this.zzC;
        return zzabVar == null ? zzbch.zzab.zzd() : zzabVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzu
    public zzbch.zzaf zzad() {
        zzbch.zzaf zzafVar = this.zzE;
        return zzafVar == null ? zzbch.zzaf.zzl() : zzafVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzu
    public zzbch.zzar zzae() {
        zzbch.zzar zzarVar = this.zzy;
        return zzarVar == null ? zzbch.zzar.zzh() : zzarVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzu
    public zzbch.zzbl zzaf() {
        zzbch.zzbl zzblVar = this.zzF;
        return zzblVar == null ? zzbch.zzbl.zzi() : zzblVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzu
    public zzgxn zzag() {
        return zzgxn.zzw(this.zzv);
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzu
    public long zzd(int i) {
        return this.zzz.zza(i);
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzu
    public zzbch$zza zze() {
        zzbch$zza zzbch_zza = this.zzD;
        return zzbch_zza == null ? zzbch$zza.zzh() : zzbch_zza;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzu
    public zzbch$zzb zzf() {
        zzbch$zzb zzbch_zzb = this.zzG;
        return zzbch_zzb == null ? zzbch$zzb.zzh() : zzbch_zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzu
    public zzbch$zzm zzg() {
        zzbch$zzm zzbch_zzm = this.zzA;
        return zzbch_zzm == null ? zzbch$zzm.zzg() : zzbch_zzm;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzu
    public zzbch$zzo zzh() {
        zzbch$zzo zzbch_zzo = this.zzB;
        return zzbch_zzo == null ? zzbch$zzo.zzd() : zzbch_zzo;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzu
    public zzbch.zzq zzi() {
        zzbch.zzq zzqVarZzb = zzbch.zzq.zzb(this.zzx);
        return zzqVarZzb == null ? zzbch.zzq.zzc : zzqVarZzb;
    }

    private zzbch$zzt() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzaE(Iterable<? extends Long> iterable) {
        zzcn();
        zzgww.zzaQ(iterable, this.zzz);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzaF(long j) {
        zzcn();
        this.zzz.zzg(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcA(String str) {
        str.getClass();
        this.zzp |= 2;
        this.zzv = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcB(zzgxn zzgxnVar) {
        this.zzv = zzgxnVar.zzx();
        this.zzp |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcC(int i, long j) {
        zzcn();
        this.zzz.zzd(i, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcD(zzbch.zzq zzqVar) {
        this.zzx = zzqVar.zza();
        this.zzp |= 8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcF(zzbch.zzab zzabVar) {
        zzabVar.getClass();
        this.zzC = zzabVar;
        this.zzp |= 128;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcG(zzbch.zzaf zzafVar) {
        zzafVar.getClass();
        this.zzE = zzafVar;
        this.zzp |= 512;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcH(zzbch.zzar zzarVar) {
        zzarVar.getClass();
        this.zzy = zzarVar;
        this.zzp |= 16;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcJ(zzbch.zzbl zzblVar) {
        zzblVar.getClass();
        this.zzF = zzblVar;
        this.zzp |= 1024;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcf() {
        this.zzz = zzgyv.zzbI();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzco(zzbch$zza zzbch_zza) {
        zzbch_zza.getClass();
        zzbch$zza zzbch_zza2 = this.zzD;
        if (zzbch_zza2 != null && zzbch_zza2 != zzbch$zza.zzh()) {
            zzbch$zza.zzb zzbVarZzf = zzbch$zza.zzf(zzbch_zza2);
            zzbVarZzf.zzbj(zzbch_zza);
            zzbch_zza = (zzbch$zza) zzbVarZzf.zzbo();
        }
        this.zzD = zzbch_zza;
        this.zzp |= 256;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcp(zzbch$zzb zzbch_zzb) {
        zzbch_zzb.getClass();
        zzbch$zzb zzbch_zzb2 = this.zzG;
        if (zzbch_zzb2 != null && zzbch_zzb2 != zzbch$zzb.zzh()) {
            zzbch$zzb.zzc zzcVarZzf = zzbch$zzb.zzf(zzbch_zzb2);
            zzcVarZzf.zzbj(zzbch_zzb);
            zzbch_zzb = (zzbch$zzb) zzcVarZzf.zzbo();
        }
        this.zzG = zzbch_zzb;
        this.zzp |= 2048;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcq(zzbch$zzm zzbch_zzm) {
        zzbch_zzm.getClass();
        zzbch$zzm zzbch_zzm2 = this.zzA;
        if (zzbch_zzm2 != null && zzbch_zzm2 != zzbch$zzm.zzg()) {
            zzbch$zzm.zza zzaVarZzd = zzbch$zzm.zzd(zzbch_zzm2);
            zzaVarZzd.zzbj(zzbch_zzm);
            zzbch_zzm = (zzbch$zzm) zzaVarZzd.zzbo();
        }
        this.zzA = zzbch_zzm;
        this.zzp |= 32;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcr(zzbch$zzo zzbch_zzo) {
        zzbch_zzo.getClass();
        zzbch$zzo zzbch_zzo2 = this.zzB;
        if (zzbch_zzo2 != null && zzbch_zzo2 != zzbch$zzo.zzd()) {
            zzbch$zzo.zza zzaVarZzb = zzbch$zzo.zzb(zzbch_zzo2);
            zzaVarZzb.zzbj(zzbch_zzo);
            zzbch_zzo = (zzbch$zzo) zzaVarZzb.zzbo();
        }
        this.zzB = zzbch_zzo;
        this.zzp |= 64;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcs(zzbch.zzab zzabVar) {
        zzabVar.getClass();
        zzbch.zzab zzabVar2 = this.zzC;
        if (zzabVar2 != null && zzabVar2 != zzbch.zzab.zzd()) {
            zzbch.zzab.zza zzaVarZzb = zzbch.zzab.zzb(zzabVar2);
            zzaVarZzb.zzbj(zzabVar);
            zzabVar = (zzbch.zzab) zzaVarZzb.zzbo();
        }
        this.zzC = zzabVar;
        this.zzp |= 128;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzct(zzbch.zzaf zzafVar) {
        zzafVar.getClass();
        zzbch.zzaf zzafVar2 = this.zzE;
        if (zzafVar2 != null && zzafVar2 != zzbch.zzaf.zzl()) {
            zzbch.zzaf.zzc zzcVarZzj = zzbch.zzaf.zzj(zzafVar2);
            zzcVarZzj.zzbj(zzafVar);
            zzafVar = (zzbch.zzaf) zzcVarZzj.zzbo();
        }
        this.zzE = zzafVar;
        this.zzp |= 512;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcu(zzbch.zzar zzarVar) {
        zzarVar.getClass();
        zzbch.zzar zzarVar2 = this.zzy;
        if (zzarVar2 != null && zzarVar2 != zzbch.zzar.zzh()) {
            zzbch.zzar.zza zzaVarZzf = zzbch.zzar.zzf(zzarVar2);
            zzaVarZzf.zzbj(zzarVar);
            zzarVar = (zzbch.zzar) zzaVarZzf.zzbo();
        }
        this.zzy = zzarVar;
        this.zzp |= 16;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcv(zzbch.zzbl zzblVar) {
        zzblVar.getClass();
        zzbch.zzbl zzblVar2 = this.zzF;
        if (zzblVar2 != null && zzblVar2 != zzbch.zzbl.zzi()) {
            zzbch$zzbl$zza zzbch_zzbl_zzaZzc = zzbch.zzbl.zzc(zzblVar2);
            zzbch_zzbl_zzaZzc.zzbj(zzblVar);
            zzblVar = (zzbch.zzbl) zzbch_zzbl_zzaZzc.zzbo();
        }
        this.zzF = zzblVar;
        this.zzp |= 1024;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcw(zzbch$zza zzbch_zza) {
        zzbch_zza.getClass();
        this.zzD = zzbch_zza;
        this.zzp |= 256;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcx(zzbch$zzb zzbch_zzb) {
        zzbch_zzb.getClass();
        this.zzG = zzbch_zzb;
        this.zzp |= 2048;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcy(zzbch$zzm zzbch_zzm) {
        zzbch_zzm.getClass();
        this.zzA = zzbch_zzm;
        this.zzp |= 32;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcz(zzbch$zzo zzbch_zzo) {
        zzbch_zzo.getClass();
        this.zzB = zzbch_zzo;
        this.zzp |= 64;
    }

    public final Object zzdd(zzgyu zzgyuVar, Object obj, Object obj2) {
        int iOrdinal = zzgyuVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    if (iOrdinal != 4) {
                        if (iOrdinal != 5) {
                            if (iOrdinal == 6) {
                                zzhao<zzbch$zzt> zzgyqVar = zzo;
                                if (zzgyqVar == null) {
                                    synchronized (zzbch$zzt.class) {
                                        zzgyqVar = zzo;
                                        if (zzgyqVar == null) {
                                            zzgyqVar = new zzgyq<>(zzn);
                                            zzo = zzgyqVar;
                                        }
                                    }
                                }
                                return zzgyqVar;
                            }
                            throw null;
                        }
                        return zzn;
                    }
                    return new zza(null);
                }
                return new zzbch$zzt();
            }
            return zzgyv.zzbQ(zzn, "\u0004\r\u0000\u0001\t\u0015\r\u0000\u0001\u0000\tင\u0000\nဈ\u0001\u000bဋ\u0002\f᠌\u0003\rဉ\u0004\u000e\u0015\u000fဉ\u0005\u0010ဉ\u0006\u0011ဉ\u0007\u0012ဉ\b\u0013ဉ\t\u0014ဉ\n\u0015ဉ\u000b", new Object[]{"zzp", "zzu", "zzv", "zzw", "zzx", zzbch.zzq.zze(), "zzy", "zzz", "zzA", "zzB", "zzC", "zzD", "zzE", "zzF", "zzG"});
        }
        return (byte) 1;
    }
}
