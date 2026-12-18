package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzbch$zzat extends zzgyv<zzbch$zzat, zza> implements zzbch$zzbi {
    public static final int zza = 5;
    public static final int zzb = 6;
    public static final int zzc = 7;
    public static final int zzd = 8;
    public static final int zze = 9;
    public static final int zzf = 10;
    public static final int zzg = 11;
    public static final int zzh = 12;
    public static final int zzi = 13;
    public static final int zzj = 14;
    public static final int zzk = 15;
    public static final int zzl = 16;
    public static final int zzm = 17;
    public static final int zzn = 18;
    public static final int zzo = 19;
    public static final int zzp = 20;
    private static final zzbch$zzat zzu;
    private static volatile zzhao<zzbch$zzat> zzv;
    private zzbch$zzbj zzA;
    private zzbch$zzau zzB;
    private zzbch$zzbc zzC;
    private zzbch$zzay zzD;
    private int zzE;
    private int zzF;
    private zzbch$zzap zzG;
    private int zzH;
    private int zzI;
    private int zzJ;
    private int zzK;
    private int zzL;
    private long zzM;
    private int zzw;
    private zzbch$zzba zzx;
    private zzbch$zzbe zzy;
    private zzbch$zzbg zzz;

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcJ(int i) {
        this.zzw |= 8192;
        this.zzK = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcK(int i) {
        this.zzw |= 16384;
        this.zzL = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcL(int i) {
        this.zzw |= 1024;
        this.zzH = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcM(int i) {
        this.zzw |= 128;
        this.zzE = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcN(int i) {
        this.zzw |= 256;
        this.zzF = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcO(int i) {
        this.zzw |= 2048;
        this.zzI = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcP(int i) {
        this.zzw |= 4096;
        this.zzJ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcR(long j) {
        this.zzw |= 32768;
        this.zzM = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcf() {
        this.zzB = null;
        this.zzw &= -17;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcg() {
        this.zzD = null;
        this.zzw &= -65;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzch() {
        this.zzx = null;
        this.zzw &= -2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzci() {
        this.zzC = null;
        this.zzw &= -33;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcj() {
        this.zzy = null;
        this.zzw &= -3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzck() {
        this.zzz = null;
        this.zzw &= -5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcl() {
        this.zzw &= -8193;
        this.zzK = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcm() {
        this.zzw &= -16385;
        this.zzL = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcn() {
        this.zzw &= -1025;
        this.zzH = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzco() {
        this.zzw &= -129;
        this.zzE = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcp() {
        this.zzw &= -257;
        this.zzF = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcq() {
        this.zzw &= -2049;
        this.zzI = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcr() {
        this.zzw &= -4097;
        this.zzJ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcs() {
        this.zzG = null;
        this.zzw &= -513;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzct() {
        this.zzw &= -32769;
        this.zzM = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcu() {
        this.zzA = null;
        this.zzw &= -9;
    }

    public static zzbch$zzat zzm() {
        return zzu;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzbi
    public int zza() {
        return this.zzK;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzbi
    public boolean zzaA() {
        return (this.zzw & 32768) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzbi
    public boolean zzaB() {
        return (this.zzw & 8) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzbi
    public boolean zzam() {
        return (this.zzw & 16) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzbi
    public boolean zzan() {
        return (this.zzw & 64) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzbi
    public boolean zzao() {
        return (this.zzw & 1) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzbi
    public boolean zzap() {
        return (this.zzw & 32) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzbi
    public boolean zzaq() {
        return (this.zzw & 2) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzbi
    public boolean zzar() {
        return (this.zzw & 4) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzbi
    public boolean zzas() {
        return (this.zzw & 8192) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzbi
    public boolean zzat() {
        return (this.zzw & 16384) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzbi
    public boolean zzau() {
        return (this.zzw & 1024) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzbi
    public boolean zzav() {
        return (this.zzw & 128) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzbi
    public boolean zzaw() {
        return (this.zzw & 256) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzbi
    public boolean zzax() {
        return (this.zzw & 2048) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzbi
    public boolean zzay() {
        return (this.zzw & 4096) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzbi
    public boolean zzaz() {
        return (this.zzw & 512) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzbi
    public int zzb() {
        return this.zzL;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzbi
    public int zzc() {
        return this.zzH;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzbi
    public int zzd() {
        return this.zzE;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzbi
    public int zze() {
        return this.zzF;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzbi
    public int zzf() {
        return this.zzI;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzbi
    public int zzg() {
        return this.zzJ;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzbi
    public long zzh() {
        return this.zzM;
    }

    static {
        zzbch$zzat zzbch_zzat = new zzbch$zzat();
        zzu = zzbch_zzat;
        zzgyv.zzbZ(zzbch$zzat.class, zzbch_zzat);
    }

    public static zza zzj() {
        return (zza) zzu.zzaZ();
    }

    public static zza zzk(zzbch$zzat zzbch_zzat) {
        return (zza) zzu.zzba(zzbch_zzat);
    }

    public static zzbch$zzat zzn(InputStream inputStream) throws IOException {
        return (zzbch$zzat) zzgyv.zzbk(zzu, inputStream);
    }

    public static zzbch$zzat zzo(InputStream inputStream, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzat) zzgyv.zzbl(zzu, inputStream, zzgyfVar);
    }

    public static zzbch$zzat zzp(zzgxn zzgxnVar) throws zzgzk {
        return (zzbch$zzat) zzgyv.zzbm(zzu, zzgxnVar);
    }

    public static zzbch$zzat zzq(zzgxt zzgxtVar) throws IOException {
        return (zzbch$zzat) zzgyv.zzbn(zzu, zzgxtVar);
    }

    public static zzbch$zzat zzr(InputStream inputStream) throws IOException {
        return (zzbch$zzat) zzgyv.zzbo(zzu, inputStream);
    }

    public static zzbch$zzat zzs(ByteBuffer byteBuffer) throws zzgzk {
        return (zzbch$zzat) zzgyv.zzbp(zzu, byteBuffer);
    }

    public static zzbch$zzat zzt(byte[] bArr) throws zzgzk {
        return (zzbch$zzat) zzgyv.zzbq(zzu, bArr);
    }

    public static zzbch$zzat zzu(zzgxn zzgxnVar, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzat) zzgyv.zzbr(zzu, zzgxnVar, zzgyfVar);
    }

    public static zzbch$zzat zzv(zzgxt zzgxtVar, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzat) zzgyv.zzbs(zzu, zzgxtVar, zzgyfVar);
    }

    public static zzbch$zzat zzw(InputStream inputStream, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzat) zzgyv.zzbu(zzu, inputStream, zzgyfVar);
    }

    public static zzbch$zzat zzx(ByteBuffer byteBuffer, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzat) zzgyv.zzbv(zzu, byteBuffer, zzgyfVar);
    }

    public static zzbch$zzat zzy(byte[] bArr, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzat) zzgyv.zzbx(zzu, bArr, zzgyfVar);
    }

    public static zzhao<zzbch$zzat> zzz() {
        return zzu.zzbN();
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzbi
    public zzbch$zzau zzaf() {
        zzbch$zzau zzbch_zzau = this.zzB;
        return zzbch_zzau == null ? zzbch$zzau.zzg() : zzbch_zzau;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzbi
    public zzbch$zzay zzag() {
        zzbch$zzay zzbch_zzay = this.zzD;
        return zzbch_zzay == null ? zzbch$zzay.zzi() : zzbch_zzay;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzbi
    public zzbch$zzba zzah() {
        zzbch$zzba zzbch_zzba = this.zzx;
        return zzbch_zzba == null ? zzbch$zzba.zzi() : zzbch_zzba;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzbi
    public zzbch$zzbc zzai() {
        zzbch$zzbc zzbch_zzbc = this.zzC;
        return zzbch_zzbc == null ? zzbch$zzbc.zzh() : zzbch_zzbc;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzbi
    public zzbch$zzbe zzaj() {
        zzbch$zzbe zzbch_zzbe = this.zzy;
        return zzbch_zzbe == null ? zzbch$zzbe.zzj() : zzbch_zzbe;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzbi
    public zzbch$zzbg zzak() {
        zzbch$zzbg zzbch_zzbg = this.zzz;
        return zzbch_zzbg == null ? zzbch$zzbg.zzh() : zzbch_zzbg;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzbi
    public zzbch$zzbj zzal() {
        zzbch$zzbj zzbch_zzbj = this.zzA;
        return zzbch_zzbj == null ? zzbch$zzbj.zzg() : zzbch_zzbj;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzbi
    public zzbch$zzap zzi() {
        zzbch$zzap zzbch_zzap = this.zzG;
        return zzbch_zzap == null ? zzbch$zzap.zzi() : zzbch_zzap;
    }

    private zzbch$zzat() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcA(zzbch$zzbg zzbch_zzbg) {
        zzbch_zzbg.getClass();
        zzbch$zzbg zzbch_zzbg2 = this.zzz;
        if (zzbch_zzbg2 != null && zzbch_zzbg2 != zzbch$zzbg.zzh()) {
            zzbch$zzbg.zza zzaVarZzf = zzbch$zzbg.zzf(zzbch_zzbg2);
            zzaVarZzf.zzbj(zzbch_zzbg);
            zzbch_zzbg = (zzbch$zzbg) zzaVarZzf.zzbs();
        }
        this.zzz = zzbch_zzbg;
        this.zzw |= 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcB(zzbch$zzap zzbch_zzap) {
        zzbch_zzap.getClass();
        zzbch$zzap zzbch_zzap2 = this.zzG;
        if (zzbch_zzap2 != null && zzbch_zzap2 != zzbch$zzap.zzi()) {
            zzbch$zzap.zza zzaVarZzd = zzbch$zzap.zzd(zzbch_zzap2);
            zzaVarZzd.zzbj(zzbch_zzap);
            zzbch_zzap = (zzbch$zzap) zzaVarZzd.zzbs();
        }
        this.zzG = zzbch_zzap;
        this.zzw |= 512;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcC(zzbch$zzbj zzbch_zzbj) {
        zzbch_zzbj.getClass();
        zzbch$zzbj zzbch_zzbj2 = this.zzA;
        if (zzbch_zzbj2 != null && zzbch_zzbj2 != zzbch$zzbj.zzg()) {
            zzbch$zzbj.zza zzaVarZzd = zzbch$zzbj.zzd(zzbch_zzbj2);
            zzaVarZzd.zzbj(zzbch_zzbj);
            zzbch_zzbj = (zzbch$zzbj) zzaVarZzd.zzbs();
        }
        this.zzA = zzbch_zzbj;
        this.zzw |= 8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcD(zzbch$zzau zzbch_zzau) {
        zzbch_zzau.getClass();
        this.zzB = zzbch_zzau;
        this.zzw |= 16;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcE(zzbch$zzay zzbch_zzay) {
        zzbch_zzay.getClass();
        this.zzD = zzbch_zzay;
        this.zzw |= 64;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcF(zzbch$zzba zzbch_zzba) {
        zzbch_zzba.getClass();
        this.zzx = zzbch_zzba;
        this.zzw |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcG(zzbch$zzbc zzbch_zzbc) {
        zzbch_zzbc.getClass();
        this.zzC = zzbch_zzbc;
        this.zzw |= 32;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcH(zzbch$zzbe zzbch_zzbe) {
        zzbch_zzbe.getClass();
        this.zzy = zzbch_zzbe;
        this.zzw |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcI(zzbch$zzbg zzbch_zzbg) {
        zzbch_zzbg.getClass();
        this.zzz = zzbch_zzbg;
        this.zzw |= 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcQ(zzbch$zzap zzbch_zzap) {
        zzbch_zzap.getClass();
        this.zzG = zzbch_zzap;
        this.zzw |= 512;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcS(zzbch$zzbj zzbch_zzbj) {
        zzbch_zzbj.getClass();
        this.zzA = zzbch_zzbj;
        this.zzw |= 8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcv(zzbch$zzau zzbch_zzau) {
        zzbch_zzau.getClass();
        zzbch$zzau zzbch_zzau2 = this.zzB;
        if (zzbch_zzau2 != null && zzbch_zzau2 != zzbch$zzau.zzg()) {
            zzbch$zzau.zza zzaVarZzd = zzbch$zzau.zzd(zzbch_zzau2);
            zzaVarZzd.zzbj(zzbch_zzau);
            zzbch_zzau = zzaVarZzd.zzbs();
        }
        this.zzB = zzbch_zzau;
        this.zzw |= 16;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcw(zzbch$zzay zzbch_zzay) {
        zzbch_zzay.getClass();
        zzbch$zzay zzbch_zzay2 = this.zzD;
        if (zzbch_zzay2 != null && zzbch_zzay2 != zzbch$zzay.zzi()) {
            zzbch$zzay.zza zzaVarZzg = zzbch$zzay.zzg(zzbch_zzay2);
            zzaVarZzg.zzbj(zzbch_zzay);
            zzbch_zzay = (zzbch$zzay) zzaVarZzg.zzbs();
        }
        this.zzD = zzbch_zzay;
        this.zzw |= 64;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcx(zzbch$zzba zzbch_zzba) {
        zzbch_zzba.getClass();
        zzbch$zzba zzbch_zzba2 = this.zzx;
        if (zzbch_zzba2 != null && zzbch_zzba2 != zzbch$zzba.zzi()) {
            zzbch$zzba.zza zzaVarZzg = zzbch$zzba.zzg(zzbch_zzba2);
            zzaVarZzg.zzbj(zzbch_zzba);
            zzbch_zzba = (zzbch$zzba) zzaVarZzg.zzbs();
        }
        this.zzx = zzbch_zzba;
        this.zzw |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcy(zzbch$zzbc zzbch_zzbc) {
        zzbch_zzbc.getClass();
        zzbch$zzbc zzbch_zzbc2 = this.zzC;
        if (zzbch_zzbc2 != null && zzbch_zzbc2 != zzbch$zzbc.zzh()) {
            zzbch$zzbc.zza zzaVarZzf = zzbch$zzbc.zzf(zzbch_zzbc2);
            zzaVarZzf.zzbj(zzbch_zzbc);
            zzbch_zzbc = (zzbch$zzbc) zzaVarZzf.zzbs();
        }
        this.zzC = zzbch_zzbc;
        this.zzw |= 32;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcz(zzbch$zzbe zzbch_zzbe) {
        zzbch_zzbe.getClass();
        zzbch$zzbe zzbch_zzbe2 = this.zzy;
        if (zzbch_zzbe2 != null && zzbch_zzbe2 != zzbch$zzbe.zzj()) {
            zzbch$zzbe.zza zzaVarZzh = zzbch$zzbe.zzh(zzbch_zzbe2);
            zzaVarZzh.zzbj(zzbch_zzbe);
            zzbch_zzbe = (zzbch$zzbe) zzaVarZzh.zzbs();
        }
        this.zzy = zzbch_zzbe;
        this.zzw |= 2;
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
                                zzhao<zzbch$zzat> zzgyqVar = zzv;
                                if (zzgyqVar == null) {
                                    synchronized (zzbch$zzat.class) {
                                        zzgyqVar = zzv;
                                        if (zzgyqVar == null) {
                                            zzgyqVar = new zzgyq<>(zzu);
                                            zzv = zzgyqVar;
                                        }
                                    }
                                }
                                return zzgyqVar;
                            }
                            throw null;
                        }
                        return zzu;
                    }
                    return new zza(null);
                }
                return new zzbch$zzat();
            }
            return zzgyv.zzbQ(zzu, "\u0004\u0010\u0000\u0001\u0005\u0014\u0010\u0000\u0000\u0000\u0005ဉ\u0000\u0006ဉ\u0001\u0007ဉ\u0002\bဉ\u0003\tဉ\u0004\nဉ\u0005\u000bဉ\u0006\fင\u0007\rင\b\u000eဉ\t\u000fင\n\u0010င\u000b\u0011င\f\u0012င\r\u0013င\u000e\u0014ဃ\u000f", new Object[]{"zzw", "zzx", "zzy", "zzz", "zzA", "zzB", "zzC", "zzD", "zzE", "zzF", "zzG", "zzH", "zzI", "zzJ", "zzK", "zzL", "zzM"});
        }
        return (byte) 1;
    }
}
