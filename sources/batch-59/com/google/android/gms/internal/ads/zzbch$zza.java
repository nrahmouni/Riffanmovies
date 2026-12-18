package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzbch$zza extends zzgyv<zzbch$zza, zzb> implements zzbch$zzf {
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
    public static final int zzk = 17;
    private static final zzbch$zza zzl;
    private static volatile zzhao<zzbch$zza> zzm;
    private zzbch$zzx zzA;
    private zzbch$zzz zzB;
    private int zzn;
    private int zzo;
    private zzbch$zzg zzu;
    private zzbch$zzi zzv;
    private zzbch$zzk zzx;
    private zzbch.zzah zzy;
    private zzbch.zzac zzz;
    private int zzp = 1000;
    private zzgzh<zzbch$zzd> zzw = zzgyv.zzbK();
    private zzgzh<zzbch.zzat> zzC = zzgyv.zzbK();

    /* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
    public final class zzb extends zzgyp<zzbch$zza, zzb> implements zzbch$zzf {
        public /* synthetic */ zzb(zzbci zzbciVar) {
            this();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzf
        public int zza() {
            return ((zzbch$zza) ((zzgyp) this).zza).zza();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzf
        public zzbch$zzd zzab(int i) {
            return ((zzbch$zza) ((zzgyp) this).zza).zzab(i);
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzf
        public zzbch$zzg zzac() {
            return ((zzbch$zza) ((zzgyp) this).zza).zzac();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzf
        public zzbch$zzi zzad() {
            return ((zzbch$zza) ((zzgyp) this).zza).zzad();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzf
        public zzbch$zzk zzae() {
            return ((zzbch$zza) ((zzgyp) this).zza).zzae();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzf
        public zzbch.zzq zzaf() {
            return ((zzbch$zza) ((zzgyp) this).zza).zzaf();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzf
        public zzbch$zzx zzag() {
            return ((zzbch$zza) ((zzgyp) this).zza).zzag();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzf
        public zzbch$zzz zzah() {
            return ((zzbch$zza) ((zzgyp) this).zza).zzah();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzf
        public zzbch.zzac zzai() {
            return ((zzbch$zza) ((zzgyp) this).zza).zzai();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzf
        public zzbch.zzah zzaj() {
            return ((zzbch$zza) ((zzgyp) this).zza).zzaj();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzf
        public zzbch.zzat zzak(int i) {
            return ((zzbch$zza) ((zzgyp) this).zza).zzak(i);
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzf
        public List<zzbch$zzd> zzal() {
            return Collections.unmodifiableList(((zzbch$zza) ((zzgyp) this).zza).zzal());
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzf
        public List<zzbch.zzat> zzam() {
            return Collections.unmodifiableList(((zzbch$zza) ((zzgyp) this).zza).zzam());
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzf
        public boolean zzan() {
            return ((zzbch$zza) ((zzgyp) this).zza).zzan();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzf
        public boolean zzao() {
            return ((zzbch$zza) ((zzgyp) this).zza).zzao();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzf
        public boolean zzap() {
            return ((zzbch$zza) ((zzgyp) this).zza).zzap();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzf
        public boolean zzaq() {
            return ((zzbch$zza) ((zzgyp) this).zza).zzaq();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzf
        public boolean zzar() {
            return ((zzbch$zza) ((zzgyp) this).zza).zzar();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzf
        public boolean zzas() {
            return ((zzbch$zza) ((zzgyp) this).zza).zzas();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzf
        public boolean zzat() {
            return ((zzbch$zza) ((zzgyp) this).zza).zzat();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzf
        public boolean zzau() {
            return ((zzbch$zza) ((zzgyp) this).zza).zzau();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzf
        public boolean zzav() {
            return ((zzbch$zza) ((zzgyp) this).zza).zzav();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzf
        public int zzb() {
            return ((zzbch$zza) ((zzgyp) this).zza).zzb();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzf
        public zza zzc() {
            return ((zzbch$zza) ((zzgyp) this).zza).zzc();
        }

        private zzb() {
            super(zzbch$zza.zzl);
        }

        public zzb zzA(zzbch.zzac zzacVar) {
            zzbu();
            ((zzbch$zza) ((zzgyp) this).zza).zzcu(zzacVar);
            return this;
        }

        public zzb zzB(zzbch$zzg zzbch_zzg) {
            zzbu();
            ((zzbch$zza) ((zzgyp) this).zza).zzcv(zzbch_zzg);
            return this;
        }

        public zzb zzC(zzbch$zzi zzbch_zzi) {
            zzbu();
            ((zzbch$zza) ((zzgyp) this).zza).zzcw(zzbch_zzi);
            return this;
        }

        public zzb zzD(zzbch.zzah zzahVar) {
            zzbu();
            ((zzbch$zza) ((zzgyp) this).zza).zzcx(zzahVar);
            return this;
        }

        public zzb zzE(zzbch$zzk zzbch_zzk) {
            zzbu();
            ((zzbch$zza) ((zzgyp) this).zza).zzcy(zzbch_zzk);
            return this;
        }

        public zzb zzF(int i) {
            zzbu();
            ((zzbch$zza) ((zzgyp) this).zza).zzcz(i);
            return this;
        }

        public zzb zzG(int i) {
            zzbu();
            ((zzbch$zza) ((zzgyp) this).zza).zzcA(i);
            return this;
        }

        public zzb zzH(zza zzaVar) {
            zzbu();
            ((zzbch$zza) ((zzgyp) this).zza).zzcB(zzaVar);
            return this;
        }

        public zzb zzI(zzbch$zzx.zza zzaVar) {
            zzbu();
            ((zzbch$zza) ((zzgyp) this).zza).zzcC((zzbch$zzx) zzaVar.zzbn());
            return this;
        }

        public zzb zzJ(zzbch$zzx zzbch_zzx) {
            zzbu();
            ((zzbch$zza) ((zzgyp) this).zza).zzcC(zzbch_zzx);
            return this;
        }

        public zzb zzK(zzbch.zzq zzqVar) {
            zzbu();
            ((zzbch$zza) ((zzgyp) this).zza).zzcD(zzqVar);
            return this;
        }

        public zzb zzL(zzbch$zzz.zza zzaVar) {
            zzbu();
            ((zzbch$zza) ((zzgyp) this).zza).zzcE((zzbch$zzz) zzaVar.zzbn());
            return this;
        }

        public zzb zzM(zzbch$zzz zzbch_zzz) {
            zzbu();
            ((zzbch$zza) ((zzgyp) this).zza).zzcE(zzbch_zzz);
            return this;
        }

        public zzb zzN(zzbch.zzac.zza zzaVar) {
            zzbu();
            ((zzbch$zza) ((zzgyp) this).zza).zzcF((zzbch.zzac) zzaVar.zzbn());
            return this;
        }

        public zzb zzO(zzbch.zzac zzacVar) {
            zzbu();
            ((zzbch$zza) ((zzgyp) this).zza).zzcF(zzacVar);
            return this;
        }

        public zzb zzP(int i, zzbch$zzd.zzb zzbVar) {
            zzbu();
            ((zzbch$zza) ((zzgyp) this).zza).zzcG(i, (zzbch$zzd) zzbVar.zzbn());
            return this;
        }

        public zzb zzQ(int i, zzbch$zzd zzbch_zzd) {
            zzbu();
            ((zzbch$zza) ((zzgyp) this).zza).zzcG(i, zzbch_zzd);
            return this;
        }

        public zzb zzR(zzbch$zzg.zza zzaVar) {
            zzbu();
            ((zzbch$zza) ((zzgyp) this).zza).zzcH((zzbch$zzg) zzaVar.zzbn());
            return this;
        }

        public zzb zzS(zzbch$zzg zzbch_zzg) {
            zzbu();
            ((zzbch$zza) ((zzgyp) this).zza).zzcH(zzbch_zzg);
            return this;
        }

        public zzb zzT(zzbch$zzi.zza zzaVar) {
            zzbu();
            ((zzbch$zza) ((zzgyp) this).zza).zzcI((zzbch$zzi) zzaVar.zzbn());
            return this;
        }

        public zzb zzU(zzbch$zzi zzbch_zzi) {
            zzbu();
            ((zzbch$zza) ((zzgyp) this).zza).zzcI(zzbch_zzi);
            return this;
        }

        public zzb zzV(zzbch.zzah.zza zzaVar) {
            zzbu();
            ((zzbch$zza) ((zzgyp) this).zza).zzcJ((zzbch.zzah) zzaVar.zzbn());
            return this;
        }

        public zzb zzW(zzbch.zzah zzahVar) {
            zzbu();
            ((zzbch$zza) ((zzgyp) this).zza).zzcJ(zzahVar);
            return this;
        }

        public zzb zzX(zzbch$zzk.zza zzaVar) {
            zzbu();
            ((zzbch$zza) ((zzgyp) this).zza).zzcK((zzbch$zzk) zzaVar.zzbn());
            return this;
        }

        public zzb zzY(zzbch$zzk zzbch_zzk) {
            zzbu();
            ((zzbch$zza) ((zzgyp) this).zza).zzcK(zzbch_zzk);
            return this;
        }

        public zzb zzZ(int i, zzbch.zzat.zza zzaVar) {
            zzbu();
            ((zzbch$zza) ((zzgyp) this).zza).zzcL(i, (zzbch.zzat) zzaVar.zzbn());
            return this;
        }

        public zzb zzaa(int i, zzbch.zzat zzatVar) {
            zzbu();
            ((zzbch$zza) ((zzgyp) this).zza).zzcL(i, zzatVar);
            return this;
        }

        public zzb zzd(Iterable<? extends zzbch$zzd> iterable) {
            zzbu();
            ((zzbch$zza) ((zzgyp) this).zza).zzaF(iterable);
            return this;
        }

        public zzb zze(Iterable<? extends zzbch.zzat> iterable) {
            zzbu();
            ((zzbch$zza) ((zzgyp) this).zza).zzaG(iterable);
            return this;
        }

        public zzb zzf(zzbch$zzd.zzb zzbVar) {
            zzbu();
            ((zzbch$zza) ((zzgyp) this).zza).zzaH((zzbch$zzd) zzbVar.zzbn());
            return this;
        }

        public zzb zzg(zzbch$zzd zzbch_zzd) {
            zzbu();
            ((zzbch$zza) ((zzgyp) this).zza).zzaH(zzbch_zzd);
            return this;
        }

        public zzb zzh(int i, zzbch$zzd.zzb zzbVar) {
            zzbu();
            ((zzbch$zza) ((zzgyp) this).zza).zzaI(i, (zzbch$zzd) zzbVar.zzbn());
            return this;
        }

        public zzb zzi(int i, zzbch$zzd zzbch_zzd) {
            zzbu();
            ((zzbch$zza) ((zzgyp) this).zza).zzaI(i, zzbch_zzd);
            return this;
        }

        public zzb zzj(zzbch.zzat.zza zzaVar) {
            zzbu();
            ((zzbch$zza) ((zzgyp) this).zza).zzaJ((zzbch.zzat) zzaVar.zzbn());
            return this;
        }

        public zzb zzk(zzbch.zzat zzatVar) {
            zzbu();
            ((zzbch$zza) ((zzgyp) this).zza).zzaJ(zzatVar);
            return this;
        }

        public zzb zzl(int i, zzbch.zzat.zza zzaVar) {
            zzbu();
            ((zzbch$zza) ((zzgyp) this).zza).zzaK(i, (zzbch.zzat) zzaVar.zzbn());
            return this;
        }

        public zzb zzm(int i, zzbch.zzat zzatVar) {
            zzbu();
            ((zzbch$zza) ((zzgyp) this).zza).zzaK(i, zzatVar);
            return this;
        }

        public zzb zzn() {
            zzbu();
            ((zzbch$zza) ((zzgyp) this).zza).zzcf();
            return this;
        }

        public zzb zzo() {
            zzbu();
            ((zzbch$zza) ((zzgyp) this).zza).zzcg();
            return this;
        }

        public zzb zzp() {
            zzbu();
            ((zzbch$zza) ((zzgyp) this).zza).zzch();
            return this;
        }

        public zzb zzq() {
            zzbu();
            ((zzbch$zza) ((zzgyp) this).zza).zzci();
            return this;
        }

        public zzb zzr() {
            zzbu();
            ((zzbch$zza) ((zzgyp) this).zza).zzcj();
            return this;
        }

        public zzb zzs() {
            zzbu();
            ((zzbch$zza) ((zzgyp) this).zza).zzck();
            return this;
        }

        public zzb zzt() {
            zzbu();
            ((zzbch$zza) ((zzgyp) this).zza).zzcl();
            return this;
        }

        public zzb zzu() {
            zzbu();
            ((zzbch$zza) ((zzgyp) this).zza).zzcm();
            return this;
        }

        public zzb zzv() {
            zzbu();
            ((zzbch$zza) ((zzgyp) this).zza).zzcn();
            return this;
        }

        public zzb zzw() {
            zzbu();
            ((zzbch$zza) ((zzgyp) this).zza).zzco();
            return this;
        }

        public zzb zzx() {
            zzbu();
            ((zzbch$zza) ((zzgyp) this).zza).zzcp();
            return this;
        }

        public zzb zzy(zzbch$zzx zzbch_zzx) {
            zzbu();
            ((zzbch$zza) ((zzgyp) this).zza).zzcs(zzbch_zzx);
            return this;
        }

        public zzb zzz(zzbch$zzz zzbch_zzz) {
            zzbu();
            ((zzbch$zza) ((zzgyp) this).zza).zzct(zzbch_zzz);
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcf() {
        this.zzn &= -2;
        this.zzo = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcg() {
        this.zzA = null;
        this.zzn &= -129;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzch() {
        this.zzn &= -3;
        this.zzp = 1000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzci() {
        this.zzB = null;
        this.zzn &= -257;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcj() {
        this.zzz = null;
        this.zzn &= -65;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcl() {
        this.zzu = null;
        this.zzn &= -5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcm() {
        this.zzv = null;
        this.zzn &= -9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcn() {
        this.zzy = null;
        this.zzn &= -33;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzco() {
        this.zzx = null;
        this.zzn &= -17;
    }

    public static zzbch$zza zzh() {
        return zzl;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzf
    public List<zzbch$zzd> zzal() {
        return this.zzw;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzf
    public List<zzbch.zzat> zzam() {
        return this.zzC;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzf
    public boolean zzan() {
        return (this.zzn & 1) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzf
    public boolean zzao() {
        return (this.zzn & 128) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzf
    public boolean zzap() {
        return (this.zzn & 2) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzf
    public boolean zzaq() {
        return (this.zzn & 256) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzf
    public boolean zzar() {
        return (this.zzn & 64) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzf
    public boolean zzas() {
        return (this.zzn & 4) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzf
    public boolean zzat() {
        return (this.zzn & 8) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzf
    public boolean zzau() {
        return (this.zzn & 32) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzf
    public boolean zzav() {
        return (this.zzn & 16) != 0;
    }

    public List<? extends zzbch$zze> zzx() {
        return this.zzw;
    }

    public List<? extends zzbch.zzbi> zzy() {
        return this.zzC;
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
    public enum zza implements zzgyz {
        AD_INITIATER_UNSPECIFIED(0),
        BANNER(1),
        DFP_BANNER(2),
        INTERSTITIAL(3),
        DFP_INTERSTITIAL(4),
        NATIVE_EXPRESS(5),
        AD_LOADER(6),
        REWARD_BASED_VIDEO_AD(7),
        BANNER_SEARCH_ADS(8),
        GOOGLE_MOBILE_ADS_SDK_ADAPTER(9),
        APP_OPEN(10),
        REWARDED_INTERSTITIAL(11);

        public static final int zzm = 0;
        public static final int zzn = 1;
        public static final int zzo = 2;
        public static final int zzp = 3;
        public static final int zzq = 4;
        public static final int zzr = 5;
        public static final int zzs = 6;
        public static final int zzt = 7;
        public static final int zzu = 8;
        public static final int zzv = 9;
        public static final int zzw = 10;
        public static final int zzx = 11;
        private static final zzgza<zza> zzy = new zzgza<zza>() { // from class: com.google.android.gms.internal.ads.zzbch.zza.zza.1
            /* JADX INFO: renamed from: zza, reason: from bridge method before code generation */
            public zza zzb(int i) {
                return zza.zzb(i);
            }
        };
        private final int zzA;

        public static zza zzb(int i) {
            switch (i) {
                case 0:
                    return AD_INITIATER_UNSPECIFIED;
                case 1:
                    return BANNER;
                case 2:
                    return DFP_BANNER;
                case 3:
                    return INTERSTITIAL;
                case 4:
                    return DFP_INTERSTITIAL;
                case 5:
                    return NATIVE_EXPRESS;
                case 6:
                    return AD_LOADER;
                case 7:
                    return REWARD_BASED_VIDEO_AD;
                case 8:
                    return BANNER_SEARCH_ADS;
                case 9:
                    return GOOGLE_MOBILE_ADS_SDK_ADAPTER;
                case 10:
                    return APP_OPEN;
                case 11:
                    return REWARDED_INTERSTITIAL;
                default:
                    return null;
            }
        }

        public static zzgza<zza> zzd() {
            return zzy;
        }

        public static zzgzb zze() {
            return zza.zza;
        }

        @Override // java.lang.Enum
        public final String toString() {
            return Integer.toString(this.zzA);
        }

        public final int zza() {
            return this.zzA;
        }

        zza(int i) {
            this.zzA = i;
        }
    }

    static {
        zzbch$zza zzbch_zza = new zzbch$zza();
        zzl = zzbch_zza;
        zzgyv.zzbZ(zzbch$zza.class, zzbch_zza);
    }

    private void zzcq() {
        zzgzh<zzbch$zzd> zzgzhVar = this.zzw;
        if (zzgzhVar.zzc()) {
            return;
        }
        this.zzw = zzgyv.zzbL(zzgzhVar);
    }

    private void zzcr() {
        zzgzh<zzbch.zzat> zzgzhVar = this.zzC;
        if (zzgzhVar.zzc()) {
            return;
        }
        this.zzC = zzgyv.zzbL(zzgzhVar);
    }

    public static zzb zzd() {
        return (zzb) zzl.zzaZ();
    }

    public static zzb zzf(zzbch$zza zzbch_zza) {
        return (zzb) zzl.zzba(zzbch_zza);
    }

    public static zzbch$zza zzi(InputStream inputStream) throws IOException {
        return (zzbch$zza) zzgyv.zzbk(zzl, inputStream);
    }

    public static zzbch$zza zzj(InputStream inputStream, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zza) zzgyv.zzbl(zzl, inputStream, zzgyfVar);
    }

    public static zzbch$zza zzk(zzgxn zzgxnVar) throws zzgzk {
        return (zzbch$zza) zzgyv.zzbm(zzl, zzgxnVar);
    }

    public static zzbch$zza zzl(zzgxt zzgxtVar) throws IOException {
        return (zzbch$zza) zzgyv.zzbn(zzl, zzgxtVar);
    }

    public static zzbch$zza zzm(InputStream inputStream) throws IOException {
        return (zzbch$zza) zzgyv.zzbo(zzl, inputStream);
    }

    public static zzbch$zza zzn(ByteBuffer byteBuffer) throws zzgzk {
        return (zzbch$zza) zzgyv.zzbp(zzl, byteBuffer);
    }

    public static zzbch$zza zzo(byte[] bArr) throws zzgzk {
        return (zzbch$zza) zzgyv.zzbq(zzl, bArr);
    }

    public static zzbch$zza zzp(zzgxn zzgxnVar, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zza) zzgyv.zzbr(zzl, zzgxnVar, zzgyfVar);
    }

    public static zzbch$zza zzq(zzgxt zzgxtVar, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zza) zzgyv.zzbs(zzl, zzgxtVar, zzgyfVar);
    }

    public static zzbch$zza zzr(InputStream inputStream, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zza) zzgyv.zzbu(zzl, inputStream, zzgyfVar);
    }

    public static zzbch$zza zzs(ByteBuffer byteBuffer, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zza) zzgyv.zzbv(zzl, byteBuffer, zzgyfVar);
    }

    public static zzbch$zza zzt(byte[] bArr, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zza) zzgyv.zzbx(zzl, bArr, zzgyfVar);
    }

    public static zzhao<zzbch$zza> zzw() {
        return zzl.zzbN();
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzf
    public int zza() {
        return this.zzw.size();
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzf
    public zzbch$zzd zzab(int i) {
        return (zzbch$zzd) this.zzw.get(i);
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzf
    public zzbch$zzg zzac() {
        zzbch$zzg zzbch_zzg = this.zzu;
        return zzbch_zzg == null ? zzbch$zzg.zzh() : zzbch_zzg;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzf
    public zzbch$zzi zzad() {
        zzbch$zzi zzbch_zzi = this.zzv;
        return zzbch_zzi == null ? zzbch$zzi.zzh() : zzbch_zzi;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzf
    public zzbch$zzk zzae() {
        zzbch$zzk zzbch_zzk = this.zzx;
        return zzbch_zzk == null ? zzbch$zzk.zzh() : zzbch_zzk;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzf
    public zzbch.zzq zzaf() {
        zzbch.zzq zzqVarZzb = zzbch.zzq.zzb(this.zzp);
        return zzqVarZzb == null ? zzbch.zzq.zzc : zzqVarZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzf
    public zzbch$zzx zzag() {
        zzbch$zzx zzbch_zzx = this.zzA;
        return zzbch_zzx == null ? zzbch$zzx.zzh() : zzbch_zzx;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzf
    public zzbch$zzz zzah() {
        zzbch$zzz zzbch_zzz = this.zzB;
        return zzbch_zzz == null ? zzbch$zzz.zzh() : zzbch_zzz;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzf
    public zzbch.zzac zzai() {
        zzbch.zzac zzacVar = this.zzz;
        return zzacVar == null ? zzbch.zzac.zzf() : zzacVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzf
    public zzbch.zzah zzaj() {
        zzbch.zzah zzahVar = this.zzy;
        return zzahVar == null ? zzbch.zzah.zzn() : zzahVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzf
    public zzbch.zzat zzak(int i) {
        return (zzbch.zzat) this.zzC.get(i);
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzf
    public int zzb() {
        return this.zzC.size();
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzf
    public zza zzc() {
        zza zzaVarZzb = zza.zzb(this.zzo);
        return zzaVarZzb == null ? zza.AD_INITIATER_UNSPECIFIED : zzaVarZzb;
    }

    public zzbch$zze zzu(int i) {
        return (zzbch$zze) this.zzw.get(i);
    }

    public zzbch.zzbi zzv(int i) {
        return (zzbch.zzbi) this.zzC.get(i);
    }

    private zzbch$zza() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzaF(Iterable<? extends zzbch$zzd> iterable) {
        zzcq();
        zzgww.zzaQ(iterable, this.zzw);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzaG(Iterable<? extends zzbch.zzat> iterable) {
        zzcr();
        zzgww.zzaQ(iterable, this.zzC);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzaH(zzbch$zzd zzbch_zzd) {
        zzbch_zzd.getClass();
        zzcq();
        this.zzw.add(zzbch_zzd);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzaI(int i, zzbch$zzd zzbch_zzd) {
        zzbch_zzd.getClass();
        zzcq();
        this.zzw.add(i, zzbch_zzd);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzaJ(zzbch.zzat zzatVar) {
        zzatVar.getClass();
        zzcr();
        this.zzC.add(zzatVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzaK(int i, zzbch.zzat zzatVar) {
        zzatVar.getClass();
        zzcr();
        this.zzC.add(i, zzatVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcA(int i) {
        zzcr();
        this.zzC.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcB(zza zzaVar) {
        this.zzo = zzaVar.zza();
        this.zzn |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcC(zzbch$zzx zzbch_zzx) {
        zzbch_zzx.getClass();
        this.zzA = zzbch_zzx;
        this.zzn |= 128;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcD(zzbch.zzq zzqVar) {
        this.zzp = zzqVar.zza();
        this.zzn |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcE(zzbch$zzz zzbch_zzz) {
        zzbch_zzz.getClass();
        this.zzB = zzbch_zzz;
        this.zzn |= 256;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcF(zzbch.zzac zzacVar) {
        zzacVar.getClass();
        this.zzz = zzacVar;
        this.zzn |= 64;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcG(int i, zzbch$zzd zzbch_zzd) {
        zzbch_zzd.getClass();
        zzcq();
        this.zzw.set(i, zzbch_zzd);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcH(zzbch$zzg zzbch_zzg) {
        zzbch_zzg.getClass();
        this.zzu = zzbch_zzg;
        this.zzn |= 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcI(zzbch$zzi zzbch_zzi) {
        zzbch_zzi.getClass();
        this.zzv = zzbch_zzi;
        this.zzn |= 8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcJ(zzbch.zzah zzahVar) {
        zzahVar.getClass();
        this.zzy = zzahVar;
        this.zzn |= 32;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcK(zzbch$zzk zzbch_zzk) {
        zzbch_zzk.getClass();
        this.zzx = zzbch_zzk;
        this.zzn |= 16;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcL(int i, zzbch.zzat zzatVar) {
        zzatVar.getClass();
        zzcr();
        this.zzC.set(i, zzatVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzck() {
        this.zzw = zzgyv.zzbK();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcp() {
        this.zzC = zzgyv.zzbK();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcs(zzbch$zzx zzbch_zzx) {
        zzbch_zzx.getClass();
        zzbch$zzx zzbch_zzx2 = this.zzA;
        if (zzbch_zzx2 != null && zzbch_zzx2 != zzbch$zzx.zzh()) {
            zzbch$zzx.zza zzaVarZzf = zzbch$zzx.zzf(zzbch_zzx2);
            zzaVarZzf.zzbj(zzbch_zzx);
            zzbch_zzx = (zzbch$zzx) zzaVarZzf.zzbo();
        }
        this.zzA = zzbch_zzx;
        this.zzn |= 128;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzct(zzbch$zzz zzbch_zzz) {
        zzbch_zzz.getClass();
        zzbch$zzz zzbch_zzz2 = this.zzB;
        if (zzbch_zzz2 != null && zzbch_zzz2 != zzbch$zzz.zzh()) {
            zzbch$zzz.zza zzaVarZzf = zzbch$zzz.zzf(zzbch_zzz2);
            zzaVarZzf.zzbj(zzbch_zzz);
            zzbch_zzz = (zzbch$zzz) zzaVarZzf.zzbo();
        }
        this.zzB = zzbch_zzz;
        this.zzn |= 256;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcu(zzbch.zzac zzacVar) {
        zzacVar.getClass();
        zzbch.zzac zzacVar2 = this.zzz;
        if (zzacVar2 != null && zzacVar2 != zzbch.zzac.zzf()) {
            zzbch.zzac.zza zzaVarZzc = zzbch.zzac.zzc(zzacVar2);
            zzaVarZzc.zzbj(zzacVar);
            zzacVar = (zzbch.zzac) zzaVarZzc.zzbo();
        }
        this.zzz = zzacVar;
        this.zzn |= 64;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcv(zzbch$zzg zzbch_zzg) {
        zzbch_zzg.getClass();
        zzbch$zzg zzbch_zzg2 = this.zzu;
        if (zzbch_zzg2 != null && zzbch_zzg2 != zzbch$zzg.zzh()) {
            zzbch$zzg.zza zzaVarZzf = zzbch$zzg.zzf(zzbch_zzg2);
            zzaVarZzf.zzbj(zzbch_zzg);
            zzbch_zzg = (zzbch$zzg) zzaVarZzf.zzbo();
        }
        this.zzu = zzbch_zzg;
        this.zzn |= 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcw(zzbch$zzi zzbch_zzi) {
        zzbch_zzi.getClass();
        zzbch$zzi zzbch_zzi2 = this.zzv;
        if (zzbch_zzi2 != null && zzbch_zzi2 != zzbch$zzi.zzh()) {
            zzbch$zzi.zza zzaVarZzf = zzbch$zzi.zzf(zzbch_zzi2);
            zzaVarZzf.zzbj(zzbch_zzi);
            zzbch_zzi = (zzbch$zzi) zzaVarZzf.zzbo();
        }
        this.zzv = zzbch_zzi;
        this.zzn |= 8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcx(zzbch.zzah zzahVar) {
        zzahVar.getClass();
        zzbch.zzah zzahVar2 = this.zzy;
        if (zzahVar2 != null && zzahVar2 != zzbch.zzah.zzn()) {
            zzbch.zzah.zza zzaVarZzl = zzbch.zzah.zzl(zzahVar2);
            zzaVarZzl.zzbj(zzahVar);
            zzahVar = (zzbch.zzah) zzaVarZzl.zzbo();
        }
        this.zzy = zzahVar;
        this.zzn |= 32;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcy(zzbch$zzk zzbch_zzk) {
        zzbch_zzk.getClass();
        zzbch$zzk zzbch_zzk2 = this.zzx;
        if (zzbch_zzk2 != null && zzbch_zzk2 != zzbch$zzk.zzh()) {
            zzbch$zzk.zza zzaVarZzf = zzbch$zzk.zzf(zzbch_zzk2);
            zzaVarZzf.zzbj(zzbch_zzk);
            zzbch_zzk = (zzbch$zzk) zzaVarZzf.zzbo();
        }
        this.zzx = zzbch_zzk;
        this.zzn |= 16;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcz(int i) {
        zzcq();
        this.zzw.remove(i);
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
                                zzhao<zzbch$zza> zzgyqVar = zzm;
                                if (zzgyqVar == null) {
                                    synchronized (zzbch$zza.class) {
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
                    return new zzb(zzbciVar);
                }
                return new zzbch$zza();
            }
            return zzgyv.zzbQ(zzl, "\u0004\u000b\u0000\u0001\u0007\u0011\u000b\u0000\u0002\u0000\u0007᠌\u0000\b᠌\u0001\tဉ\u0002\nဉ\u0003\u000b\u001b\fဉ\u0004\rဉ\u0005\u000eဉ\u0006\u000fဉ\u0007\u0010ဉ\b\u0011\u001b", new Object[]{"zzn", "zzo", zza.zze(), "zzp", zzbch.zzq.zze(), "zzu", "zzv", "zzw", zzbch$zzd.class, "zzx", "zzy", "zzz", "zzA", "zzB", "zzC", zzbch.zzat.class});
        }
        return (byte) 1;
    }
}
