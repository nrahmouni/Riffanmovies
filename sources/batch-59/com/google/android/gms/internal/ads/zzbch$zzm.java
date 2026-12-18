package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzbch$zzm extends zzgyv<zzbch$zzm, zza> implements zzbch$zzn {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    public static final int zzd = 4;
    public static final int zze = 5;
    public static final int zzf = 6;
    public static final int zzg = 7;
    public static final int zzh = 8;
    private static final zzbch$zzm zzi;
    private static volatile zzhao<zzbch$zzm> zzj;
    private int zzk;
    private zzbch.zzap zzm;
    private int zzn;
    private zzbch.zzar zzo;
    private int zzp;
    private String zzl = "";
    private int zzu = 1000;
    private int zzv = 1000;
    private int zzw = 1000;

    /* JADX INFO: Access modifiers changed from: private */
    public void zzad() {
        this.zzk &= -33;
        this.zzu = 1000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzae() {
        this.zzk &= -65;
        this.zzv = 1000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzaf() {
        this.zzk &= -129;
        this.zzw = 1000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzag() {
        this.zzm = null;
        this.zzk &= -3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzah() {
        this.zzk &= -17;
        this.zzp = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzai() {
        this.zzk &= -5;
        this.zzn = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzaj() {
        this.zzo = null;
        this.zzk &= -9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzas(int i) {
        this.zzk |= 16;
        this.zzp = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzat(int i) {
        this.zzk |= 4;
        this.zzn = i;
    }

    public static zzbch$zzm zzg() {
        return zzi;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzn
    public String zzD() {
        return this.zzl;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzn
    public boolean zzE() {
        return (this.zzk & 1) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzn
    public boolean zzF() {
        return (this.zzk & 32) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzn
    public boolean zzG() {
        return (this.zzk & 64) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzn
    public boolean zzH() {
        return (this.zzk & 128) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzn
    public boolean zzI() {
        return (this.zzk & 2) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzn
    public boolean zzJ() {
        return (this.zzk & 16) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzn
    public boolean zzK() {
        return (this.zzk & 4) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzn
    public boolean zzL() {
        return (this.zzk & 8) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzn
    public int zza() {
        return this.zzp;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzn
    public int zzb() {
        return this.zzn;
    }

    static {
        zzbch$zzm zzbch_zzm = new zzbch$zzm();
        zzi = zzbch_zzm;
        zzgyv.zzbZ(zzbch$zzm.class, zzbch_zzm);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzac() {
        this.zzk &= -2;
        this.zzl = zzg().zzD();
    }

    public static zza zzc() {
        return (zza) zzi.zzaZ();
    }

    public static zza zzd(zzbch$zzm zzbch_zzm) {
        return (zza) zzi.zzba(zzbch_zzm);
    }

    public static zzbch$zzm zzh(InputStream inputStream) throws IOException {
        return (zzbch$zzm) zzgyv.zzbk(zzi, inputStream);
    }

    public static zzbch$zzm zzi(InputStream inputStream, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzm) zzgyv.zzbl(zzi, inputStream, zzgyfVar);
    }

    public static zzbch$zzm zzj(zzgxn zzgxnVar) throws zzgzk {
        return (zzbch$zzm) zzgyv.zzbm(zzi, zzgxnVar);
    }

    public static zzbch$zzm zzk(zzgxt zzgxtVar) throws IOException {
        return (zzbch$zzm) zzgyv.zzbn(zzi, zzgxtVar);
    }

    public static zzbch$zzm zzl(InputStream inputStream) throws IOException {
        return (zzbch$zzm) zzgyv.zzbo(zzi, inputStream);
    }

    public static zzbch$zzm zzm(ByteBuffer byteBuffer) throws zzgzk {
        return (zzbch$zzm) zzgyv.zzbp(zzi, byteBuffer);
    }

    public static zzbch$zzm zzn(byte[] bArr) throws zzgzk {
        return (zzbch$zzm) zzgyv.zzbq(zzi, bArr);
    }

    public static zzbch$zzm zzo(zzgxn zzgxnVar, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzm) zzgyv.zzbr(zzi, zzgxnVar, zzgyfVar);
    }

    public static zzbch$zzm zzp(zzgxt zzgxtVar, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzm) zzgyv.zzbs(zzi, zzgxtVar, zzgyfVar);
    }

    public static zzbch$zzm zzq(InputStream inputStream, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzm) zzgyv.zzbu(zzi, inputStream, zzgyfVar);
    }

    public static zzbch$zzm zzr(ByteBuffer byteBuffer, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzm) zzgyv.zzbv(zzi, byteBuffer, zzgyfVar);
    }

    public static zzbch$zzm zzs(byte[] bArr, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzm) zzgyv.zzbx(zzi, bArr, zzgyfVar);
    }

    public static zzhao<zzbch$zzm> zzt() {
        return zzi.zzbN();
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzn
    public zzbch.zzap zzA() {
        zzbch.zzap zzapVar = this.zzm;
        return zzapVar == null ? zzbch.zzap.zzi() : zzapVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzn
    public zzbch.zzar zzB() {
        zzbch.zzar zzarVar = this.zzo;
        return zzarVar == null ? zzbch.zzar.zzh() : zzarVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzn
    public zzgxn zzC() {
        return zzgxn.zzw(this.zzl);
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzn
    public zzbch.zzq zzx() {
        zzbch.zzq zzqVarZzb = zzbch.zzq.zzb(this.zzu);
        return zzqVarZzb == null ? zzbch.zzq.zzc : zzqVarZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzn
    public zzbch.zzq zzy() {
        zzbch.zzq zzqVarZzb = zzbch.zzq.zzb(this.zzv);
        return zzqVarZzb == null ? zzbch.zzq.zzc : zzqVarZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzn
    public zzbch.zzq zzz() {
        zzbch.zzq zzqVarZzb = zzbch.zzq.zzb(this.zzw);
        return zzqVarZzb == null ? zzbch.zzq.zzc : zzqVarZzb;
    }

    private zzbch$zzm() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzak(zzbch.zzap zzapVar) {
        zzapVar.getClass();
        zzbch.zzap zzapVar2 = this.zzm;
        if (zzapVar2 != null && zzapVar2 != zzbch.zzap.zzi()) {
            zzbch.zzap.zza zzaVarZzd = zzbch.zzap.zzd(zzapVar2);
            zzaVarZzd.zzbj(zzapVar);
            zzapVar = (zzbch.zzap) zzaVarZzd.zzbo();
        }
        this.zzm = zzapVar;
        this.zzk |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzal(zzbch.zzar zzarVar) {
        zzarVar.getClass();
        zzbch.zzar zzarVar2 = this.zzo;
        if (zzarVar2 != null && zzarVar2 != zzbch.zzar.zzh()) {
            zzbch.zzar.zza zzaVarZzf = zzbch.zzar.zzf(zzarVar2);
            zzaVarZzf.zzbj(zzarVar);
            zzarVar = (zzbch.zzar) zzaVarZzf.zzbo();
        }
        this.zzo = zzarVar;
        this.zzk |= 8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzam(String str) {
        str.getClass();
        this.zzk |= 1;
        this.zzl = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzan(zzgxn zzgxnVar) {
        this.zzl = zzgxnVar.zzx();
        this.zzk |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzao(zzbch.zzq zzqVar) {
        this.zzu = zzqVar.zza();
        this.zzk |= 32;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzap(zzbch.zzq zzqVar) {
        this.zzv = zzqVar.zza();
        this.zzk |= 64;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzaq(zzbch.zzq zzqVar) {
        this.zzw = zzqVar.zza();
        this.zzk |= 128;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzar(zzbch.zzap zzapVar) {
        zzapVar.getClass();
        this.zzm = zzapVar;
        this.zzk |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzau(zzbch.zzar zzarVar) {
        zzarVar.getClass();
        this.zzo = zzarVar;
        this.zzk |= 8;
    }

    public final Object zzdd(zzgyu zzgyuVar, Object obj, Object obj2) {
        int iOrdinal = zzgyuVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    if (iOrdinal != 4) {
                        if (iOrdinal != 5) {
                            if (iOrdinal == 6) {
                                zzhao<zzbch$zzm> zzgyqVar = zzj;
                                if (zzgyqVar == null) {
                                    synchronized (zzbch$zzm.class) {
                                        zzgyqVar = zzj;
                                        if (zzgyqVar == null) {
                                            zzgyqVar = new zzgyq<>(zzi);
                                            zzj = zzgyqVar;
                                        }
                                    }
                                }
                                return zzgyqVar;
                            }
                            throw null;
                        }
                        return zzi;
                    }
                    return new zza(null);
                }
                return new zzbch$zzm();
            }
            return zzgyv.zzbQ(zzi, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဉ\u0001\u0003င\u0002\u0004ဉ\u0003\u0005င\u0004\u0006᠌\u0005\u0007᠌\u0006\b᠌\u0007", new Object[]{"zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzu", zzbch.zzq.zze(), "zzv", zzbch.zzq.zze(), "zzw", zzbch.zzq.zze()});
        }
        return (byte) 1;
    }
}
