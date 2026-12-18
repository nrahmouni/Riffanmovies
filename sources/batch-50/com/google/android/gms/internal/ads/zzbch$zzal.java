package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzbch$zzal extends zzgyv<zzbch$zzal, zza> implements zzbch$zzam {
    public static final int zza = 1;
    public static final int zzb = 2;
    private static final zzbch$zzal zzc;
    private static volatile zzhao<zzbch$zzal> zzd;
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

    public static zzbch$zzal zzi() {
        return zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzam
    public int zza() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzam
    public int zzb() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzam
    public boolean zzg() {
        return (this.zze & 2) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzam
    public boolean zzh() {
        return (this.zze & 1) != 0;
    }

    static {
        zzbch$zzal zzbch_zzal = new zzbch$zzal();
        zzc = zzbch_zzal;
        zzgyv.zzbZ(zzbch$zzal.class, zzbch_zzal);
    }

    public static zza zzc() {
        return (zza) zzc.zzaZ();
    }

    public static zza zzd(zzbch$zzal zzbch_zzal) {
        return (zza) zzc.zzba(zzbch_zzal);
    }

    public static zzbch$zzal zzj(InputStream inputStream) throws IOException {
        return (zzbch$zzal) zzgyv.zzbk(zzc, inputStream);
    }

    public static zzbch$zzal zzk(InputStream inputStream, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzal) zzgyv.zzbl(zzc, inputStream, zzgyfVar);
    }

    public static zzbch$zzal zzl(zzgxn zzgxnVar) throws zzgzk {
        return (zzbch$zzal) zzgyv.zzbm(zzc, zzgxnVar);
    }

    public static zzbch$zzal zzm(zzgxt zzgxtVar) throws IOException {
        return (zzbch$zzal) zzgyv.zzbn(zzc, zzgxtVar);
    }

    public static zzbch$zzal zzn(InputStream inputStream) throws IOException {
        return (zzbch$zzal) zzgyv.zzbo(zzc, inputStream);
    }

    public static zzbch$zzal zzo(ByteBuffer byteBuffer) throws zzgzk {
        return (zzbch$zzal) zzgyv.zzbp(zzc, byteBuffer);
    }

    public static zzbch$zzal zzp(byte[] bArr) throws zzgzk {
        return (zzbch$zzal) zzgyv.zzbq(zzc, bArr);
    }

    public static zzbch$zzal zzq(zzgxn zzgxnVar, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzal) zzgyv.zzbr(zzc, zzgxnVar, zzgyfVar);
    }

    public static zzbch$zzal zzr(zzgxt zzgxtVar, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzal) zzgyv.zzbs(zzc, zzgxtVar, zzgyfVar);
    }

    public static zzbch$zzal zzs(InputStream inputStream, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzal) zzgyv.zzbu(zzc, inputStream, zzgyfVar);
    }

    public static zzbch$zzal zzt(ByteBuffer byteBuffer, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzal) zzgyv.zzbv(zzc, byteBuffer, zzgyfVar);
    }

    public static zzbch$zzal zzu(byte[] bArr, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzal) zzgyv.zzbx(zzc, bArr, zzgyfVar);
    }

    public static zzhao<zzbch$zzal> zzv() {
        return zzc.zzbN();
    }

    private zzbch$zzal() {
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
                                zzhao<zzbch$zzal> zzgyqVar = zzd;
                                if (zzgyqVar == null) {
                                    synchronized (zzbch$zzal.class) {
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
                return new zzbch$zzal();
            }
            return zzgyv.zzbQ(zzc, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001", new Object[]{"zze", "zzf", "zzg"});
        }
        return (byte) 1;
    }
}
