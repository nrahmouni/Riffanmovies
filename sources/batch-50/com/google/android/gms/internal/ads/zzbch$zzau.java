package com.google.android.gms.internal.ads;

import com.facebook.ads.AdError;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzbch$zzau extends zzgyv<zzbch$zzau, zza> implements zzbch$zzav {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    private static final zzbch$zzau zzd;
    private static volatile zzhao<zzbch$zzau> zze;
    private int zzf;
    private int zzg = AdError.NETWORK_ERROR_CODE;
    private zzbch$zzaw zzh;
    private zzbch$zzap zzi;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
    public final class zza extends zzgyp<zzbch$zzau, zza> implements zzbch$zzav {
        @Override // com.google.android.gms.internal.ads.zzbch$zzav
        public zzbch.zzq zza() {
            return ((zzbch$zzau) this.zza).zza();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzav
        public zzbch$zzap zzb() {
            return ((zzbch$zzau) this.zza).zzb();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzav
        public zzbch$zzaw zzm() {
            return ((zzbch$zzau) this.zza).zzm();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzav
        public boolean zzn() {
            return ((zzbch$zzau) this.zza).zzn();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzav
        public boolean zzo() {
            return ((zzbch$zzau) this.zza).zzo();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzav
        public boolean zzp() {
            return ((zzbch$zzau) this.zza).zzp();
        }

        private zza() {
            super(zzbch$zzau.zzd);
        }

        public zza zzc() {
            zzbu();
            ((zzbch$zzau) this.zza).zzG();
            return this;
        }

        public zza zzd() {
            zzbu();
            ((zzbch$zzau) this.zza).zzH();
            return this;
        }

        public zza zze() {
            zzbu();
            ((zzbch$zzau) this.zza).zzI();
            return this;
        }

        public zza zzf(zzbch$zzaw zzbch_zzaw) {
            zzbu();
            ((zzbch$zzau) this.zza).zzJ(zzbch_zzaw);
            return this;
        }

        public zza zzg(zzbch$zzap zzbch_zzap) {
            zzbu();
            ((zzbch$zzau) this.zza).zzK(zzbch_zzap);
            return this;
        }

        public zza zzh(zzbch$zzaw.zza zzaVar) {
            zzbu();
            ((zzbch$zzau) this.zza).zzL((zzbch$zzaw) zzaVar.zzbr());
            return this;
        }

        public zza zzi(zzbch$zzaw zzbch_zzaw) {
            zzbu();
            ((zzbch$zzau) this.zza).zzL(zzbch_zzaw);
            return this;
        }

        public zza zzj(zzbch$zzap.zza zzaVar) {
            zzbu();
            ((zzbch$zzau) this.zza).zzM((zzbch$zzap) zzaVar.zzbr());
            return this;
        }

        public zza zzk(zzbch$zzap zzbch_zzap) {
            zzbu();
            ((zzbch$zzau) this.zza).zzM(zzbch_zzap);
            return this;
        }

        public zza zzl(zzbch.zzq zzqVar) {
            zzbu();
            ((zzbch$zzau) this.zza).zzN(zzqVar);
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzG() {
        this.zzh = null;
        this.zzf &= -3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzH() {
        this.zzi = null;
        this.zzf &= -5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzI() {
        this.zzf &= -2;
        this.zzg = AdError.NETWORK_ERROR_CODE;
    }

    public static zzbch$zzau zzg() {
        return zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzav
    public boolean zzn() {
        return (this.zzf & 2) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzav
    public boolean zzo() {
        return (this.zzf & 4) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzav
    public boolean zzp() {
        return (this.zzf & 1) != 0;
    }

    static {
        zzbch$zzau zzbch_zzau = new zzbch$zzau();
        zzd = zzbch_zzau;
        zzgyv.zzbZ(zzbch$zzau.class, zzbch_zzau);
    }

    public static zza zzc() {
        return (zza) zzd.zzaZ();
    }

    public static zza zzd(zzbch$zzau zzbch_zzau) {
        return (zza) zzd.zzba(zzbch_zzau);
    }

    public static zzbch$zzau zzh(InputStream inputStream) throws IOException {
        return (zzbch$zzau) zzgyv.zzbk(zzd, inputStream);
    }

    public static zzbch$zzau zzi(InputStream inputStream, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzau) zzgyv.zzbl(zzd, inputStream, zzgyfVar);
    }

    public static zzbch$zzau zzj(zzgxn zzgxnVar) throws zzgzk {
        return (zzbch$zzau) zzgyv.zzbm(zzd, zzgxnVar);
    }

    public static zzbch$zzau zzk(zzgxt zzgxtVar) throws IOException {
        return (zzbch$zzau) zzgyv.zzbn(zzd, zzgxtVar);
    }

    public static zzbch$zzau zzl(InputStream inputStream) throws IOException {
        return (zzbch$zzau) zzgyv.zzbo(zzd, inputStream);
    }

    public static zzbch$zzau zzq(ByteBuffer byteBuffer) throws zzgzk {
        return (zzbch$zzau) zzgyv.zzbp(zzd, byteBuffer);
    }

    public static zzbch$zzau zzr(byte[] bArr) throws zzgzk {
        return (zzbch$zzau) zzgyv.zzbq(zzd, bArr);
    }

    public static zzbch$zzau zzs(zzgxn zzgxnVar, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzau) zzgyv.zzbr(zzd, zzgxnVar, zzgyfVar);
    }

    public static zzbch$zzau zzt(zzgxt zzgxtVar, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzau) zzgyv.zzbs(zzd, zzgxtVar, zzgyfVar);
    }

    public static zzbch$zzau zzu(InputStream inputStream, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzau) zzgyv.zzbu(zzd, inputStream, zzgyfVar);
    }

    public static zzbch$zzau zzv(ByteBuffer byteBuffer, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzau) zzgyv.zzbv(zzd, byteBuffer, zzgyfVar);
    }

    public static zzbch$zzau zzw(byte[] bArr, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzau) zzgyv.zzbx(zzd, bArr, zzgyfVar);
    }

    public static zzhao<zzbch$zzau> zzx() {
        return zzd.zzbN();
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzav
    public zzbch.zzq zza() {
        zzbch.zzq zzqVarZzb = zzbch.zzq.zzb(this.zzg);
        return zzqVarZzb == null ? zzbch.zzq.zzc : zzqVarZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzav
    public zzbch$zzap zzb() {
        zzbch$zzap zzbch_zzap = this.zzi;
        return zzbch_zzap == null ? zzbch$zzap.zzi() : zzbch_zzap;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzav
    public zzbch$zzaw zzm() {
        zzbch$zzaw zzbch_zzaw = this.zzh;
        return zzbch_zzaw == null ? zzbch$zzaw.zzg() : zzbch_zzaw;
    }

    private zzbch$zzau() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzJ(zzbch$zzaw zzbch_zzaw) {
        zzbch_zzaw.getClass();
        zzbch$zzaw zzbch_zzaw2 = this.zzh;
        if (zzbch_zzaw2 != null && zzbch_zzaw2 != zzbch$zzaw.zzg()) {
            zzbch$zzaw.zza zzaVarZzb = zzbch$zzaw.zzb(zzbch_zzaw2);
            zzaVarZzb.zzbj(zzbch_zzaw);
            zzbch_zzaw = (zzbch$zzaw) zzaVarZzb.zzbs();
        }
        this.zzh = zzbch_zzaw;
        this.zzf |= 2;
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
    public void zzL(zzbch$zzaw zzbch_zzaw) {
        zzbch_zzaw.getClass();
        this.zzh = zzbch_zzaw;
        this.zzf |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzM(zzbch$zzap zzbch_zzap) {
        zzbch_zzap.getClass();
        this.zzi = zzbch_zzap;
        this.zzf |= 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzN(zzbch.zzq zzqVar) {
        this.zzg = zzqVar.zza();
        this.zzf |= 1;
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
                                zzhao<zzbch$zzau> zzgyqVar = zze;
                                if (zzgyqVar == null) {
                                    synchronized (zzbch$zzau.class) {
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
                return new zzbch$zzau();
            }
            return zzgyv.zzbQ(zzd, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"zzf", "zzg", zzbch.zzq.zze(), "zzh", "zzi"});
        }
        return (byte) 1;
    }
}
