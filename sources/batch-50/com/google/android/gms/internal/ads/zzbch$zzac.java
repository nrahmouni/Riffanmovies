package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzbch$zzac extends zzgyv<zzbch$zzac, zza> implements zzbch$zzad {
    public static final int zza = 1;
    public static final int zzb = 2;
    private static final zzbch$zzac zzc;
    private static volatile zzhao<zzbch$zzac> zzd;
    private int zze;
    private int zzf;
    private zzbch$zzap zzg;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
    public final class zza extends zzgyp<zzbch$zzac, zza> implements zzbch$zzad {
        @Override // com.google.android.gms.internal.ads.zzbch$zzad
        public zzbch.zzq zza() {
            return ((zzbch$zzac) this.zza).zza();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzad
        public zzbch$zzap zzh() {
            return ((zzbch$zzac) this.zza).zzh();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzad
        public boolean zzi() {
            return ((zzbch$zzac) this.zza).zzi();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzad
        public boolean zzj() {
            return ((zzbch$zzac) this.zza).zzj();
        }

        private zza() {
            super(zzbch$zzac.zzc);
        }

        public zza zzb() {
            zzbu();
            ((zzbch$zzac) this.zza).zzB();
            return this;
        }

        public zza zzc() {
            zzbu();
            ((zzbch$zzac) this.zza).zzC();
            return this;
        }

        public zza zzd(zzbch$zzap zzbch_zzap) {
            zzbu();
            ((zzbch$zzac) this.zza).zzD(zzbch_zzap);
            return this;
        }

        public zza zze(zzbch$zzap.zza zzaVar) {
            zzbu();
            ((zzbch$zzac) this.zza).zzE((zzbch$zzap) zzaVar.zzbr());
            return this;
        }

        public zza zzf(zzbch$zzap zzbch_zzap) {
            zzbu();
            ((zzbch$zzac) this.zza).zzE(zzbch_zzap);
            return this;
        }

        public zza zzg(zzbch.zzq zzqVar) {
            zzbu();
            ((zzbch$zzac) this.zza).zzF(zzqVar);
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzB() {
        this.zzg = null;
        this.zze &= -3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzC() {
        this.zze &= -2;
        this.zzf = 0;
    }

    public static zzbch$zzac zzf() {
        return zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzad
    public boolean zzi() {
        return (this.zze & 2) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzad
    public boolean zzj() {
        return (this.zze & 1) != 0;
    }

    static {
        zzbch$zzac zzbch_zzac = new zzbch$zzac();
        zzc = zzbch_zzac;
        zzgyv.zzbZ(zzbch$zzac.class, zzbch_zzac);
    }

    public static zza zzb() {
        return (zza) zzc.zzaZ();
    }

    public static zza zzc(zzbch$zzac zzbch_zzac) {
        return (zza) zzc.zzba(zzbch_zzac);
    }

    public static zzbch$zzac zzg(InputStream inputStream) throws IOException {
        return (zzbch$zzac) zzgyv.zzbk(zzc, inputStream);
    }

    public static zzbch$zzac zzk(InputStream inputStream, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzac) zzgyv.zzbl(zzc, inputStream, zzgyfVar);
    }

    public static zzbch$zzac zzl(zzgxn zzgxnVar) throws zzgzk {
        return (zzbch$zzac) zzgyv.zzbm(zzc, zzgxnVar);
    }

    public static zzbch$zzac zzm(zzgxt zzgxtVar) throws IOException {
        return (zzbch$zzac) zzgyv.zzbn(zzc, zzgxtVar);
    }

    public static zzbch$zzac zzn(InputStream inputStream) throws IOException {
        return (zzbch$zzac) zzgyv.zzbo(zzc, inputStream);
    }

    public static zzbch$zzac zzo(ByteBuffer byteBuffer) throws zzgzk {
        return (zzbch$zzac) zzgyv.zzbp(zzc, byteBuffer);
    }

    public static zzbch$zzac zzp(byte[] bArr) throws zzgzk {
        return (zzbch$zzac) zzgyv.zzbq(zzc, bArr);
    }

    public static zzbch$zzac zzq(zzgxn zzgxnVar, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzac) zzgyv.zzbr(zzc, zzgxnVar, zzgyfVar);
    }

    public static zzbch$zzac zzr(zzgxt zzgxtVar, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzac) zzgyv.zzbs(zzc, zzgxtVar, zzgyfVar);
    }

    public static zzbch$zzac zzs(InputStream inputStream, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzac) zzgyv.zzbu(zzc, inputStream, zzgyfVar);
    }

    public static zzbch$zzac zzt(ByteBuffer byteBuffer, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzac) zzgyv.zzbv(zzc, byteBuffer, zzgyfVar);
    }

    public static zzbch$zzac zzu(byte[] bArr, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzac) zzgyv.zzbx(zzc, bArr, zzgyfVar);
    }

    public static zzhao<zzbch$zzac> zzv() {
        return zzc.zzbN();
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzad
    public zzbch.zzq zza() {
        zzbch.zzq zzqVarZzb = zzbch.zzq.zzb(this.zzf);
        return zzqVarZzb == null ? zzbch.zzq.zza : zzqVarZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzad
    public zzbch$zzap zzh() {
        zzbch$zzap zzbch_zzap = this.zzg;
        return zzbch_zzap == null ? zzbch$zzap.zzi() : zzbch_zzap;
    }

    private zzbch$zzac() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzD(zzbch$zzap zzbch_zzap) {
        zzbch_zzap.getClass();
        zzbch$zzap zzbch_zzap2 = this.zzg;
        if (zzbch_zzap2 != null && zzbch_zzap2 != zzbch$zzap.zzi()) {
            zzbch$zzap.zza zzaVarZzd = zzbch$zzap.zzd(zzbch_zzap2);
            zzaVarZzd.zzbj(zzbch_zzap);
            zzbch_zzap = (zzbch$zzap) zzaVarZzd.zzbs();
        }
        this.zzg = zzbch_zzap;
        this.zze |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzE(zzbch$zzap zzbch_zzap) {
        zzbch_zzap.getClass();
        this.zzg = zzbch_zzap;
        this.zze |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzF(zzbch.zzq zzqVar) {
        this.zzf = zzqVar.zza();
        this.zze |= 1;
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
                                zzhao<zzbch$zzac> zzgyqVar = zzd;
                                if (zzgyqVar == null) {
                                    synchronized (zzbch$zzac.class) {
                                        zzgyqVar = zzd;
                                        if (zzgyqVar == null) {
                                            zzgyqVar = new zzgyq<>(zzc);
                                            zzd = zzgyqVar;
                                        }
                                    }
                                }
                                return zzgyqVar;
                            }
                            throw null;
                        }
                        return zzc;
                    }
                    return new zza();
                }
                return new zzbch$zzac();
            }
            return zzgyv.zzbQ(zzc, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001", new Object[]{"zze", "zzf", zzbch.zzq.zze(), "zzg"});
        }
        return (byte) 1;
    }
}
