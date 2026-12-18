package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzbch$zzar extends zzgyv<zzbch$zzar, zza> implements zzbch$zzas {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    private static final zzbch$zzar zzd;
    private static volatile zzhao<zzbch$zzar> zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;

    /* JADX INFO: Access modifiers changed from: private */
    public void zzE() {
        this.zzf &= -2;
        this.zzg = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzF() {
        this.zzf &= -5;
        this.zzi = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzG() {
        this.zzf &= -3;
        this.zzh = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzH(int i) {
        this.zzf |= 1;
        this.zzg = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzI(int i) {
        this.zzf |= 4;
        this.zzi = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzJ(int i) {
        this.zzf |= 2;
        this.zzh = i;
    }

    public static zzbch$zzar zzh() {
        return zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzas
    public int zza() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzas
    public int zzb() {
        return this.zzi;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzas
    public int zzc() {
        return this.zzh;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzas
    public boolean zzj() {
        return (this.zzf & 1) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzas
    public boolean zzk() {
        return (this.zzf & 4) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzas
    public boolean zzl() {
        return (this.zzf & 2) != 0;
    }

    static {
        zzbch$zzar zzbch_zzar = new zzbch$zzar();
        zzd = zzbch_zzar;
        zzgyv.zzbZ(zzbch$zzar.class, zzbch_zzar);
    }

    public static zza zzd() {
        return (zza) zzd.zzaZ();
    }

    public static zza zzf(zzbch$zzar zzbch_zzar) {
        return (zza) zzd.zzba(zzbch_zzar);
    }

    public static zzbch$zzar zzi(InputStream inputStream) throws IOException {
        return (zzbch$zzar) zzgyv.zzbk(zzd, inputStream);
    }

    public static zzbch$zzar zzm(InputStream inputStream, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzar) zzgyv.zzbl(zzd, inputStream, zzgyfVar);
    }

    public static zzbch$zzar zzn(zzgxn zzgxnVar) throws zzgzk {
        return (zzbch$zzar) zzgyv.zzbm(zzd, zzgxnVar);
    }

    public static zzbch$zzar zzo(zzgxt zzgxtVar) throws IOException {
        return (zzbch$zzar) zzgyv.zzbn(zzd, zzgxtVar);
    }

    public static zzbch$zzar zzp(InputStream inputStream) throws IOException {
        return (zzbch$zzar) zzgyv.zzbo(zzd, inputStream);
    }

    public static zzbch$zzar zzq(ByteBuffer byteBuffer) throws zzgzk {
        return (zzbch$zzar) zzgyv.zzbp(zzd, byteBuffer);
    }

    public static zzbch$zzar zzr(byte[] bArr) throws zzgzk {
        return (zzbch$zzar) zzgyv.zzbq(zzd, bArr);
    }

    public static zzbch$zzar zzs(zzgxn zzgxnVar, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzar) zzgyv.zzbr(zzd, zzgxnVar, zzgyfVar);
    }

    public static zzbch$zzar zzt(zzgxt zzgxtVar, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzar) zzgyv.zzbs(zzd, zzgxtVar, zzgyfVar);
    }

    public static zzbch$zzar zzu(InputStream inputStream, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzar) zzgyv.zzbu(zzd, inputStream, zzgyfVar);
    }

    public static zzbch$zzar zzv(ByteBuffer byteBuffer, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzar) zzgyv.zzbv(zzd, byteBuffer, zzgyfVar);
    }

    public static zzbch$zzar zzw(byte[] bArr, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzar) zzgyv.zzbx(zzd, bArr, zzgyfVar);
    }

    public static zzhao<zzbch$zzar> zzx() {
        return zzd.zzbN();
    }

    private zzbch$zzar() {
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
                                zzhao<zzbch$zzar> zzgyqVar = zze;
                                if (zzgyqVar == null) {
                                    synchronized (zzbch$zzar.class) {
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
                    return new zza(null);
                }
                return new zzbch$zzar();
            }
            return zzgyv.zzbQ(zzd, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002", new Object[]{"zzf", "zzg", "zzh", "zzi"});
        }
        return (byte) 1;
    }
}
