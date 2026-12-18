package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzbch$zzo extends zzgyv<zzbch$zzo, zza> implements zzbch$zzp {
    public static final int zza = 5;
    public static final int zzb = 6;
    public static final int zzc = 7;
    public static final int zzd = 8;
    private static final zzbch$zzo zze;
    private static volatile zzhao<zzbch$zzo> zzf;
    private int zzg;
    private int zzh;
    private zzbch.zzar zzi;
    private String zzj = "";
    private String zzk = "";

    /* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
    public final class zza extends zzgyp<zzbch$zzo, zza> implements zzbch$zzp {
        public /* synthetic */ zza(zzbci zzbciVar) {
            this();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzp
        public zzb zzm() {
            return ((zzbch$zzo) ((zzgyp) this).zza).zzm();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzp
        public zzbch.zzar zzn() {
            return ((zzbch$zzo) ((zzgyp) this).zza).zzn();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzp
        public zzgxn zzo() {
            return ((zzbch$zzo) ((zzgyp) this).zza).zzo();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzp
        public zzgxn zzp() {
            return ((zzbch$zzo) ((zzgyp) this).zza).zzp();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzp
        public String zzq() {
            return ((zzbch$zzo) ((zzgyp) this).zza).zzq();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzp
        public String zzr() {
            return ((zzbch$zzo) ((zzgyp) this).zza).zzr();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzp
        public boolean zzs() {
            return ((zzbch$zzo) ((zzgyp) this).zza).zzs();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzp
        public boolean zzt() {
            return ((zzbch$zzo) ((zzgyp) this).zza).zzt();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzp
        public boolean zzu() {
            return ((zzbch$zzo) ((zzgyp) this).zza).zzu();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzp
        public boolean zzv() {
            return ((zzbch$zzo) ((zzgyp) this).zza).zzv();
        }

        private zza() {
            super(zzbch$zzo.zze);
        }

        public zza zza() {
            zzbu();
            ((zzbch$zzo) ((zzgyp) this).zza).zzN();
            return this;
        }

        public zza zzb() {
            zzbu();
            ((zzbch$zzo) ((zzgyp) this).zza).zzO();
            return this;
        }

        public zza zzc() {
            zzbu();
            ((zzbch$zzo) ((zzgyp) this).zza).zzP();
            return this;
        }

        public zza zzd() {
            zzbu();
            ((zzbch$zzo) ((zzgyp) this).zza).zzQ();
            return this;
        }

        public zza zze(zzbch.zzar zzarVar) {
            zzbu();
            ((zzbch$zzo) ((zzgyp) this).zza).zzR(zzarVar);
            return this;
        }

        public zza zzf(String str) {
            zzbu();
            ((zzbch$zzo) ((zzgyp) this).zza).zzS(str);
            return this;
        }

        public zza zzg(zzgxn zzgxnVar) {
            zzbu();
            ((zzbch$zzo) ((zzgyp) this).zza).zzT(zzgxnVar);
            return this;
        }

        public zza zzh(zzbch.zzar.zza zzaVar) {
            zzbu();
            ((zzbch$zzo) ((zzgyp) this).zza).zzU((zzbch.zzar) zzaVar.zzbn());
            return this;
        }

        public zza zzi(zzbch.zzar zzarVar) {
            zzbu();
            ((zzbch$zzo) ((zzgyp) this).zza).zzU(zzarVar);
            return this;
        }

        public zza zzj(zzb zzbVar) {
            zzbu();
            ((zzbch$zzo) ((zzgyp) this).zza).zzV(zzbVar);
            return this;
        }

        public zza zzk(String str) {
            zzbu();
            ((zzbch$zzo) ((zzgyp) this).zza).zzW(str);
            return this;
        }

        public zza zzl(zzgxn zzgxnVar) {
            zzbu();
            ((zzbch$zzo) ((zzgyp) this).zza).zzX(zzgxnVar);
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzO() {
        this.zzi = null;
        this.zzg &= -3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzP() {
        this.zzg &= -2;
        this.zzh = 0;
    }

    public static zzbch$zzo zzd() {
        return zze;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzp
    public String zzq() {
        return this.zzj;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzp
    public String zzr() {
        return this.zzk;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzp
    public boolean zzs() {
        return (this.zzg & 4) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzp
    public boolean zzt() {
        return (this.zzg & 2) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzp
    public boolean zzu() {
        return (this.zzg & 1) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzp
    public boolean zzv() {
        return (this.zzg & 8) != 0;
    }

    static {
        zzbch$zzo zzbch_zzo = new zzbch$zzo();
        zze = zzbch_zzo;
        zzgyv.zzbZ(zzbch$zzo.class, zzbch_zzo);
    }

    public static zzbch$zzo zzA(byte[] bArr, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzo) zzgyv.zzbx(zze, bArr, zzgyfVar);
    }

    public static zzhao<zzbch$zzo> zzB() {
        return zze.zzbN();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzN() {
        this.zzg &= -5;
        this.zzj = zzd().zzq();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzQ() {
        this.zzg &= -9;
        this.zzk = zzd().zzr();
    }

    public static zza zza() {
        return (zza) zze.zzaZ();
    }

    public static zza zzb(zzbch$zzo zzbch_zzo) {
        return (zza) zze.zzba(zzbch_zzo);
    }

    public static zzbch$zzo zzf(InputStream inputStream) throws IOException {
        return (zzbch$zzo) zzgyv.zzbk(zze, inputStream);
    }

    public static zzbch$zzo zzg(InputStream inputStream, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzo) zzgyv.zzbl(zze, inputStream, zzgyfVar);
    }

    public static zzbch$zzo zzh(zzgxn zzgxnVar) throws zzgzk {
        return (zzbch$zzo) zzgyv.zzbm(zze, zzgxnVar);
    }

    public static zzbch$zzo zzi(zzgxt zzgxtVar) throws IOException {
        return (zzbch$zzo) zzgyv.zzbn(zze, zzgxtVar);
    }

    public static zzbch$zzo zzj(InputStream inputStream) throws IOException {
        return (zzbch$zzo) zzgyv.zzbo(zze, inputStream);
    }

    public static zzbch$zzo zzk(ByteBuffer byteBuffer) throws zzgzk {
        return (zzbch$zzo) zzgyv.zzbp(zze, byteBuffer);
    }

    public static zzbch$zzo zzl(byte[] bArr) throws zzgzk {
        return (zzbch$zzo) zzgyv.zzbq(zze, bArr);
    }

    public static zzbch$zzo zzw(zzgxn zzgxnVar, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzo) zzgyv.zzbr(zze, zzgxnVar, zzgyfVar);
    }

    public static zzbch$zzo zzx(zzgxt zzgxtVar, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzo) zzgyv.zzbs(zze, zzgxtVar, zzgyfVar);
    }

    public static zzbch$zzo zzy(InputStream inputStream, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzo) zzgyv.zzbu(zze, inputStream, zzgyfVar);
    }

    public static zzbch$zzo zzz(ByteBuffer byteBuffer, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzo) zzgyv.zzbv(zze, byteBuffer, zzgyfVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzp
    public zzb zzm() {
        zzb zzbVarZzb = zzb.zzb(this.zzh);
        return zzbVarZzb == null ? zzb.zza : zzbVarZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzp
    public zzbch.zzar zzn() {
        zzbch.zzar zzarVar = this.zzi;
        return zzarVar == null ? zzbch.zzar.zzh() : zzarVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzp
    public zzgxn zzo() {
        return zzgxn.zzw(this.zzj);
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzp
    public zzgxn zzp() {
        return zzgxn.zzw(this.zzk);
    }

    private zzbch$zzo() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzR(zzbch.zzar zzarVar) {
        zzarVar.getClass();
        zzbch.zzar zzarVar2 = this.zzi;
        if (zzarVar2 != null && zzarVar2 != zzbch.zzar.zzh()) {
            zzbch.zzar.zza zzaVarZzf = zzbch.zzar.zzf(zzarVar2);
            zzaVarZzf.zzbj(zzarVar);
            zzarVar = (zzbch.zzar) zzaVarZzf.zzbo();
        }
        this.zzi = zzarVar;
        this.zzg |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzS(String str) {
        str.getClass();
        this.zzg |= 4;
        this.zzj = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzT(zzgxn zzgxnVar) {
        this.zzj = zzgxnVar.zzx();
        this.zzg |= 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzU(zzbch.zzar zzarVar) {
        zzarVar.getClass();
        this.zzi = zzarVar;
        this.zzg |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzV(zzb zzbVar) {
        this.zzh = zzbVar.zza();
        this.zzg |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzW(String str) {
        str.getClass();
        this.zzg |= 8;
        this.zzk = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzX(zzgxn zzgxnVar) {
        this.zzk = zzgxnVar.zzx();
        this.zzg |= 8;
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
                                zzhao<zzbch$zzo> zzgyqVar = zzf;
                                if (zzgyqVar == null) {
                                    synchronized (zzbch$zzo.class) {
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
                    return new zza(zzbciVar);
                }
                return new zzbch$zzo();
            }
            return zzgyv.zzbQ(zze, "\u0004\u0004\u0000\u0001\u0005\b\u0004\u0000\u0000\u0000\u0005᠌\u0000\u0006ဉ\u0001\u0007ဈ\u0002\bဈ\u0003", new Object[]{"zzg", "zzh", zzb.zze(), "zzi", "zzj", "zzk"});
        }
        return (byte) 1;
    }
}
