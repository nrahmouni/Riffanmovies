package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class zzbch$zzaf$zza extends zzgyv<zzbch$zzaf$zza, zza> implements zzbch$zzaf$zzb {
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
    public static final int zzl = 12;
    public static final int zzm = 13;
    private static final zzgze<zzbch.zzd.zza> zzn = new zzgze<zzbch.zzd.zza>() { // from class: com.google.android.gms.internal.ads.zzbch$zzaf$zza.1
        /* JADX INFO: renamed from: zza, reason: from bridge method before code generation */
        public zzbch.zzd.zza zzb(int i) {
            zzbch.zzd.zza zzaVarZzb = zzbch.zzd.zza.zzb(i);
            if (zzaVarZzb == null) {
                return zzbch.zzd.zza.zza;
            }
            return zzaVarZzb;
        }
    };
    private static final zzbch$zzaf$zza zzo;
    private static volatile zzhao<zzbch$zzaf$zza> zzp;
    private zzbch.zzab zzA;
    private int zzB;
    private int zzC;
    private int zzD;
    private int zzE;
    private int zzF;
    private int zzG;
    private long zzH;
    private int zzu;
    private long zzv;
    private int zzw;
    private long zzx;
    private long zzy;
    private zzgzd zzz = zzgyv.zzbG();

    /* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
    public final class zza extends zzgyp<zzbch$zzaf$zza, zza> implements zzbch$zzaf$zzb {
        public /* synthetic */ zza(zzbci zzbciVar) {
            this();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzaf$zzb
        public zzbch$zzaf$zzd zzR() {
            return ((zzbch$zzaf$zza) ((zzgyp) this).zza).zzR();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzaf$zzb
        public List<zzbch.zzd.zza> zzS() {
            return ((zzbch$zzaf$zza) ((zzgyp) this).zza).zzS();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzaf$zzb
        public boolean zzT() {
            return ((zzbch$zzaf$zza) ((zzgyp) this).zza).zzT();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzaf$zzb
        public boolean zzU() {
            return ((zzbch$zzaf$zza) ((zzgyp) this).zza).zzU();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzaf$zzb
        public boolean zzV() {
            return ((zzbch$zzaf$zza) ((zzgyp) this).zza).zzV();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzaf$zzb
        public boolean zzW() {
            return ((zzbch$zzaf$zza) ((zzgyp) this).zza).zzW();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzaf$zzb
        public boolean zzX() {
            return ((zzbch$zzaf$zza) ((zzgyp) this).zza).zzX();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzaf$zzb
        public boolean zzY() {
            return ((zzbch$zzaf$zza) ((zzgyp) this).zza).zzY();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzaf$zzb
        public boolean zzZ() {
            return ((zzbch$zzaf$zza) ((zzgyp) this).zza).zzZ();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzaf$zzb
        public int zza() {
            return ((zzbch$zzaf$zza) ((zzgyp) this).zza).zza();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzaf$zzb
        public boolean zzaa() {
            return ((zzbch$zzaf$zza) ((zzgyp) this).zza).zzaa();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzaf$zzb
        public boolean zzab() {
            return ((zzbch$zzaf$zza) ((zzgyp) this).zza).zzab();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzaf$zzb
        public boolean zzac() {
            return ((zzbch$zzaf$zza) ((zzgyp) this).zza).zzac();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzaf$zzb
        public boolean zzad() {
            return ((zzbch$zzaf$zza) ((zzgyp) this).zza).zzad();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzaf$zzb
        public boolean zzae() {
            return ((zzbch$zzaf$zza) ((zzgyp) this).zza).zzae();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzaf$zzb
        public int zzb() {
            return ((zzbch$zzaf$zza) ((zzgyp) this).zza).zzb();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzaf$zzb
        public long zzc() {
            return ((zzbch$zzaf$zza) ((zzgyp) this).zza).zzc();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzaf$zzb
        public long zzd() {
            return ((zzbch$zzaf$zza) ((zzgyp) this).zza).zzd();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzaf$zzb
        public long zze() {
            return ((zzbch$zzaf$zza) ((zzgyp) this).zza).zze();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzaf$zzb
        public long zzf() {
            return ((zzbch$zzaf$zza) ((zzgyp) this).zza).zzf();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzaf$zzb
        public zzbch.zzd.zza zzg(int i) {
            return ((zzbch$zzaf$zza) ((zzgyp) this).zza).zzg(i);
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzaf$zzb
        public zzbch.zzq zzh() {
            return ((zzbch$zzaf$zza) ((zzgyp) this).zza).zzh();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzaf$zzb
        public zzbch.zzq zzi() {
            return ((zzbch$zzaf$zza) ((zzgyp) this).zza).zzi();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzaf$zzb
        public zzbch.zzq zzj() {
            return ((zzbch$zzaf$zza) ((zzgyp) this).zza).zzj();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzaf$zzb
        public zzbch.zzq zzk() {
            return ((zzbch$zzaf$zza) ((zzgyp) this).zza).zzk();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzaf$zzb
        public zzbch.zzq zzl() {
            return ((zzbch$zzaf$zza) ((zzgyp) this).zza).zzl();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzaf$zzb
        public zzbch.zzab zzm() {
            return ((zzbch$zzaf$zza) ((zzgyp) this).zza).zzm();
        }

        private zza() {
            super(zzbch$zzaf$zza.zzo);
        }

        public zza zzA() {
            zzbu();
            ((zzbch$zzaf$zza) ((zzgyp) this).zza).zzaI();
            return this;
        }

        public zza zzB() {
            zzbu();
            ((zzbch$zzaf$zza) ((zzgyp) this).zza).zzaJ();
            return this;
        }

        public zza zzC(zzbch.zzab zzabVar) {
            zzbu();
            ((zzbch$zzaf$zza) ((zzgyp) this).zza).zzcf(zzabVar);
            return this;
        }

        public zza zzD(zzbch.zzq zzqVar) {
            zzbu();
            ((zzbch$zzaf$zza) ((zzgyp) this).zza).zzcg(zzqVar);
            return this;
        }

        public zza zzE(zzbch.zzq zzqVar) {
            zzbu();
            ((zzbch$zzaf$zza) ((zzgyp) this).zza).zzch(zzqVar);
            return this;
        }

        public zza zzF(int i, zzbch.zzd.zza zzaVar) {
            zzbu();
            ((zzbch$zzaf$zza) ((zzgyp) this).zza).zzci(i, zzaVar);
            return this;
        }

        public zza zzG(int i) {
            zzbu();
            ((zzbch$zzaf$zza) ((zzgyp) this).zza).zzcj(i);
            return this;
        }

        public zza zzH(zzbch$zzaf$zzd zzbch_zzaf_zzd) {
            zzbu();
            ((zzbch$zzaf$zza) ((zzgyp) this).zza).zzck(zzbch_zzaf_zzd);
            return this;
        }

        public zza zzI(zzbch.zzab.zza zzaVar) {
            zzbu();
            ((zzbch$zzaf$zza) ((zzgyp) this).zza).zzcl((zzbch.zzab) zzaVar.zzbn());
            return this;
        }

        public zza zzJ(zzbch.zzab zzabVar) {
            zzbu();
            ((zzbch$zzaf$zza) ((zzgyp) this).zza).zzcl(zzabVar);
            return this;
        }

        public zza zzK(zzbch.zzq zzqVar) {
            zzbu();
            ((zzbch$zzaf$zza) ((zzgyp) this).zza).zzcm(zzqVar);
            return this;
        }

        public zza zzL(long j) {
            zzbu();
            ((zzbch$zzaf$zza) ((zzgyp) this).zza).zzcn(j);
            return this;
        }

        public zza zzM(long j) {
            zzbu();
            ((zzbch$zzaf$zza) ((zzgyp) this).zza).zzco(j);
            return this;
        }

        public zza zzN(zzbch.zzq zzqVar) {
            zzbu();
            ((zzbch$zzaf$zza) ((zzgyp) this).zza).zzcp(zzqVar);
            return this;
        }

        public zza zzO(long j) {
            zzbu();
            ((zzbch$zzaf$zza) ((zzgyp) this).zza).zzcq(j);
            return this;
        }

        public zza zzP(long j) {
            zzbu();
            ((zzbch$zzaf$zza) ((zzgyp) this).zza).zzcr(j);
            return this;
        }

        public zza zzQ(zzbch.zzq zzqVar) {
            zzbu();
            ((zzbch$zzaf$zza) ((zzgyp) this).zza).zzcs(zzqVar);
            return this;
        }

        public zza zzn(Iterable<? extends zzbch.zzd.zza> iterable) {
            zzbu();
            ((zzbch$zzaf$zza) ((zzgyp) this).zza).zzav(iterable);
            return this;
        }

        public zza zzo(zzbch.zzd.zza zzaVar) {
            zzbu();
            ((zzbch$zzaf$zza) ((zzgyp) this).zza).zzaw(zzaVar);
            return this;
        }

        public zza zzp() {
            zzbu();
            ((zzbch$zzaf$zza) ((zzgyp) this).zza).zzax();
            return this;
        }

        public zza zzq() {
            zzbu();
            ((zzbch$zzaf$zza) ((zzgyp) this).zza).zzay();
            return this;
        }

        public zza zzr() {
            zzbu();
            ((zzbch$zzaf$zza) ((zzgyp) this).zza).zzaz();
            return this;
        }

        public zza zzs() {
            zzbu();
            ((zzbch$zzaf$zza) ((zzgyp) this).zza).zzaA();
            return this;
        }

        public zza zzt() {
            zzbu();
            ((zzbch$zzaf$zza) ((zzgyp) this).zza).zzaB();
            return this;
        }

        public zza zzu() {
            zzbu();
            ((zzbch$zzaf$zza) ((zzgyp) this).zza).zzaC();
            return this;
        }

        public zza zzv() {
            zzbu();
            ((zzbch$zzaf$zza) ((zzgyp) this).zza).zzaD();
            return this;
        }

        public zza zzw() {
            zzbu();
            ((zzbch$zzaf$zza) ((zzgyp) this).zza).zzaE();
            return this;
        }

        public zza zzx() {
            zzbu();
            ((zzbch$zzaf$zza) ((zzgyp) this).zza).zzaF();
            return this;
        }

        public zza zzy() {
            zzbu();
            ((zzbch$zzaf$zza) ((zzgyp) this).zza).zzaG();
            return this;
        }

        public zza zzz() {
            zzbu();
            ((zzbch$zzaf$zza) ((zzgyp) this).zza).zzaH();
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzaA() {
        this.zzu &= -257;
        this.zzE = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzaB() {
        this.zzu &= -1025;
        this.zzG = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzaC() {
        this.zzA = null;
        this.zzu &= -17;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzaD() {
        this.zzu &= -513;
        this.zzF = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzaE() {
        this.zzu &= -9;
        this.zzy = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzaF() {
        this.zzu &= -5;
        this.zzx = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzaG() {
        this.zzu &= -3;
        this.zzw = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzaH() {
        this.zzu &= -2;
        this.zzv = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzaI() {
        this.zzu &= -2049;
        this.zzH = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzaJ() {
        this.zzu &= -33;
        this.zzB = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzax() {
        this.zzu &= -65;
        this.zzC = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzay() {
        this.zzu &= -129;
        this.zzD = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcj(int i) {
        this.zzu |= 256;
        this.zzE = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcn(long j) {
        this.zzu |= 8;
        this.zzy = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzco(long j) {
        this.zzu |= 4;
        this.zzx = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcq(long j) {
        this.zzu |= 1;
        this.zzv = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcr(long j) {
        this.zzu |= 2048;
        this.zzH = j;
    }

    public static zzbch$zzaf$zza zzq() {
        return zzo;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzaf$zzb
    public boolean zzT() {
        return (this.zzu & 64) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzaf$zzb
    public boolean zzU() {
        return (this.zzu & 128) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzaf$zzb
    public boolean zzV() {
        return (this.zzu & 256) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzaf$zzb
    public boolean zzW() {
        return (this.zzu & 1024) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzaf$zzb
    public boolean zzX() {
        return (this.zzu & 16) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzaf$zzb
    public boolean zzY() {
        return (this.zzu & 512) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzaf$zzb
    public boolean zzZ() {
        return (this.zzu & 8) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzaf$zzb
    public boolean zzaa() {
        return (this.zzu & 4) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzaf$zzb
    public boolean zzab() {
        return (this.zzu & 2) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzaf$zzb
    public boolean zzac() {
        return (this.zzu & 1) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzaf$zzb
    public boolean zzad() {
        return (this.zzu & 2048) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzaf$zzb
    public boolean zzae() {
        return (this.zzu & 32) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzaf$zzb
    public int zzb() {
        return this.zzE;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzaf$zzb
    public long zzc() {
        return this.zzy;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzaf$zzb
    public long zzd() {
        return this.zzx;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzaf$zzb
    public long zze() {
        return this.zzv;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzaf$zzb
    public long zzf() {
        return this.zzH;
    }

    static {
        zzbch$zzaf$zza zzbch_zzaf_zza = new zzbch$zzaf$zza();
        zzo = zzbch_zzaf_zza;
        zzgyv.zzbZ(zzbch$zzaf$zza.class, zzbch_zzaf_zza);
    }

    public static zzbch$zzaf$zza zzA(InputStream inputStream, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzaf$zza) zzgyv.zzbu(zzo, inputStream, zzgyfVar);
    }

    public static zzbch$zzaf$zza zzB(ByteBuffer byteBuffer, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzaf$zza) zzgyv.zzbv(zzo, byteBuffer, zzgyfVar);
    }

    public static zzbch$zzaf$zza zzC(byte[] bArr, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzaf$zza) zzgyv.zzbx(zzo, bArr, zzgyfVar);
    }

    public static zzhao<zzbch$zzaf$zza> zzD() {
        return zzo.zzbN();
    }

    private void zzaK() {
        zzgzd zzgzdVar = this.zzz;
        if (zzgzdVar.zzc()) {
            return;
        }
        this.zzz = zzgyv.zzbH(zzgzdVar);
    }

    public static zza zzn() {
        return (zza) zzo.zzaZ();
    }

    public static zza zzo(zzbch$zzaf$zza zzbch_zzaf_zza) {
        return (zza) zzo.zzba(zzbch_zzaf_zza);
    }

    public static zzbch$zzaf$zza zzr(InputStream inputStream) throws IOException {
        return (zzbch$zzaf$zza) zzgyv.zzbk(zzo, inputStream);
    }

    public static zzbch$zzaf$zza zzs(InputStream inputStream, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzaf$zza) zzgyv.zzbl(zzo, inputStream, zzgyfVar);
    }

    public static zzbch$zzaf$zza zzt(zzgxn zzgxnVar) throws zzgzk {
        return (zzbch$zzaf$zza) zzgyv.zzbm(zzo, zzgxnVar);
    }

    public static zzbch$zzaf$zza zzu(zzgxt zzgxtVar) throws IOException {
        return (zzbch$zzaf$zza) zzgyv.zzbn(zzo, zzgxtVar);
    }

    public static zzbch$zzaf$zza zzv(InputStream inputStream) throws IOException {
        return (zzbch$zzaf$zza) zzgyv.zzbo(zzo, inputStream);
    }

    public static zzbch$zzaf$zza zzw(ByteBuffer byteBuffer) throws zzgzk {
        return (zzbch$zzaf$zza) zzgyv.zzbp(zzo, byteBuffer);
    }

    public static zzbch$zzaf$zza zzx(byte[] bArr) throws zzgzk {
        return (zzbch$zzaf$zza) zzgyv.zzbq(zzo, bArr);
    }

    public static zzbch$zzaf$zza zzy(zzgxn zzgxnVar, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzaf$zza) zzgyv.zzbr(zzo, zzgxnVar, zzgyfVar);
    }

    public static zzbch$zzaf$zza zzz(zzgxt zzgxtVar, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzaf$zza) zzgyv.zzbs(zzo, zzgxtVar, zzgyfVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzaf$zzb
    public zzbch$zzaf$zzd zzR() {
        zzbch$zzaf$zzd zzbch_zzaf_zzdZzb = zzbch$zzaf$zzd.zzb(this.zzG);
        return zzbch_zzaf_zzdZzb == null ? zzbch$zzaf$zzd.UNSPECIFIED : zzbch_zzaf_zzdZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzaf$zzb
    public List<zzbch.zzd.zza> zzS() {
        return new zzgzf(this.zzz, zzn);
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzaf$zzb
    public int zza() {
        return this.zzz.size();
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzaf$zzb
    public zzbch.zzd.zza zzg(int i) {
        zzbch.zzd.zza zzaVarZzb = zzbch.zzd.zza.zzb(this.zzz.zzd(i));
        return zzaVarZzb == null ? zzbch.zzd.zza.zza : zzaVarZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzaf$zzb
    public zzbch.zzq zzh() {
        zzbch.zzq zzqVarZzb = zzbch.zzq.zzb(this.zzC);
        return zzqVarZzb == null ? zzbch.zzq.zza : zzqVarZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzaf$zzb
    public zzbch.zzq zzi() {
        zzbch.zzq zzqVarZzb = zzbch.zzq.zzb(this.zzD);
        return zzqVarZzb == null ? zzbch.zzq.zza : zzqVarZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzaf$zzb
    public zzbch.zzq zzj() {
        zzbch.zzq zzqVarZzb = zzbch.zzq.zzb(this.zzF);
        return zzqVarZzb == null ? zzbch.zzq.zza : zzqVarZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzaf$zzb
    public zzbch.zzq zzk() {
        zzbch.zzq zzqVarZzb = zzbch.zzq.zzb(this.zzw);
        return zzqVarZzb == null ? zzbch.zzq.zza : zzqVarZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzaf$zzb
    public zzbch.zzq zzl() {
        zzbch.zzq zzqVarZzb = zzbch.zzq.zzb(this.zzB);
        return zzqVarZzb == null ? zzbch.zzq.zza : zzqVarZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzaf$zzb
    public zzbch.zzab zzm() {
        zzbch.zzab zzabVar = this.zzA;
        return zzabVar == null ? zzbch.zzab.zzd() : zzabVar;
    }

    private zzbch$zzaf$zza() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzav(Iterable<? extends zzbch.zzd.zza> iterable) {
        zzaK();
        Iterator<? extends zzbch.zzd.zza> it = iterable.iterator();
        while (it.hasNext()) {
            this.zzz.zzi(it.next().zza());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzaw(zzbch.zzd.zza zzaVar) {
        zzaVar.getClass();
        zzaK();
        this.zzz.zzi(zzaVar.zza());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzaz() {
        this.zzz = zzgyv.zzbG();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcf(zzbch.zzab zzabVar) {
        zzabVar.getClass();
        zzbch.zzab zzabVar2 = this.zzA;
        if (zzabVar2 != null && zzabVar2 != zzbch.zzab.zzd()) {
            zzbch.zzab.zza zzaVarZzb = zzbch.zzab.zzb(zzabVar2);
            zzaVarZzb.zzbj(zzabVar);
            zzabVar = (zzbch.zzab) zzaVarZzb.zzbo();
        }
        this.zzA = zzabVar;
        this.zzu |= 16;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcg(zzbch.zzq zzqVar) {
        this.zzC = zzqVar.zza();
        this.zzu |= 64;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzch(zzbch.zzq zzqVar) {
        this.zzD = zzqVar.zza();
        this.zzu |= 128;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzci(int i, zzbch.zzd.zza zzaVar) {
        zzaVar.getClass();
        zzaK();
        this.zzz.zze(i, zzaVar.zza());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzck(zzbch$zzaf$zzd zzbch_zzaf_zzd) {
        this.zzG = zzbch_zzaf_zzd.zza();
        this.zzu |= 1024;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcl(zzbch.zzab zzabVar) {
        zzabVar.getClass();
        this.zzA = zzabVar;
        this.zzu |= 16;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcm(zzbch.zzq zzqVar) {
        this.zzF = zzqVar.zza();
        this.zzu |= 512;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcp(zzbch.zzq zzqVar) {
        this.zzw = zzqVar.zza();
        this.zzu |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcs(zzbch.zzq zzqVar) {
        this.zzB = zzqVar.zza();
        this.zzu |= 32;
    }

    public final Object zzdd(zzgyu zzgyuVar, Object obj, Object obj2) {
        int iOrdinal = zzgyuVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    zzbci zzbciVar = null;
                    if (iOrdinal != 4) {
                        if (iOrdinal != 5) {
                            if (iOrdinal == 6) {
                                zzhao<zzbch$zzaf$zza> zzgyqVar = zzp;
                                if (zzgyqVar == null) {
                                    synchronized (zzbch$zzaf$zza.class) {
                                        zzgyqVar = zzp;
                                        if (zzgyqVar == null) {
                                            zzgyqVar = new zzgyq<>(zzo);
                                            zzp = zzgyqVar;
                                        }
                                    }
                                }
                                return zzgyqVar;
                            }
                            throw null;
                        }
                        return zzo;
                    }
                    return new zza(zzbciVar);
                }
                return new zzbch$zzaf$zza();
            }
            return zzgyv.zzbQ(zzo, "\u0004\r\u0000\u0001\u0001\r\r\u0000\u0001\u0000\u0001ဂ\u0000\u0002᠌\u0001\u0003ဂ\u0002\u0004ဂ\u0003\u0005ࠞ\u0006ဉ\u0004\u0007᠌\u0005\b᠌\u0006\t᠌\u0007\nင\b\u000b᠌\t\f᠌\n\rဂ\u000b", new Object[]{"zzu", "zzv", "zzw", zzbch.zzq.zze(), "zzx", "zzy", "zzz", zzbch.zzd.zza.zze(), "zzA", "zzB", zzbch.zzq.zze(), "zzC", zzbch.zzq.zze(), "zzD", zzbch.zzq.zze(), "zzE", "zzF", zzbch.zzq.zze(), "zzG", zzbch$zzaf$zzd.zze(), "zzH"});
        }
        return (byte) 1;
    }
}
