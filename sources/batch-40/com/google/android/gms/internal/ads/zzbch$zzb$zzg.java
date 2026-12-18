package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class zzbch$zzb$zzg extends zzgyv<zzbch$zzb$zzg, zza> implements zzbch$zzb$zzh {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    private static final zzbch$zzb$zzg zzd;
    private static volatile zzhao<zzbch$zzb$zzg> zze;
    private int zzf;
    private boolean zzg;
    private boolean zzh;
    private int zzi;

    /* JADX INFO: Access modifiers changed from: private */
    public void zzE() {
        this.zzf &= -2;
        this.zzg = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzF() {
        this.zzf &= -3;
        this.zzh = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzG() {
        this.zzf &= -5;
        this.zzi = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzH(boolean z) {
        this.zzf |= 1;
        this.zzg = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzI(boolean z) {
        this.zzf |= 2;
        this.zzh = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzJ(int i) {
        this.zzf |= 4;
        this.zzi = i;
    }

    public static zzbch$zzb$zzg zzf() {
        return zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzb$zzh
    public int zza() {
        return this.zzi;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzb$zzh
    public boolean zzh() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzb$zzh
    public boolean zzi() {
        return this.zzh;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzb$zzh
    public boolean zzj() {
        return (this.zzf & 1) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzb$zzh
    public boolean zzk() {
        return (this.zzf & 2) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzb$zzh
    public boolean zzl() {
        return (this.zzf & 4) != 0;
    }

    static {
        zzbch$zzb$zzg zzbch_zzb_zzg = new zzbch$zzb$zzg();
        zzd = zzbch_zzb_zzg;
        zzgyv.zzbZ(zzbch$zzb$zzg.class, zzbch_zzb_zzg);
    }

    public static zza zzb() {
        return (zza) zzd.zzaZ();
    }

    public static zza zzc(zzbch$zzb$zzg zzbch_zzb_zzg) {
        return (zza) zzd.zzba(zzbch_zzb_zzg);
    }

    public static zzbch$zzb$zzg zzg(InputStream inputStream) throws IOException {
        return (zzbch$zzb$zzg) zzgyv.zzbk(zzd, inputStream);
    }

    public static zzbch$zzb$zzg zzm(InputStream inputStream, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzb$zzg) zzgyv.zzbl(zzd, inputStream, zzgyfVar);
    }

    public static zzbch$zzb$zzg zzn(zzgxn zzgxnVar) throws zzgzk {
        return (zzbch$zzb$zzg) zzgyv.zzbm(zzd, zzgxnVar);
    }

    public static zzbch$zzb$zzg zzo(zzgxt zzgxtVar) throws IOException {
        return (zzbch$zzb$zzg) zzgyv.zzbn(zzd, zzgxtVar);
    }

    public static zzbch$zzb$zzg zzp(InputStream inputStream) throws IOException {
        return (zzbch$zzb$zzg) zzgyv.zzbo(zzd, inputStream);
    }

    public static zzbch$zzb$zzg zzq(ByteBuffer byteBuffer) throws zzgzk {
        return (zzbch$zzb$zzg) zzgyv.zzbp(zzd, byteBuffer);
    }

    public static zzbch$zzb$zzg zzr(byte[] bArr) throws zzgzk {
        return (zzbch$zzb$zzg) zzgyv.zzbq(zzd, bArr);
    }

    public static zzbch$zzb$zzg zzs(zzgxn zzgxnVar, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzb$zzg) zzgyv.zzbr(zzd, zzgxnVar, zzgyfVar);
    }

    public static zzbch$zzb$zzg zzt(zzgxt zzgxtVar, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzb$zzg) zzgyv.zzbs(zzd, zzgxtVar, zzgyfVar);
    }

    public static zzbch$zzb$zzg zzu(InputStream inputStream, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzb$zzg) zzgyv.zzbu(zzd, inputStream, zzgyfVar);
    }

    public static zzbch$zzb$zzg zzv(ByteBuffer byteBuffer, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzb$zzg) zzgyv.zzbv(zzd, byteBuffer, zzgyfVar);
    }

    public static zzbch$zzb$zzg zzw(byte[] bArr, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzb$zzg) zzgyv.zzbx(zzd, bArr, zzgyfVar);
    }

    public static zzhao<zzbch$zzb$zzg> zzx() {
        return zzd.zzbN();
    }

    private zzbch$zzb$zzg() {
    }

    public final Object zzdd(zzgyu zzgyuVar, Object obj, Object obj2) {
        int iOrdinal = zzgyuVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    if (iOrdinal != 4) {
                        if (iOrdinal != 5) {
                            if (iOrdinal == 6) {
                                zzhao<zzbch$zzb$zzg> zzgyqVar = zze;
                                if (zzgyqVar == null) {
                                    synchronized (zzbch$zzb$zzg.class) {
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
                return new zzbch$zzb$zzg();
            }
            return zzgyv.zzbQ(zzd, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဋ\u0002", new Object[]{"zzf", "zzg", "zzh", "zzi"});
        }
        return (byte) 1;
    }
}
