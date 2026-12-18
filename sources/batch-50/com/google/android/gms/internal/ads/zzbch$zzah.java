package com.google.android.gms.internal.ads;

import com.facebook.ads.AdError;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzbch$zzah extends zzgyv<zzbch$zzah, zza> implements zzbch$zzak {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    public static final int zzd = 4;
    public static final int zze = 5;
    public static final int zzf = 6;
    public static final int zzg = 7;
    public static final int zzh = 8;
    public static final int zzi = 9;
    public static final int zzj = 10;
    public static final int zzk = 11;
    private static final zzbch$zzah zzl;
    private static volatile zzhao<zzbch$zzah> zzm;
    private int zzA;
    private int zzB;
    private zzbch$zzai zzC;
    private int zzn;
    private int zzo = AdError.NETWORK_ERROR_CODE;
    private int zzp = AdError.NETWORK_ERROR_CODE;
    private int zzu;
    private int zzv;
    private int zzw;
    private int zzx;
    private int zzy;
    private int zzz;

    /* JADX INFO: Access modifiers changed from: private */
    public void zzaA(int i) {
        this.zzn |= 8;
        this.zzv = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzaB(int i) {
        this.zzn |= 512;
        this.zzB = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzaC(int i) {
        this.zzn |= 256;
        this.zzA = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzaE(int i) {
        this.zzn |= 4;
        this.zzu = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzaF(int i) {
        this.zzn |= 32;
        this.zzx = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzaG(int i) {
        this.zzn |= 16;
        this.zzw = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzak() {
        this.zzn &= -3;
        this.zzp = AdError.NETWORK_ERROR_CODE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzal() {
        this.zzn &= -2;
        this.zzo = AdError.NETWORK_ERROR_CODE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzam() {
        this.zzn &= -65;
        this.zzy = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzan() {
        this.zzn &= -129;
        this.zzz = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzao() {
        this.zzn &= -9;
        this.zzv = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzap() {
        this.zzn &= -513;
        this.zzB = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzaq() {
        this.zzn &= -257;
        this.zzA = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzar() {
        this.zzC = null;
        this.zzn &= -1025;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzas() {
        this.zzn &= -5;
        this.zzu = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzat() {
        this.zzn &= -33;
        this.zzx = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzau() {
        this.zzn &= -17;
        this.zzw = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzay(int i) {
        this.zzn |= 64;
        this.zzy = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzaz(int i) {
        this.zzn |= 128;
        this.zzz = i;
    }

    public static zzbch$zzah zzn() {
        return zzl;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzak
    public boolean zzJ() {
        return (this.zzn & 2) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzak
    public boolean zzK() {
        return (this.zzn & 1) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzak
    public boolean zzL() {
        return (this.zzn & 64) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzak
    public boolean zzM() {
        return (this.zzn & 128) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzak
    public boolean zzN() {
        return (this.zzn & 8) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzak
    public boolean zzO() {
        return (this.zzn & 512) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzak
    public boolean zzP() {
        return (this.zzn & 256) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzak
    public boolean zzQ() {
        return (this.zzn & 1024) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzak
    public boolean zzR() {
        return (this.zzn & 4) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzak
    public boolean zzS() {
        return (this.zzn & 32) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzak
    public boolean zzT() {
        return (this.zzn & 16) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzak
    public int zza() {
        return this.zzy;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzak
    public int zzb() {
        return this.zzz;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzak
    public int zzc() {
        return this.zzv;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzak
    public int zzd() {
        return this.zzB;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzak
    public int zze() {
        return this.zzA;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzak
    public int zzf() {
        return this.zzu;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzak
    public int zzg() {
        return this.zzx;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzak
    public int zzh() {
        return this.zzw;
    }

    static {
        zzbch$zzah zzbch_zzah = new zzbch$zzah();
        zzl = zzbch_zzah;
        zzgyv.zzbZ(zzbch$zzah.class, zzbch_zzah);
    }

    public static zzhao<zzbch$zzah> zzA() {
        return zzl.zzbN();
    }

    public static zza zzk() {
        return (zza) zzl.zzaZ();
    }

    public static zza zzl(zzbch$zzah zzbch_zzah) {
        return (zza) zzl.zzba(zzbch_zzah);
    }

    public static zzbch$zzah zzo(InputStream inputStream) throws IOException {
        return (zzbch$zzah) zzgyv.zzbk(zzl, inputStream);
    }

    public static zzbch$zzah zzp(InputStream inputStream, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzah) zzgyv.zzbl(zzl, inputStream, zzgyfVar);
    }

    public static zzbch$zzah zzq(zzgxn zzgxnVar) throws zzgzk {
        return (zzbch$zzah) zzgyv.zzbm(zzl, zzgxnVar);
    }

    public static zzbch$zzah zzr(zzgxt zzgxtVar) throws IOException {
        return (zzbch$zzah) zzgyv.zzbn(zzl, zzgxtVar);
    }

    public static zzbch$zzah zzs(InputStream inputStream) throws IOException {
        return (zzbch$zzah) zzgyv.zzbo(zzl, inputStream);
    }

    public static zzbch$zzah zzt(ByteBuffer byteBuffer) throws zzgzk {
        return (zzbch$zzah) zzgyv.zzbp(zzl, byteBuffer);
    }

    public static zzbch$zzah zzu(byte[] bArr) throws zzgzk {
        return (zzbch$zzah) zzgyv.zzbq(zzl, bArr);
    }

    public static zzbch$zzah zzv(zzgxn zzgxnVar, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzah) zzgyv.zzbr(zzl, zzgxnVar, zzgyfVar);
    }

    public static zzbch$zzah zzw(zzgxt zzgxtVar, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzah) zzgyv.zzbs(zzl, zzgxtVar, zzgyfVar);
    }

    public static zzbch$zzah zzx(InputStream inputStream, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzah) zzgyv.zzbu(zzl, inputStream, zzgyfVar);
    }

    public static zzbch$zzah zzy(ByteBuffer byteBuffer, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzah) zzgyv.zzbv(zzl, byteBuffer, zzgyfVar);
    }

    public static zzbch$zzah zzz(byte[] bArr, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzah) zzgyv.zzbx(zzl, bArr, zzgyfVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzak
    public zzbch$zzai zzI() {
        zzbch$zzai zzbch_zzai = this.zzC;
        return zzbch_zzai == null ? zzbch$zzai.zzi() : zzbch_zzai;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzak
    public zzbch.zzq zzi() {
        zzbch.zzq zzqVarZzb = zzbch.zzq.zzb(this.zzp);
        return zzqVarZzb == null ? zzbch.zzq.zzc : zzqVarZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzak
    public zzbch.zzq zzj() {
        zzbch.zzq zzqVarZzb = zzbch.zzq.zzb(this.zzo);
        return zzqVarZzb == null ? zzbch.zzq.zzc : zzqVarZzb;
    }

    private zzbch$zzah() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzaD(zzbch$zzai zzbch_zzai) {
        zzbch_zzai.getClass();
        this.zzC = zzbch_zzai;
        this.zzn |= 1024;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzav(zzbch$zzai zzbch_zzai) {
        zzbch_zzai.getClass();
        zzbch$zzai zzbch_zzai2 = this.zzC;
        if (zzbch_zzai2 != null && zzbch_zzai2 != zzbch$zzai.zzi()) {
            zzbch$zzai.zza zzaVarZzd = zzbch$zzai.zzd(zzbch_zzai2);
            zzaVarZzd.zzbj(zzbch_zzai);
            zzbch_zzai = zzaVarZzd.zzbs();
        }
        this.zzC = zzbch_zzai;
        this.zzn |= 1024;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzaw(zzbch.zzq zzqVar) {
        this.zzp = zzqVar.zza();
        this.zzn |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzax(zzbch.zzq zzqVar) {
        this.zzo = zzqVar.zza();
        this.zzn |= 1;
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
                                zzhao<zzbch$zzah> zzgyqVar = zzm;
                                if (zzgyqVar == null) {
                                    synchronized (zzbch$zzah.class) {
                                        zzgyqVar = zzm;
                                        if (zzgyqVar == null) {
                                            zzgyqVar = new zzgyq<>(zzl);
                                            zzm = zzgyqVar;
                                        }
                                    }
                                }
                                return zzgyqVar;
                            }
                            throw null;
                        }
                        return zzl;
                    }
                    return new zza(null);
                }
                return new zzbch$zzah();
            }
            return zzgyv.zzbQ(zzl, "\u0004\u000b\u0000\u0001\u0001\u000b\u000b\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004\u0006င\u0005\u0007င\u0006\bင\u0007\tင\b\nင\t\u000bဉ\n", new Object[]{"zzn", "zzo", zzbch.zzq.zze(), "zzp", zzbch.zzq.zze(), "zzu", "zzv", "zzw", "zzx", "zzy", "zzz", "zzA", "zzB", "zzC"});
        }
        return (byte) 1;
    }
}
