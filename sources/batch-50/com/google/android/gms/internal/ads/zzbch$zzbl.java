package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzbch$zzbl extends zzgyv<zzbch$zzbl, zza> implements zzbch$zzbm {
    public static final int zza = 1;
    public static final int zzb = 2;
    private static final zzbch$zzbl zzc;
    private static volatile zzhao<zzbch$zzbl> zzd;
    private int zze;
    private boolean zzf;
    private int zzg;

    /* JADX INFO: Access modifiers changed from: private */
    public void zzA() {
        this.zze &= -2;
        this.zzf = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzB() {
        this.zze &= -3;
        this.zzg = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzC(boolean z) {
        this.zze |= 1;
        this.zzf = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzD(int i) {
        this.zze |= 2;
        this.zzg = i;
    }

    public static zzbch$zzbl zzi() {
        return zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzbm
    public int zza() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzbm
    public boolean zzf() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzbm
    public boolean zzg() {
        return (this.zze & 1) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzbm
    public boolean zzh() {
        return (this.zze & 2) != 0;
    }

    static {
        zzbch$zzbl zzbch_zzbl = new zzbch$zzbl();
        zzc = zzbch_zzbl;
        zzgyv.zzbZ(zzbch$zzbl.class, zzbch_zzbl);
    }

    public static zza zzb() {
        return (zza) zzc.zzaZ();
    }

    public static zza zzc(zzbch$zzbl zzbch_zzbl) {
        return (zza) zzc.zzba(zzbch_zzbl);
    }

    public static zzbch$zzbl zzj(InputStream inputStream) throws IOException {
        return (zzbch$zzbl) zzgyv.zzbk(zzc, inputStream);
    }

    public static zzbch$zzbl zzk(InputStream inputStream, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzbl) zzgyv.zzbl(zzc, inputStream, zzgyfVar);
    }

    public static zzbch$zzbl zzl(zzgxn zzgxnVar) throws zzgzk {
        return (zzbch$zzbl) zzgyv.zzbm(zzc, zzgxnVar);
    }

    public static zzbch$zzbl zzm(zzgxt zzgxtVar) throws IOException {
        return (zzbch$zzbl) zzgyv.zzbn(zzc, zzgxtVar);
    }

    public static zzbch$zzbl zzn(InputStream inputStream) throws IOException {
        return (zzbch$zzbl) zzgyv.zzbo(zzc, inputStream);
    }

    public static zzbch$zzbl zzo(ByteBuffer byteBuffer) throws zzgzk {
        return (zzbch$zzbl) zzgyv.zzbp(zzc, byteBuffer);
    }

    public static zzbch$zzbl zzp(byte[] bArr) throws zzgzk {
        return (zzbch$zzbl) zzgyv.zzbq(zzc, bArr);
    }

    public static zzbch$zzbl zzq(zzgxn zzgxnVar, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzbl) zzgyv.zzbr(zzc, zzgxnVar, zzgyfVar);
    }

    public static zzbch$zzbl zzr(zzgxt zzgxtVar, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzbl) zzgyv.zzbs(zzc, zzgxtVar, zzgyfVar);
    }

    public static zzbch$zzbl zzs(InputStream inputStream, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzbl) zzgyv.zzbu(zzc, inputStream, zzgyfVar);
    }

    public static zzbch$zzbl zzt(ByteBuffer byteBuffer, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzbl) zzgyv.zzbv(zzc, byteBuffer, zzgyfVar);
    }

    public static zzbch$zzbl zzu(byte[] bArr, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzbl) zzgyv.zzbx(zzc, bArr, zzgyfVar);
    }

    public static zzhao<zzbch$zzbl> zzv() {
        return zzc.zzbN();
    }

    private zzbch$zzbl() {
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
                                zzhao<zzbch$zzbl> zzgyqVar = zzd;
                                if (zzgyqVar == null) {
                                    synchronized (zzbch$zzbl.class) {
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
                return new zzbch$zzbl();
            }
            return zzgyv.zzbQ(zzc, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဇ\u0000\u0002င\u0001", new Object[]{"zze", "zzf", "zzg"});
        }
        return (byte) 1;
    }
}
