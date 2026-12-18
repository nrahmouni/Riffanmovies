package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzbch$zzaw extends zzgyv<zzbch$zzaw, zza> implements zzbch$zzax {
    public static final int zza = 1;
    private static final zzbch$zzaw zzb;
    private static volatile zzhao<zzbch$zzaw> zzc;
    private int zzd;
    private int zze;

    public static zzbch$zzaw zzg() {
        return zzb;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzw() {
        this.zzd &= -2;
        this.zze = 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzax
    public boolean zzd() {
        return (this.zzd & 1) != 0;
    }

    static {
        zzbch$zzaw zzbch_zzaw = new zzbch$zzaw();
        zzb = zzbch_zzaw;
        zzgyv.zzbZ(zzbch$zzaw.class, zzbch_zzaw);
    }

    public static zza zza() {
        return (zza) zzb.zzaZ();
    }

    public static zza zzb(zzbch$zzaw zzbch_zzaw) {
        return (zza) zzb.zzba(zzbch_zzaw);
    }

    public static zzbch$zzaw zzh(InputStream inputStream) throws IOException {
        return (zzbch$zzaw) zzgyv.zzbk(zzb, inputStream);
    }

    public static zzbch$zzaw zzi(InputStream inputStream, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzaw) zzgyv.zzbl(zzb, inputStream, zzgyfVar);
    }

    public static zzbch$zzaw zzj(zzgxn zzgxnVar) throws zzgzk {
        return (zzbch$zzaw) zzgyv.zzbm(zzb, zzgxnVar);
    }

    public static zzbch$zzaw zzk(zzgxt zzgxtVar) throws IOException {
        return (zzbch$zzaw) zzgyv.zzbn(zzb, zzgxtVar);
    }

    public static zzbch$zzaw zzl(InputStream inputStream) throws IOException {
        return (zzbch$zzaw) zzgyv.zzbo(zzb, inputStream);
    }

    public static zzbch$zzaw zzm(ByteBuffer byteBuffer) throws zzgzk {
        return (zzbch$zzaw) zzgyv.zzbp(zzb, byteBuffer);
    }

    public static zzbch$zzaw zzn(byte[] bArr) throws zzgzk {
        return (zzbch$zzaw) zzgyv.zzbq(zzb, bArr);
    }

    public static zzbch$zzaw zzo(zzgxn zzgxnVar, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzaw) zzgyv.zzbr(zzb, zzgxnVar, zzgyfVar);
    }

    public static zzbch$zzaw zzp(zzgxt zzgxtVar, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzaw) zzgyv.zzbs(zzb, zzgxtVar, zzgyfVar);
    }

    public static zzbch$zzaw zzq(InputStream inputStream, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzaw) zzgyv.zzbu(zzb, inputStream, zzgyfVar);
    }

    public static zzbch$zzaw zzr(ByteBuffer byteBuffer, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzaw) zzgyv.zzbv(zzb, byteBuffer, zzgyfVar);
    }

    public static zzbch$zzaw zzs(byte[] bArr, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzaw) zzgyv.zzbx(zzb, bArr, zzgyfVar);
    }

    public static zzhao<zzbch$zzaw> zzt() {
        return zzb.zzbN();
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzax
    public zzb zzc() {
        zzb zzbVarZzb = zzb.zzb(this.zze);
        return zzbVarZzb == null ? zzb.zza : zzbVarZzb;
    }

    private zzbch$zzaw() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzx(zzb zzbVar) {
        this.zze = zzbVar.zza();
        this.zzd |= 1;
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
                                zzhao<zzbch$zzaw> zzgyqVar = zzc;
                                if (zzgyqVar == null) {
                                    synchronized (zzbch$zzaw.class) {
                                        zzgyqVar = zzc;
                                        if (zzgyqVar == null) {
                                            zzgyqVar = new zzgyq<>(zzb);
                                            zzc = zzgyqVar;
                                        }
                                    }
                                }
                                return zzgyqVar;
                            }
                            throw null;
                        }
                        return zzb;
                    }
                    return new zza(null);
                }
                return new zzbch$zzaw();
            }
            return zzgyv.zzbQ(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", zzb.zze()});
        }
        return (byte) 1;
    }
}
