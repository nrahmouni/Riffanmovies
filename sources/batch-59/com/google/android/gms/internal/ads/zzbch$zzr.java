package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzbch$zzr extends zzgyv<zzbch$zzr, zza> implements zzbch$zzs {
    public static final int zza = 7;
    public static final int zzb = 8;
    public static final int zzc = 9;
    public static final int zzd = 10;
    public static final int zze = 11;
    public static final int zzf = 12;
    public static final int zzg = 13;
    public static final int zzh = 14;
    public static final int zzi = 15;
    public static final int zzj = 16;
    private static final zzgze<zzbch$zzd.zza> zzk = new zzgze<zzbch$zzd.zza>() { // from class: com.google.android.gms.internal.ads.zzbch$zzr.1
        /* JADX INFO: renamed from: zza, reason: from bridge method before code generation */
        public zzbch$zzd.zza zzb(int i) {
            zzbch$zzd.zza zzaVarZzb = zzbch$zzd.zza.zzb(i);
            if (zzaVarZzb == null) {
                return zzbch$zzd.zza.zza;
            }
            return zzaVarZzb;
        }
    };
    private static final zzgze<zzbch$zzd.zza> zzl = new zzgze<zzbch$zzd.zza>() { // from class: com.google.android.gms.internal.ads.zzbch$zzr.2
        /* JADX INFO: renamed from: zza, reason: from bridge method before code generation */
        public zzbch$zzd.zza zzb(int i) {
            zzbch$zzd.zza zzaVarZzb = zzbch$zzd.zza.zzb(i);
            if (zzaVarZzb == null) {
                return zzbch$zzd.zza.zza;
            }
            return zzaVarZzb;
        }
    };
    private static final zzbch$zzr zzm;
    private static volatile zzhao<zzbch$zzr> zzn;
    private int zzA;
    private int zzo;
    private int zzp;
    private zzbch.zzar zzv;
    private int zzw;
    private int zzz;
    private String zzu = "";
    private String zzx = "";
    private String zzy = "";
    private zzgzd zzB = zzgyv.zzbG();
    private zzgzd zzC = zzgyv.zzbG();

    /* JADX INFO: Access modifiers changed from: private */
    public void zzaB() {
        this.zzo &= -2;
        this.zzp = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzaC() {
        this.zzv = null;
        this.zzo &= -5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzaD() {
        this.zzo &= -9;
        this.zzw = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzaw() {
        this.zzo &= -129;
        this.zzA = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzay() {
        this.zzo &= -65;
        this.zzz = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcl(int i) {
        this.zzo |= 1;
        this.zzp = i;
    }

    public static zzbch$zzr zzk() {
        return zzm;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzs
    public String zzP() {
        return this.zzx;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzs
    public String zzQ() {
        return this.zzy;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzs
    public String zzR() {
        return this.zzu;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzs
    public boolean zzU() {
        return (this.zzo & 128) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzs
    public boolean zzV() {
        return (this.zzo & 16) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzs
    public boolean zzW() {
        return (this.zzo & 64) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzs
    public boolean zzX() {
        return (this.zzo & 32) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzs
    public boolean zzY() {
        return (this.zzo & 2) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzs
    public boolean zzZ() {
        return (this.zzo & 1) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzs
    public int zza() {
        return this.zzp;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzs
    public boolean zzaa() {
        return (this.zzo & 4) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzs
    public boolean zzab() {
        return (this.zzo & 8) != 0;
    }

    static {
        zzbch$zzr zzbch_zzr = new zzbch$zzr();
        zzm = zzbch_zzr;
        zzgyv.zzbZ(zzbch$zzr.class, zzbch_zzr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzaA() {
        this.zzo &= -3;
        this.zzu = zzk().zzR();
    }

    private void zzaG() {
        zzgzd zzgzdVar = this.zzC;
        if (zzgzdVar.zzc()) {
            return;
        }
        this.zzC = zzgyv.zzbH(zzgzdVar);
    }

    private void zzaH() {
        zzgzd zzgzdVar = this.zzB;
        if (zzgzdVar.zzc()) {
            return;
        }
        this.zzB = zzgyv.zzbH(zzgzdVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzax() {
        this.zzo &= -17;
        this.zzx = zzk().zzP();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzaz() {
        this.zzo &= -33;
        this.zzy = zzk().zzQ();
    }

    public static zza zzh() {
        return (zza) zzm.zzaZ();
    }

    public static zza zzi(zzbch$zzr zzbch_zzr) {
        return (zza) zzm.zzba(zzbch_zzr);
    }

    public static zzbch$zzr zzl(InputStream inputStream) throws IOException {
        return (zzbch$zzr) zzgyv.zzbk(zzm, inputStream);
    }

    public static zzbch$zzr zzm(InputStream inputStream, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzr) zzgyv.zzbl(zzm, inputStream, zzgyfVar);
    }

    public static zzbch$zzr zzn(zzgxn zzgxnVar) throws zzgzk {
        return (zzbch$zzr) zzgyv.zzbm(zzm, zzgxnVar);
    }

    public static zzbch$zzr zzo(zzgxt zzgxtVar) throws IOException {
        return (zzbch$zzr) zzgyv.zzbn(zzm, zzgxtVar);
    }

    public static zzbch$zzr zzp(InputStream inputStream) throws IOException {
        return (zzbch$zzr) zzgyv.zzbo(zzm, inputStream);
    }

    public static zzbch$zzr zzq(ByteBuffer byteBuffer) throws zzgzk {
        return (zzbch$zzr) zzgyv.zzbp(zzm, byteBuffer);
    }

    public static zzbch$zzr zzr(byte[] bArr) throws zzgzk {
        return (zzbch$zzr) zzgyv.zzbq(zzm, bArr);
    }

    public static zzbch$zzr zzs(zzgxn zzgxnVar, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzr) zzgyv.zzbr(zzm, zzgxnVar, zzgyfVar);
    }

    public static zzbch$zzr zzt(zzgxt zzgxtVar, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzr) zzgyv.zzbs(zzm, zzgxtVar, zzgyfVar);
    }

    public static zzbch$zzr zzu(InputStream inputStream, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzr) zzgyv.zzbu(zzm, inputStream, zzgyfVar);
    }

    public static zzbch$zzr zzv(ByteBuffer byteBuffer, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzr) zzgyv.zzbv(zzm, byteBuffer, zzgyfVar);
    }

    public static zzbch$zzr zzw(byte[] bArr, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzr) zzgyv.zzbx(zzm, bArr, zzgyfVar);
    }

    public static zzhao<zzbch$zzr> zzx() {
        return zzm.zzbN();
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzs
    public zzbch.zzab.zzc zzK() {
        zzbch.zzab.zzc zzcVarZzb = zzbch.zzab.zzc.zzb(this.zzz);
        return zzcVarZzb == null ? zzbch.zzab.zzc.zza : zzcVarZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzs
    public zzbch.zzar zzL() {
        zzbch.zzar zzarVar = this.zzv;
        return zzarVar == null ? zzbch.zzar.zzh() : zzarVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzs
    public zzgxn zzM() {
        return zzgxn.zzw(this.zzx);
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzs
    public zzgxn zzN() {
        return zzgxn.zzw(this.zzy);
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzs
    public zzgxn zzO() {
        return zzgxn.zzw(this.zzu);
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzs
    public List<zzbch$zzd.zza> zzS() {
        return new zzgzf(this.zzC, zzl);
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzs
    public List<zzbch$zzd.zza> zzT() {
        return new zzgzf(this.zzB, zzk);
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzs
    public int zzb() {
        return this.zzC.size();
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzs
    public int zzc() {
        return this.zzB.size();
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzs
    public zzbch$zza.zza zzd() {
        zzbch$zza.zza zzaVarZzb = zzbch$zza.zza.zzb(this.zzA);
        return zzaVarZzb == null ? zzbch$zza.zza.AD_INITIATER_UNSPECIFIED : zzaVarZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzs
    public zzbch$zzd.zza zze(int i) {
        zzbch$zzd.zza zzaVarZzb = zzbch$zzd.zza.zzb(this.zzC.zzd(i));
        return zzaVarZzb == null ? zzbch$zzd.zza.zza : zzaVarZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzs
    public zzbch$zzd.zza zzf(int i) {
        zzbch$zzd.zza zzaVarZzb = zzbch$zzd.zza.zzb(this.zzB.zzd(i));
        return zzaVarZzb == null ? zzbch$zzd.zza.zza : zzaVarZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzs
    public zzbch$zzo.zzb zzg() {
        zzbch$zzo.zzb zzbVarZzb = zzbch$zzo.zzb.zzb(this.zzw);
        return zzbVarZzb == null ? zzbch$zzo.zzb.zza : zzbVarZzb;
    }

    private zzbch$zzr() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzaE() {
        this.zzC = zzgyv.zzbG();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzaF() {
        this.zzB = zzgyv.zzbG();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzaI(zzbch.zzar zzarVar) {
        zzarVar.getClass();
        zzbch.zzar zzarVar2 = this.zzv;
        if (zzarVar2 != null && zzarVar2 != zzbch.zzar.zzh()) {
            zzbch.zzar.zza zzaVarZzf = zzbch.zzar.zzf(zzarVar2);
            zzaVarZzf.zzbj(zzarVar);
            zzarVar = (zzbch.zzar) zzaVarZzf.zzbo();
        }
        this.zzv = zzarVar;
        this.zzo |= 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzaJ(zzbch$zza.zza zzaVar) {
        this.zzA = zzaVar.zza();
        this.zzo |= 128;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzaK(String str) {
        str.getClass();
        this.zzo |= 16;
        this.zzx = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzas(Iterable<? extends zzbch$zzd.zza> iterable) {
        zzaG();
        Iterator<? extends zzbch$zzd.zza> it = iterable.iterator();
        while (it.hasNext()) {
            this.zzC.zzi(it.next().zza());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzat(Iterable<? extends zzbch$zzd.zza> iterable) {
        zzaH();
        Iterator<? extends zzbch$zzd.zza> it = iterable.iterator();
        while (it.hasNext()) {
            this.zzB.zzi(it.next().zza());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzau(zzbch$zzd.zza zzaVar) {
        zzaVar.getClass();
        zzaG();
        this.zzC.zzi(zzaVar.zza());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzav(zzbch$zzd.zza zzaVar) {
        zzaVar.getClass();
        zzaH();
        this.zzB.zzi(zzaVar.zza());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcf(zzgxn zzgxnVar) {
        this.zzx = zzgxnVar.zzx();
        this.zzo |= 16;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcg(zzbch.zzab.zzc zzcVar) {
        this.zzz = zzcVar.zza();
        this.zzo |= 64;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzch(String str) {
        str.getClass();
        this.zzo |= 32;
        this.zzy = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzci(zzgxn zzgxnVar) {
        this.zzy = zzgxnVar.zzx();
        this.zzo |= 32;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcj(String str) {
        str.getClass();
        this.zzo |= 2;
        this.zzu = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzck(zzgxn zzgxnVar) {
        this.zzu = zzgxnVar.zzx();
        this.zzo |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcm(zzbch.zzar zzarVar) {
        zzarVar.getClass();
        this.zzv = zzarVar;
        this.zzo |= 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcn(zzbch$zzo.zzb zzbVar) {
        this.zzw = zzbVar.zza();
        this.zzo |= 8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzco(int i, zzbch$zzd.zza zzaVar) {
        zzaVar.getClass();
        zzaG();
        this.zzC.zze(i, zzaVar.zza());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcp(int i, zzbch$zzd.zza zzaVar) {
        zzaVar.getClass();
        zzaH();
        this.zzB.zze(i, zzaVar.zza());
    }

    public final Object zzdd(zzgyu zzgyuVar, Object obj, Object obj2) {
        int iOrdinal = zzgyuVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    if (iOrdinal != 4) {
                        if (iOrdinal != 5) {
                            if (iOrdinal == 6) {
                                zzhao<zzbch$zzr> zzgyqVar = zzn;
                                if (zzgyqVar == null) {
                                    synchronized (zzbch$zzr.class) {
                                        zzgyqVar = zzn;
                                        if (zzgyqVar == null) {
                                            zzgyqVar = new zzgyq<>(zzm);
                                            zzn = zzgyqVar;
                                        }
                                    }
                                }
                                return zzgyqVar;
                            }
                            throw null;
                        }
                        return zzm;
                    }
                    return new zza(null);
                }
                return new zzbch$zzr();
            }
            return zzgyv.zzbQ(zzm, "\u0004\n\u0000\u0001\u0007\u0010\n\u0000\u0002\u0000\u0007င\u0000\bဈ\u0001\tဉ\u0002\n᠌\u0003\u000bဈ\u0004\fဈ\u0005\r᠌\u0006\u000e᠌\u0007\u000fࠞ\u0010ࠞ", new Object[]{"zzo", "zzp", "zzu", "zzv", "zzw", zzbch$zzo.zzb.zze(), "zzx", "zzy", "zzz", zzbch.zzab.zzc.zze(), "zzA", zzbch$zza.zza.zze(), "zzB", zzbch$zzd.zza.zze(), "zzC", zzbch$zzd.zza.zze()});
        }
        return (byte) 1;
    }
}
