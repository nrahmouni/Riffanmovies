package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzbch$zzv extends zzgyv<zzbch$zzv, zza> implements zzbch$zzw {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    public static final int zzd = 4;
    private static final zzbch$zzv zze;
    private static volatile zzhao<zzbch$zzv> zzf;
    private int zzg;
    private int zzi;
    private zzbch.zzap zzk;
    private String zzh = "";
    private zzgzd zzj = zzgyv.zzbG();

    /* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
    public final class zza extends zzgyp<zzbch$zzv, zza> implements zzbch$zzw {
        public /* synthetic */ zza(zzbci zzbciVar) {
            this();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzw
        public int zza(int i) {
            return ((zzbch$zzv) ((zzgyp) this).zza).zza(i);
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzw
        public int zzb() {
            return ((zzbch$zzv) ((zzgyp) this).zza).zzb();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzw
        public zzbch.zzq zzc() {
            return ((zzbch$zzv) ((zzgyp) this).zza).zzc();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzw
        public zzbch.zzap zzq() {
            return ((zzbch$zzv) ((zzgyp) this).zza).zzq();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzw
        public zzgxn zzr() {
            return ((zzbch$zzv) ((zzgyp) this).zza).zzr();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzw
        public String zzs() {
            return ((zzbch$zzv) ((zzgyp) this).zza).zzs();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzw
        public List<Integer> zzt() {
            return Collections.unmodifiableList(((zzbch$zzv) ((zzgyp) this).zza).zzt());
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzw
        public boolean zzu() {
            return ((zzbch$zzv) ((zzgyp) this).zza).zzu();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzw
        public boolean zzv() {
            return ((zzbch$zzv) ((zzgyp) this).zza).zzv();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzw
        public boolean zzw() {
            return ((zzbch$zzv) ((zzgyp) this).zza).zzw();
        }

        private zza() {
            super(zzbch$zzv.zze);
        }

        public zza zzd(Iterable<? extends Integer> iterable) {
            zzbu();
            ((zzbch$zzv) ((zzgyp) this).zza).zzO(iterable);
            return this;
        }

        public zza zze(int i) {
            zzbu();
            ((zzbch$zzv) ((zzgyp) this).zza).zzP(i);
            return this;
        }

        public zza zzf() {
            zzbu();
            ((zzbch$zzv) ((zzgyp) this).zza).zzQ();
            return this;
        }

        public zza zzg() {
            zzbu();
            ((zzbch$zzv) ((zzgyp) this).zza).zzR();
            return this;
        }

        public zza zzh() {
            zzbu();
            ((zzbch$zzv) ((zzgyp) this).zza).zzS();
            return this;
        }

        public zza zzi() {
            zzbu();
            ((zzbch$zzv) ((zzgyp) this).zza).zzT();
            return this;
        }

        public zza zzj(zzbch.zzap zzapVar) {
            zzbu();
            ((zzbch$zzv) ((zzgyp) this).zza).zzV(zzapVar);
            return this;
        }

        public zza zzk(String str) {
            zzbu();
            ((zzbch$zzv) ((zzgyp) this).zza).zzW(str);
            return this;
        }

        public zza zzl(zzgxn zzgxnVar) {
            zzbu();
            ((zzbch$zzv) ((zzgyp) this).zza).zzX(zzgxnVar);
            return this;
        }

        public zza zzm(zzbch.zzap.zza zzaVar) {
            zzbu();
            ((zzbch$zzv) ((zzgyp) this).zza).zzY((zzbch.zzap) zzaVar.zzbn());
            return this;
        }

        public zza zzn(zzbch.zzap zzapVar) {
            zzbu();
            ((zzbch$zzv) ((zzgyp) this).zza).zzY(zzapVar);
            return this;
        }

        public zza zzo(zzbch.zzq zzqVar) {
            zzbu();
            ((zzbch$zzv) ((zzgyp) this).zza).zzZ(zzqVar);
            return this;
        }

        public zza zzp(int i, int i2) {
            zzbu();
            ((zzbch$zzv) ((zzgyp) this).zza).zzaa(i, i2);
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzR() {
        this.zzk = null;
        this.zzg &= -5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzS() {
        this.zzg &= -3;
        this.zzi = 0;
    }

    public static zzbch$zzv zzh() {
        return zze;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzw
    public String zzs() {
        return this.zzh;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzw
    public List<Integer> zzt() {
        return this.zzj;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzw
    public boolean zzu() {
        return (this.zzg & 1) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzw
    public boolean zzv() {
        return (this.zzg & 4) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzw
    public boolean zzw() {
        return (this.zzg & 2) != 0;
    }

    static {
        zzbch$zzv zzbch_zzv = new zzbch$zzv();
        zze = zzbch_zzv;
        zzgyv.zzbZ(zzbch$zzv.class, zzbch_zzv);
    }

    public static zzbch$zzv zzA(byte[] bArr, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzv) zzgyv.zzbx(zze, bArr, zzgyfVar);
    }

    public static zzhao<zzbch$zzv> zzB() {
        return zze.zzbN();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzQ() {
        this.zzg &= -2;
        this.zzh = zzh().zzs();
    }

    private void zzU() {
        zzgzd zzgzdVar = this.zzj;
        if (zzgzdVar.zzc()) {
            return;
        }
        this.zzj = zzgyv.zzbH(zzgzdVar);
    }

    public static zza zzd() {
        return (zza) zze.zzaZ();
    }

    public static zza zzf(zzbch$zzv zzbch_zzv) {
        return (zza) zze.zzba(zzbch_zzv);
    }

    public static zzbch$zzv zzi(InputStream inputStream) throws IOException {
        return (zzbch$zzv) zzgyv.zzbk(zze, inputStream);
    }

    public static zzbch$zzv zzj(InputStream inputStream, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzv) zzgyv.zzbl(zze, inputStream, zzgyfVar);
    }

    public static zzbch$zzv zzk(zzgxn zzgxnVar) throws zzgzk {
        return (zzbch$zzv) zzgyv.zzbm(zze, zzgxnVar);
    }

    public static zzbch$zzv zzl(zzgxt zzgxtVar) throws IOException {
        return (zzbch$zzv) zzgyv.zzbn(zze, zzgxtVar);
    }

    public static zzbch$zzv zzm(InputStream inputStream) throws IOException {
        return (zzbch$zzv) zzgyv.zzbo(zze, inputStream);
    }

    public static zzbch$zzv zzn(ByteBuffer byteBuffer) throws zzgzk {
        return (zzbch$zzv) zzgyv.zzbp(zze, byteBuffer);
    }

    public static zzbch$zzv zzo(byte[] bArr) throws zzgzk {
        return (zzbch$zzv) zzgyv.zzbq(zze, bArr);
    }

    public static zzbch$zzv zzp(zzgxn zzgxnVar, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzv) zzgyv.zzbr(zze, zzgxnVar, zzgyfVar);
    }

    public static zzbch$zzv zzx(zzgxt zzgxtVar, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzv) zzgyv.zzbs(zze, zzgxtVar, zzgyfVar);
    }

    public static zzbch$zzv zzy(InputStream inputStream, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzv) zzgyv.zzbu(zze, inputStream, zzgyfVar);
    }

    public static zzbch$zzv zzz(ByteBuffer byteBuffer, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzv) zzgyv.zzbv(zze, byteBuffer, zzgyfVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzw
    public int zza(int i) {
        return this.zzj.zzd(i);
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzw
    public int zzb() {
        return this.zzj.size();
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzw
    public zzbch.zzq zzc() {
        zzbch.zzq zzqVarZzb = zzbch.zzq.zzb(this.zzi);
        return zzqVarZzb == null ? zzbch.zzq.zza : zzqVarZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzw
    public zzbch.zzap zzq() {
        zzbch.zzap zzapVar = this.zzk;
        return zzapVar == null ? zzbch.zzap.zzi() : zzapVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzw
    public zzgxn zzr() {
        return zzgxn.zzw(this.zzh);
    }

    private zzbch$zzv() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzO(Iterable<? extends Integer> iterable) {
        zzU();
        zzgww.zzaQ(iterable, this.zzj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzP(int i) {
        zzU();
        this.zzj.zzi(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzT() {
        this.zzj = zzgyv.zzbG();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzV(zzbch.zzap zzapVar) {
        zzapVar.getClass();
        zzbch.zzap zzapVar2 = this.zzk;
        if (zzapVar2 != null && zzapVar2 != zzbch.zzap.zzi()) {
            zzbch.zzap.zza zzaVarZzd = zzbch.zzap.zzd(zzapVar2);
            zzaVarZzd.zzbj(zzapVar);
            zzapVar = (zzbch.zzap) zzaVarZzd.zzbo();
        }
        this.zzk = zzapVar;
        this.zzg |= 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzW(String str) {
        str.getClass();
        this.zzg |= 1;
        this.zzh = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzX(zzgxn zzgxnVar) {
        this.zzh = zzgxnVar.zzx();
        this.zzg |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzY(zzbch.zzap zzapVar) {
        zzapVar.getClass();
        this.zzk = zzapVar;
        this.zzg |= 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzZ(zzbch.zzq zzqVar) {
        this.zzi = zzqVar.zza();
        this.zzg |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzaa(int i, int i2) {
        zzU();
        this.zzj.zze(i, i2);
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
                                zzhao<zzbch$zzv> zzgyqVar = zzf;
                                if (zzgyqVar == null) {
                                    synchronized (zzbch$zzv.class) {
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
                return new zzbch$zzv();
            }
            return zzgyv.zzbQ(zze, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001ဈ\u0000\u0002᠌\u0001\u0003\u0016\u0004ဉ\u0002", new Object[]{"zzg", "zzh", "zzi", zzbch.zzq.zze(), "zzj", "zzk"});
        }
        return (byte) 1;
    }
}
