package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzbch$zzaf extends zzgyv<zzbch$zzaf, zzc> implements zzbch$zzag {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    public static final int zzd = 4;
    public static final int zze = 5;
    public static final int zzf = 6;
    public static final int zzg = 7;
    public static final int zzh = 8;
    private static final zzbch$zzaf zzi;
    private static volatile zzhao<zzbch$zzaf> zzj;
    private int zzk;
    private int zzm;
    private int zzn;
    private long zzo;
    private long zzv;
    private int zzw;
    private zzgzh<zza> zzl = zzgyv.zzbK();
    private String zzp = "";
    private String zzu = "";

    /* JADX INFO: Access modifiers changed from: private */
    public void zzaA(int i) {
        this.zzk |= 1;
        this.zzm = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzaB(long j) {
        this.zzk |= 32;
        this.zzv = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzaD(int i) {
        this.zzk |= 2;
        this.zzn = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzaE(long j) {
        this.zzk |= 4;
        this.zzo = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzam() {
        this.zzk &= -65;
        this.zzw = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzao() {
        this.zzk &= -2;
        this.zzm = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzap() {
        this.zzk &= -33;
        this.zzv = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzar() {
        this.zzk &= -3;
        this.zzn = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzas() {
        this.zzk &= -5;
        this.zzo = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzax(int i) {
        this.zzk |= 64;
        this.zzw = i;
    }

    public static zzbch$zzaf zzl() {
        return zzi;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzag
    public String zzI() {
        return this.zzp;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzag
    public String zzJ() {
        return this.zzu;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzag
    public List<zza> zzK() {
        return this.zzl;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzag
    public boolean zzL() {
        return (this.zzk & 8) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzag
    public boolean zzM() {
        return (this.zzk & 64) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzag
    public boolean zzN() {
        return (this.zzk & 16) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzag
    public boolean zzO() {
        return (this.zzk & 1) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzag
    public boolean zzP() {
        return (this.zzk & 32) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzag
    public boolean zzQ() {
        return (this.zzk & 2) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzag
    public boolean zzR() {
        return (this.zzk & 4) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzag
    public int zza() {
        return this.zzw;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzag
    public int zzb() {
        return this.zzm;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzag
    public int zzd() {
        return this.zzn;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzag
    public long zze() {
        return this.zzv;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzag
    public long zzf() {
        return this.zzo;
    }

    public List<? extends zzb> zzz() {
        return this.zzl;
    }

    static {
        zzbch$zzaf zzbch_zzaf = new zzbch$zzaf();
        zzi = zzbch_zzaf;
        zzgyv.zzbZ(zzbch$zzaf.class, zzbch_zzaf);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzal() {
        this.zzk &= -9;
        this.zzp = zzl().zzI();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzan() {
        this.zzk &= -17;
        this.zzu = zzl().zzJ();
    }

    private void zzat() {
        zzgzh<zza> zzgzhVar = this.zzl;
        if (zzgzhVar.zzc()) {
            return;
        }
        this.zzl = zzgyv.zzbL(zzgzhVar);
    }

    public static zzc zzi() {
        return (zzc) zzi.zzaZ();
    }

    public static zzc zzj(zzbch$zzaf zzbch_zzaf) {
        return (zzc) zzi.zzba(zzbch_zzaf);
    }

    public static zzbch$zzaf zzm(InputStream inputStream) throws IOException {
        return (zzbch$zzaf) zzgyv.zzbk(zzi, inputStream);
    }

    public static zzbch$zzaf zzn(InputStream inputStream, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzaf) zzgyv.zzbl(zzi, inputStream, zzgyfVar);
    }

    public static zzbch$zzaf zzo(zzgxn zzgxnVar) throws zzgzk {
        return (zzbch$zzaf) zzgyv.zzbm(zzi, zzgxnVar);
    }

    public static zzbch$zzaf zzp(zzgxt zzgxtVar) throws IOException {
        return (zzbch$zzaf) zzgyv.zzbn(zzi, zzgxtVar);
    }

    public static zzbch$zzaf zzq(InputStream inputStream) throws IOException {
        return (zzbch$zzaf) zzgyv.zzbo(zzi, inputStream);
    }

    public static zzbch$zzaf zzr(ByteBuffer byteBuffer) throws zzgzk {
        return (zzbch$zzaf) zzgyv.zzbp(zzi, byteBuffer);
    }

    public static zzbch$zzaf zzs(byte[] bArr) throws zzgzk {
        return (zzbch$zzaf) zzgyv.zzbq(zzi, bArr);
    }

    public static zzbch$zzaf zzt(zzgxn zzgxnVar, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzaf) zzgyv.zzbr(zzi, zzgxnVar, zzgyfVar);
    }

    public static zzbch$zzaf zzu(zzgxt zzgxtVar, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzaf) zzgyv.zzbs(zzi, zzgxtVar, zzgyfVar);
    }

    public static zzbch$zzaf zzv(InputStream inputStream, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzaf) zzgyv.zzbu(zzi, inputStream, zzgyfVar);
    }

    public static zzbch$zzaf zzw(ByteBuffer byteBuffer, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzaf) zzgyv.zzbv(zzi, byteBuffer, zzgyfVar);
    }

    public static zzbch$zzaf zzx(byte[] bArr, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzaf) zzgyv.zzbx(zzi, bArr, zzgyfVar);
    }

    public static zzhao<zzbch$zzaf> zzy() {
        return zzi.zzbN();
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzag
    public zzgxn zzG() {
        return zzgxn.zzw(this.zzp);
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzag
    public zzgxn zzH() {
        return zzgxn.zzw(this.zzu);
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzag
    public int zzc() {
        return this.zzl.size();
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzag
    public zza zzg(int i) {
        return (zza) this.zzl.get(i);
    }

    public zzb zzh(int i) {
        return (zzb) this.zzl.get(i);
    }

    private zzbch$zzaf() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzaC(int i, zza zzaVar) {
        zzaVar.getClass();
        zzat();
        this.zzl.set(i, zzaVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzai(Iterable<? extends zza> iterable) {
        zzat();
        zzgww.zzaQ(iterable, this.zzl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzaj(zza zzaVar) {
        zzaVar.getClass();
        zzat();
        this.zzl.add(zzaVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzak(int i, zza zzaVar) {
        zzaVar.getClass();
        zzat();
        this.zzl.add(i, zzaVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzaq() {
        this.zzl = zzgyv.zzbK();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzau(int i) {
        zzat();
        this.zzl.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzav(String str) {
        str.getClass();
        this.zzk |= 8;
        this.zzp = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzaw(zzgxn zzgxnVar) {
        this.zzp = zzgxnVar.zzx();
        this.zzk |= 8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzay(String str) {
        str.getClass();
        this.zzk |= 16;
        this.zzu = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzaz(zzgxn zzgxnVar) {
        this.zzu = zzgxnVar.zzx();
        this.zzk |= 16;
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
                                zzhao<zzbch$zzaf> zzgyqVar = zzj;
                                if (zzgyqVar == null) {
                                    synchronized (zzbch$zzaf.class) {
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
                    return new zzc(null);
                }
                return new zzbch$zzaf();
            }
            return zzgyv.zzbQ(zzi, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001\u001b\u0002င\u0000\u0003င\u0001\u0004ဂ\u0002\u0005ဈ\u0003\u0006ဈ\u0004\u0007ဂ\u0005\bင\u0006", new Object[]{"zzk", "zzl", zza.class, "zzm", "zzn", "zzo", "zzp", "zzu", "zzv", "zzw"});
        }
        return (byte) 1;
    }
}
