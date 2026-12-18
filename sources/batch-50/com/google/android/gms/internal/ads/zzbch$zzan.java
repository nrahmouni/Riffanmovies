package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzbch$zzan extends zzgyv<zzbch$zzan, zza> implements zzbch$zzao {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    private static final zzbch$zzan zzd;
    private static volatile zzhao<zzbch$zzan> zze;
    private int zzf;
    private String zzg = "";
    private int zzh;
    private zzbch$zzap zzi;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
    public final class zza extends zzgyp<zzbch$zzan, zza> implements zzbch$zzao {
        @Override // com.google.android.gms.internal.ads.zzbch$zzao
        public zzbch.zzq zza() {
            return ((zzbch$zzan) this.zza).zza();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzao
        public zzbch$zzap zzk() {
            return ((zzbch$zzan) this.zza).zzk();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzao
        public zzgxn zzl() {
            return ((zzbch$zzan) this.zza).zzl();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzao
        public String zzm() {
            return ((zzbch$zzan) this.zza).zzm();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzao
        public boolean zzn() {
            return ((zzbch$zzan) this.zza).zzn();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzao
        public boolean zzo() {
            return ((zzbch$zzan) this.zza).zzo();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzao
        public boolean zzp() {
            return ((zzbch$zzan) this.zza).zzp();
        }

        private zza() {
            super(zzbch$zzan.zzd);
        }

        public zza zzb() {
            zzbu();
            ((zzbch$zzan) this.zza).zzH();
            return this;
        }

        public zza zzc() {
            zzbu();
            ((zzbch$zzan) this.zza).zzI();
            return this;
        }

        public zza zzd() {
            zzbu();
            ((zzbch$zzan) this.zza).zzJ();
            return this;
        }

        public zza zze(zzbch$zzap zzbch_zzap) {
            zzbu();
            ((zzbch$zzan) this.zza).zzK(zzbch_zzap);
            return this;
        }

        public zza zzf(String str) {
            zzbu();
            ((zzbch$zzan) this.zza).zzL(str);
            return this;
        }

        public zza zzg(zzgxn zzgxnVar) {
            zzbu();
            ((zzbch$zzan) this.zza).zzM(zzgxnVar);
            return this;
        }

        public zza zzh(zzbch$zzap.zza zzaVar) {
            zzbu();
            ((zzbch$zzan) this.zza).zzN((zzbch$zzap) zzaVar.zzbr());
            return this;
        }

        public zza zzi(zzbch$zzap zzbch_zzap) {
            zzbu();
            ((zzbch$zzan) this.zza).zzN(zzbch_zzap);
            return this;
        }

        public zza zzj(zzbch.zzq zzqVar) {
            zzbu();
            ((zzbch$zzan) this.zza).zzO(zzqVar);
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzI() {
        this.zzi = null;
        this.zzf &= -5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzJ() {
        this.zzf &= -3;
        this.zzh = 0;
    }

    public static zzbch$zzan zzf() {
        return zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzao
    public String zzm() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzao
    public boolean zzn() {
        return (this.zzf & 1) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzao
    public boolean zzo() {
        return (this.zzf & 4) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzao
    public boolean zzp() {
        return (this.zzf & 2) != 0;
    }

    static {
        zzbch$zzan zzbch_zzan = new zzbch$zzan();
        zzd = zzbch_zzan;
        zzgyv.zzbZ(zzbch$zzan.class, zzbch_zzan);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzH() {
        this.zzf &= -2;
        this.zzg = zzf().zzm();
    }

    public static zza zzb() {
        return (zza) zzd.zzaZ();
    }

    public static zza zzc(zzbch$zzan zzbch_zzan) {
        return (zza) zzd.zzba(zzbch_zzan);
    }

    public static zzbch$zzan zzg(InputStream inputStream) throws IOException {
        return (zzbch$zzan) zzgyv.zzbk(zzd, inputStream);
    }

    public static zzbch$zzan zzh(InputStream inputStream, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzan) zzgyv.zzbl(zzd, inputStream, zzgyfVar);
    }

    public static zzbch$zzan zzi(zzgxn zzgxnVar) throws zzgzk {
        return (zzbch$zzan) zzgyv.zzbm(zzd, zzgxnVar);
    }

    public static zzbch$zzan zzj(zzgxt zzgxtVar) throws IOException {
        return (zzbch$zzan) zzgyv.zzbn(zzd, zzgxtVar);
    }

    public static zzbch$zzan zzq(InputStream inputStream) throws IOException {
        return (zzbch$zzan) zzgyv.zzbo(zzd, inputStream);
    }

    public static zzbch$zzan zzr(ByteBuffer byteBuffer) throws zzgzk {
        return (zzbch$zzan) zzgyv.zzbp(zzd, byteBuffer);
    }

    public static zzbch$zzan zzs(byte[] bArr) throws zzgzk {
        return (zzbch$zzan) zzgyv.zzbq(zzd, bArr);
    }

    public static zzbch$zzan zzt(zzgxn zzgxnVar, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzan) zzgyv.zzbr(zzd, zzgxnVar, zzgyfVar);
    }

    public static zzbch$zzan zzu(zzgxt zzgxtVar, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzan) zzgyv.zzbs(zzd, zzgxtVar, zzgyfVar);
    }

    public static zzbch$zzan zzv(InputStream inputStream, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzan) zzgyv.zzbu(zzd, inputStream, zzgyfVar);
    }

    public static zzbch$zzan zzw(ByteBuffer byteBuffer, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzan) zzgyv.zzbv(zzd, byteBuffer, zzgyfVar);
    }

    public static zzbch$zzan zzx(byte[] bArr, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzan) zzgyv.zzbx(zzd, bArr, zzgyfVar);
    }

    public static zzhao<zzbch$zzan> zzy() {
        return zzd.zzbN();
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzao
    public zzbch.zzq zza() {
        zzbch.zzq zzqVarZzb = zzbch.zzq.zzb(this.zzh);
        return zzqVarZzb == null ? zzbch.zzq.zza : zzqVarZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzao
    public zzbch$zzap zzk() {
        zzbch$zzap zzbch_zzap = this.zzi;
        return zzbch_zzap == null ? zzbch$zzap.zzi() : zzbch_zzap;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzao
    public zzgxn zzl() {
        return zzgxn.zzw(this.zzg);
    }

    private zzbch$zzan() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzK(zzbch$zzap zzbch_zzap) {
        zzbch_zzap.getClass();
        zzbch$zzap zzbch_zzap2 = this.zzi;
        if (zzbch_zzap2 != null && zzbch_zzap2 != zzbch$zzap.zzi()) {
            zzbch$zzap.zza zzaVarZzd = zzbch$zzap.zzd(zzbch_zzap2);
            zzaVarZzd.zzbj(zzbch_zzap);
            zzbch_zzap = (zzbch$zzap) zzaVarZzd.zzbs();
        }
        this.zzi = zzbch_zzap;
        this.zzf |= 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzL(String str) {
        str.getClass();
        this.zzf |= 1;
        this.zzg = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzM(zzgxn zzgxnVar) {
        this.zzg = zzgxnVar.zzx();
        this.zzf |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzN(zzbch$zzap zzbch_zzap) {
        zzbch_zzap.getClass();
        this.zzi = zzbch_zzap;
        this.zzf |= 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzO(zzbch.zzq zzqVar) {
        this.zzh = zzqVar.zza();
        this.zzf |= 2;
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
                                zzhao<zzbch$zzan> zzgyqVar = zze;
                                if (zzgyqVar == null) {
                                    synchronized (zzbch$zzan.class) {
                                        zzgyqVar = zze;
                                        if (zzgyqVar == null) {
                                            zzgyqVar = new zzgyq<>(zzd);
                                            zze = zzgyqVar;
                                        }
                                    }
                                }
                                return zzgyqVar;
                            }
                            throw null;
                        }
                        return zzd;
                    }
                    return new zza();
                }
                return new zzbch$zzan();
            }
            return zzgyv.zzbQ(zzd, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002᠌\u0001\u0003ဉ\u0002", new Object[]{"zzf", "zzg", "zzh", zzbch.zzq.zze(), "zzi"});
        }
        return (byte) 1;
    }
}
