package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzbch$zzd extends zzgyv<zzbch$zzd, zzb> implements zzbch$zze {
    public static final int zza = 1;
    public static final int zzb = 2;
    private static final zzbch$zzd zzc;
    private static volatile zzhao<zzbch$zzd> zzd;
    private int zze;
    private int zzf;
    private zzbch.zzal zzg;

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

    public static zzbch$zzd zzf() {
        return zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zze
    public boolean zzi() {
        return (this.zze & 2) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zze
    public boolean zzj() {
        return (this.zze & 1) != 0;
    }

    static {
        zzbch$zzd zzbch_zzd = new zzbch$zzd();
        zzc = zzbch_zzd;
        zzgyv.zzbZ(zzbch$zzd.class, zzbch_zzd);
    }

    public static zzb zzb() {
        return (zzb) zzc.zzaZ();
    }

    public static zzb zzc(zzbch$zzd zzbch_zzd) {
        return (zzb) zzc.zzba(zzbch_zzd);
    }

    public static zzbch$zzd zzg(InputStream inputStream) throws IOException {
        return (zzbch$zzd) zzgyv.zzbk(zzc, inputStream);
    }

    public static zzbch$zzd zzk(InputStream inputStream, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzd) zzgyv.zzbl(zzc, inputStream, zzgyfVar);
    }

    public static zzbch$zzd zzl(zzgxn zzgxnVar) throws zzgzk {
        return (zzbch$zzd) zzgyv.zzbm(zzc, zzgxnVar);
    }

    public static zzbch$zzd zzm(zzgxt zzgxtVar) throws IOException {
        return (zzbch$zzd) zzgyv.zzbn(zzc, zzgxtVar);
    }

    public static zzbch$zzd zzn(InputStream inputStream) throws IOException {
        return (zzbch$zzd) zzgyv.zzbo(zzc, inputStream);
    }

    public static zzbch$zzd zzo(ByteBuffer byteBuffer) throws zzgzk {
        return (zzbch$zzd) zzgyv.zzbp(zzc, byteBuffer);
    }

    public static zzbch$zzd zzp(byte[] bArr) throws zzgzk {
        return (zzbch$zzd) zzgyv.zzbq(zzc, bArr);
    }

    public static zzbch$zzd zzq(zzgxn zzgxnVar, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzd) zzgyv.zzbr(zzc, zzgxnVar, zzgyfVar);
    }

    public static zzbch$zzd zzr(zzgxt zzgxtVar, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzd) zzgyv.zzbs(zzc, zzgxtVar, zzgyfVar);
    }

    public static zzbch$zzd zzs(InputStream inputStream, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzd) zzgyv.zzbu(zzc, inputStream, zzgyfVar);
    }

    public static zzbch$zzd zzt(ByteBuffer byteBuffer, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzd) zzgyv.zzbv(zzc, byteBuffer, zzgyfVar);
    }

    public static zzbch$zzd zzu(byte[] bArr, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzd) zzgyv.zzbx(zzc, bArr, zzgyfVar);
    }

    public static zzhao<zzbch$zzd> zzv() {
        return zzc.zzbN();
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zze
    public zza zza() {
        zza zzaVarZzb = zza.zzb(this.zzf);
        return zzaVarZzb == null ? zza.zza : zzaVarZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zze
    public zzbch.zzal zzh() {
        zzbch.zzal zzalVar = this.zzg;
        return zzalVar == null ? zzbch.zzal.zzi() : zzalVar;
    }

    private zzbch$zzd() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzD(zzbch.zzal zzalVar) {
        zzalVar.getClass();
        zzbch.zzal zzalVar2 = this.zzg;
        if (zzalVar2 != null && zzalVar2 != zzbch.zzal.zzi()) {
            zzbch$zzal$zza zzbch_zzal_zzaZzd = zzbch.zzal.zzd(zzalVar2);
            zzbch_zzal_zzaZzd.zzbj(zzalVar);
            zzalVar = (zzbch.zzal) zzbch_zzal_zzaZzd.zzbo();
        }
        this.zzg = zzalVar;
        this.zze |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzE(zzbch.zzal zzalVar) {
        zzalVar.getClass();
        this.zzg = zzalVar;
        this.zze |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzF(zza zzaVar) {
        this.zzf = zzaVar.zza();
        this.zze |= 1;
    }

    public final Object zzdd(zzgyu zzgyuVar, Object obj, Object obj2) {
        int iOrdinal = zzgyuVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    if (iOrdinal != 4) {
                        if (iOrdinal != 5) {
                            if (iOrdinal == 6) {
                                zzhao<zzbch$zzd> zzgyqVar = zzd;
                                if (zzgyqVar == null) {
                                    synchronized (zzbch$zzd.class) {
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
                    return new zzb(null);
                }
                return new zzbch$zzd();
            }
            return zzgyv.zzbQ(zzc, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001", new Object[]{"zze", "zzf", zza.zze(), "zzg"});
        }
        return (byte) 1;
    }
}
