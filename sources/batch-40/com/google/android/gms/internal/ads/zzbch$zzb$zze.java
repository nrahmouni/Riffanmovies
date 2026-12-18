package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class zzbch$zzb$zze extends zzgyv<zzbch$zzb$zze, zza> implements zzbch$zzb$zzf {
    public static final int zza = 1;
    public static final int zzb = 2;
    private static final zzbch$zzb$zze zzc;
    private static volatile zzhao<zzbch$zzb$zze> zzd;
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

    public static zzbch$zzb$zze zzi() {
        return zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzb$zzf
    public int zza() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzb$zzf
    public boolean zzf() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzb$zzf
    public boolean zzg() {
        return (this.zze & 1) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzb$zzf
    public boolean zzh() {
        return (this.zze & 2) != 0;
    }

    static {
        zzbch$zzb$zze zzbch_zzb_zze = new zzbch$zzb$zze();
        zzc = zzbch_zzb_zze;
        zzgyv.zzbZ(zzbch$zzb$zze.class, zzbch_zzb_zze);
    }

    public static zza zzb() {
        return (zza) zzc.zzaZ();
    }

    public static zza zzc(zzbch$zzb$zze zzbch_zzb_zze) {
        return (zza) zzc.zzba(zzbch_zzb_zze);
    }

    public static zzbch$zzb$zze zzj(InputStream inputStream) throws IOException {
        return (zzbch$zzb$zze) zzgyv.zzbk(zzc, inputStream);
    }

    public static zzbch$zzb$zze zzk(InputStream inputStream, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzb$zze) zzgyv.zzbl(zzc, inputStream, zzgyfVar);
    }

    public static zzbch$zzb$zze zzl(zzgxn zzgxnVar) throws zzgzk {
        return (zzbch$zzb$zze) zzgyv.zzbm(zzc, zzgxnVar);
    }

    public static zzbch$zzb$zze zzm(zzgxt zzgxtVar) throws IOException {
        return (zzbch$zzb$zze) zzgyv.zzbn(zzc, zzgxtVar);
    }

    public static zzbch$zzb$zze zzn(InputStream inputStream) throws IOException {
        return (zzbch$zzb$zze) zzgyv.zzbo(zzc, inputStream);
    }

    public static zzbch$zzb$zze zzo(ByteBuffer byteBuffer) throws zzgzk {
        return (zzbch$zzb$zze) zzgyv.zzbp(zzc, byteBuffer);
    }

    public static zzbch$zzb$zze zzp(byte[] bArr) throws zzgzk {
        return (zzbch$zzb$zze) zzgyv.zzbq(zzc, bArr);
    }

    public static zzbch$zzb$zze zzq(zzgxn zzgxnVar, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzb$zze) zzgyv.zzbr(zzc, zzgxnVar, zzgyfVar);
    }

    public static zzbch$zzb$zze zzr(zzgxt zzgxtVar, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzb$zze) zzgyv.zzbs(zzc, zzgxtVar, zzgyfVar);
    }

    public static zzbch$zzb$zze zzs(InputStream inputStream, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzb$zze) zzgyv.zzbu(zzc, inputStream, zzgyfVar);
    }

    public static zzbch$zzb$zze zzt(ByteBuffer byteBuffer, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzb$zze) zzgyv.zzbv(zzc, byteBuffer, zzgyfVar);
    }

    public static zzbch$zzb$zze zzu(byte[] bArr, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzb$zze) zzgyv.zzbx(zzc, bArr, zzgyfVar);
    }

    public static zzhao<zzbch$zzb$zze> zzv() {
        return zzc.zzbN();
    }

    private zzbch$zzb$zze() {
    }

    public final Object zzdd(zzgyu zzgyuVar, Object obj, Object obj2) {
        int iOrdinal = zzgyuVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    if (iOrdinal != 4) {
                        if (iOrdinal != 5) {
                            if (iOrdinal == 6) {
                                zzhao<zzbch$zzb$zze> zzgyqVar = zzd;
                                if (zzgyqVar == null) {
                                    synchronized (zzbch$zzb$zze.class) {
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
                return new zzbch$zzb$zze();
            }
            return zzgyv.zzbQ(zzc, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဋ\u0001", new Object[]{"zze", "zzf", "zzg"});
        }
        return (byte) 1;
    }
}
