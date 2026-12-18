package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzbch$zzab extends zzgyv<zzbch$zzab, zza> implements zzbch$zzae {
    public static final int zza = 1;
    public static final int zzb = 2;
    private static final zzbch$zzab zzc;
    private static volatile zzhao<zzbch$zzab> zzd;
    private int zze;
    private int zzf;
    private int zzg;

    /* JADX INFO: Access modifiers changed from: private */
    public void zzA() {
        this.zze &= -2;
        this.zzf = 0;
    }

    public static zzbch$zzab zzd() {
        return zzc;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzz() {
        this.zze &= -3;
        this.zzg = 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzae
    public boolean zzg() {
        return (this.zze & 2) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzae
    public boolean zzh() {
        return (this.zze & 1) != 0;
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
    public enum zzb implements zzgyz {
        CELLULAR_NETWORK_TYPE_UNSPECIFIED(0),
        TWO_G(1),
        THREE_G(2),
        LTE(4);

        public static final int zze = 0;
        public static final int zzf = 1;
        public static final int zzg = 2;
        public static final int zzh = 4;
        private static final zzgza<zzb> zzi = new zzgza<zzb>() { // from class: com.google.android.gms.internal.ads.zzbch.zzab.zzb.1
            /* JADX INFO: renamed from: zza, reason: from bridge method before code generation */
            public zzb zzb(int i) {
                return zzb.zzb(i);
            }
        };
        private final int zzk;

        public static zzb zzb(int i) {
            if (i == 0) {
                return CELLULAR_NETWORK_TYPE_UNSPECIFIED;
            }
            if (i == 1) {
                return TWO_G;
            }
            if (i == 2) {
                return THREE_G;
            }
            if (i != 4) {
                return null;
            }
            return LTE;
        }

        public static zzgza<zzb> zzd() {
            return zzi;
        }

        public static zzgzb zze() {
            return zza.zza;
        }

        @Override // java.lang.Enum
        public final String toString() {
            return Integer.toString(this.zzk);
        }

        @Override // com.google.android.gms.internal.ads.zzgyz
        public final int zza() {
            return this.zzk;
        }

        zzb(int i) {
            this.zzk = i;
        }
    }

    static {
        zzbch$zzab zzbch_zzab = new zzbch$zzab();
        zzc = zzbch_zzab;
        zzgyv.zzbZ(zzbch$zzab.class, zzbch_zzab);
    }

    public static zza zza() {
        return (zza) zzc.zzaZ();
    }

    public static zza zzb(zzbch$zzab zzbch_zzab) {
        return (zza) zzc.zzba(zzbch_zzab);
    }

    public static zzbch$zzab zzi(InputStream inputStream) throws IOException {
        return (zzbch$zzab) zzgyv.zzbk(zzc, inputStream);
    }

    public static zzbch$zzab zzj(InputStream inputStream, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzab) zzgyv.zzbl(zzc, inputStream, zzgyfVar);
    }

    public static zzbch$zzab zzk(zzgxn zzgxnVar) throws zzgzk {
        return (zzbch$zzab) zzgyv.zzbm(zzc, zzgxnVar);
    }

    public static zzbch$zzab zzl(zzgxt zzgxtVar) throws IOException {
        return (zzbch$zzab) zzgyv.zzbn(zzc, zzgxtVar);
    }

    public static zzbch$zzab zzm(InputStream inputStream) throws IOException {
        return (zzbch$zzab) zzgyv.zzbo(zzc, inputStream);
    }

    public static zzbch$zzab zzn(ByteBuffer byteBuffer) throws zzgzk {
        return (zzbch$zzab) zzgyv.zzbp(zzc, byteBuffer);
    }

    public static zzbch$zzab zzo(byte[] bArr) throws zzgzk {
        return (zzbch$zzab) zzgyv.zzbq(zzc, bArr);
    }

    public static zzbch$zzab zzp(zzgxn zzgxnVar, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzab) zzgyv.zzbr(zzc, zzgxnVar, zzgyfVar);
    }

    public static zzbch$zzab zzq(zzgxt zzgxtVar, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzab) zzgyv.zzbs(zzc, zzgxtVar, zzgyfVar);
    }

    public static zzbch$zzab zzr(InputStream inputStream, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzab) zzgyv.zzbu(zzc, inputStream, zzgyfVar);
    }

    public static zzbch$zzab zzs(ByteBuffer byteBuffer, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzab) zzgyv.zzbv(zzc, byteBuffer, zzgyfVar);
    }

    public static zzbch$zzab zzt(byte[] bArr, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzab) zzgyv.zzbx(zzc, bArr, zzgyfVar);
    }

    public static zzhao<zzbch$zzab> zzu() {
        return zzc.zzbN();
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzae
    public zzb zze() {
        zzb zzbVarZzb = zzb.zzb(this.zzg);
        return zzbVarZzb == null ? zzb.CELLULAR_NETWORK_TYPE_UNSPECIFIED : zzbVarZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzae
    public zzc zzf() {
        zzc zzcVarZzb = zzc.zzb(this.zzf);
        return zzcVarZzb == null ? zzc.zza : zzcVarZzb;
    }

    private zzbch$zzab() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzB(zzb zzbVar) {
        this.zzg = zzbVar.zza();
        this.zze |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzC(zzc zzcVar) {
        this.zzf = zzcVar.zza();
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
                                zzhao<zzbch$zzab> zzgyqVar = zzd;
                                if (zzgyqVar == null) {
                                    synchronized (zzbch$zzab.class) {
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
                return new zzbch$zzab();
            }
            return zzgyv.zzbQ(zzc, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zze", "zzf", zzc.zze(), "zzg", zzb.zze()});
        }
        return (byte) 1;
    }
}
