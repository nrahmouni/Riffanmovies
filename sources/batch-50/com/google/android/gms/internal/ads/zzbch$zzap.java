package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzbch$zzap extends zzgyv<zzbch$zzap, zza> implements zzbch$zzaq {
    public static final int zza = 1;
    public static final int zzb = 2;
    private static final zzbch$zzap zzc;
    private static volatile zzhao<zzbch$zzap> zzd;
    private int zze;
    private int zzf;
    private int zzg;

    /* JADX INFO: Access modifiers changed from: private */
    public void zzA() {
        this.zze &= -3;
        this.zzg = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzB() {
        this.zze &= -2;
        this.zzf = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzC(int i) {
        this.zze |= 2;
        this.zzg = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzD(int i) {
        this.zze |= 1;
        this.zzf = i;
    }

    public static zzbch$zzap zzi() {
        return zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzaq
    public int zza() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzaq
    public int zzb() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzaq
    public boolean zzg() {
        return (this.zze & 2) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzaq
    public boolean zzh() {
        return (this.zze & 1) != 0;
    }

    static {
        zzbch$zzap zzbch_zzap = new zzbch$zzap();
        zzc = zzbch_zzap;
        zzgyv.zzbZ(zzbch$zzap.class, zzbch_zzap);
    }

    public static zza zzc() {
        return (zza) zzc.zzaZ();
    }

    public static zza zzd(zzbch$zzap zzbch_zzap) {
        return (zza) zzc.zzba(zzbch_zzap);
    }

    public static zzbch$zzap zzj(InputStream inputStream) throws IOException {
        return (zzbch$zzap) zzgyv.zzbk(zzc, inputStream);
    }

    public static zzbch$zzap zzk(InputStream inputStream, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzap) zzgyv.zzbl(zzc, inputStream, zzgyfVar);
    }

    public static zzbch$zzap zzl(zzgxn zzgxnVar) throws zzgzk {
        return (zzbch$zzap) zzgyv.zzbm(zzc, zzgxnVar);
    }

    public static zzbch$zzap zzm(zzgxt zzgxtVar) throws IOException {
        return (zzbch$zzap) zzgyv.zzbn(zzc, zzgxtVar);
    }

    public static zzbch$zzap zzn(InputStream inputStream) throws IOException {
        return (zzbch$zzap) zzgyv.zzbo(zzc, inputStream);
    }

    public static zzbch$zzap zzo(ByteBuffer byteBuffer) throws zzgzk {
        return (zzbch$zzap) zzgyv.zzbp(zzc, byteBuffer);
    }

    public static zzbch$zzap zzp(byte[] bArr) throws zzgzk {
        return (zzbch$zzap) zzgyv.zzbq(zzc, bArr);
    }

    public static zzbch$zzap zzq(zzgxn zzgxnVar, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzap) zzgyv.zzbr(zzc, zzgxnVar, zzgyfVar);
    }

    public static zzbch$zzap zzr(zzgxt zzgxtVar, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzap) zzgyv.zzbs(zzc, zzgxtVar, zzgyfVar);
    }

    public static zzbch$zzap zzs(InputStream inputStream, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzap) zzgyv.zzbu(zzc, inputStream, zzgyfVar);
    }

    public static zzbch$zzap zzt(ByteBuffer byteBuffer, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzap) zzgyv.zzbv(zzc, byteBuffer, zzgyfVar);
    }

    public static zzbch$zzap zzu(byte[] bArr, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzap) zzgyv.zzbx(zzc, bArr, zzgyfVar);
    }

    public static zzhao<zzbch$zzap> zzv() {
        return zzc.zzbN();
    }

    private zzbch$zzap() {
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
                                zzhao<zzbch$zzap> zzgyqVar = zzd;
                                if (zzgyqVar == null) {
                                    synchronized (zzbch$zzap.class) {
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
                    return new zza(null);
                }
                return new zzbch$zzap();
            }
            return zzgyv.zzbQ(zzc, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001", new Object[]{"zze", "zzf", "zzg"});
        }
        return (byte) 1;
    }
}
