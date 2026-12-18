package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzbch$zzai extends zzgyv<zzbch$zzai, zza> implements zzbch$zzaj {
    public static final int zza = 1;
    public static final int zzb = 2;
    private static final zzbch$zzai zzc;
    private static volatile zzhao<zzbch$zzai> zzd;
    private int zze;
    private int zzf;
    private int zzg;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
    public final class zza extends zzgyp<zzbch$zzai, zza> implements zzbch$zzaj {
        @Override // com.google.android.gms.internal.ads.zzbch$zzaj
        public int zza() {
            return ((zzbch$zzai) this.zza).zza();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzaj
        public int zzb() {
            return ((zzbch$zzai) this.zza).zzb();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzaj
        public boolean zzg() {
            return ((zzbch$zzai) this.zza).zzg();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzaj
        public boolean zzh() {
            return ((zzbch$zzai) this.zza).zzh();
        }

        private zza() {
            super(zzbch$zzai.zzc);
        }

        public zza zzc() {
            zzbu();
            ((zzbch$zzai) this.zza).zzA();
            return this;
        }

        public zza zzd() {
            zzbu();
            ((zzbch$zzai) this.zza).zzB();
            return this;
        }

        public zza zze(int i) {
            zzbu();
            ((zzbch$zzai) this.zza).zzC(i);
            return this;
        }

        public zza zzf(int i) {
            zzbu();
            ((zzbch$zzai) this.zza).zzD(i);
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzA() {
        this.zze &= -2;
        this.zzf = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzB() {
        this.zze &= -3;
        this.zzg = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzC(int i) {
        this.zze |= 1;
        this.zzf = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzD(int i) {
        this.zze |= 2;
        this.zzg = i;
    }

    public static zzbch$zzai zzi() {
        return zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzaj
    public int zza() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzaj
    public int zzb() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzaj
    public boolean zzg() {
        return (this.zze & 1) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzaj
    public boolean zzh() {
        return (this.zze & 2) != 0;
    }

    static {
        zzbch$zzai zzbch_zzai = new zzbch$zzai();
        zzc = zzbch_zzai;
        zzgyv.zzbZ(zzbch$zzai.class, zzbch_zzai);
    }

    public static zza zzc() {
        return (zza) zzc.zzaZ();
    }

    public static zza zzd(zzbch$zzai zzbch_zzai) {
        return (zza) zzc.zzba(zzbch_zzai);
    }

    public static zzbch$zzai zzj(InputStream inputStream) throws IOException {
        return (zzbch$zzai) zzgyv.zzbk(zzc, inputStream);
    }

    public static zzbch$zzai zzk(InputStream inputStream, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzai) zzgyv.zzbl(zzc, inputStream, zzgyfVar);
    }

    public static zzbch$zzai zzl(zzgxn zzgxnVar) throws zzgzk {
        return (zzbch$zzai) zzgyv.zzbm(zzc, zzgxnVar);
    }

    public static zzbch$zzai zzm(zzgxt zzgxtVar) throws IOException {
        return (zzbch$zzai) zzgyv.zzbn(zzc, zzgxtVar);
    }

    public static zzbch$zzai zzn(InputStream inputStream) throws IOException {
        return (zzbch$zzai) zzgyv.zzbo(zzc, inputStream);
    }

    public static zzbch$zzai zzo(ByteBuffer byteBuffer) throws zzgzk {
        return (zzbch$zzai) zzgyv.zzbp(zzc, byteBuffer);
    }

    public static zzbch$zzai zzp(byte[] bArr) throws zzgzk {
        return (zzbch$zzai) zzgyv.zzbq(zzc, bArr);
    }

    public static zzbch$zzai zzq(zzgxn zzgxnVar, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzai) zzgyv.zzbr(zzc, zzgxnVar, zzgyfVar);
    }

    public static zzbch$zzai zzr(zzgxt zzgxtVar, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzai) zzgyv.zzbs(zzc, zzgxtVar, zzgyfVar);
    }

    public static zzbch$zzai zzs(InputStream inputStream, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzai) zzgyv.zzbu(zzc, inputStream, zzgyfVar);
    }

    public static zzbch$zzai zzt(ByteBuffer byteBuffer, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzai) zzgyv.zzbv(zzc, byteBuffer, zzgyfVar);
    }

    public static zzbch$zzai zzu(byte[] bArr, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzai) zzgyv.zzbx(zzc, bArr, zzgyfVar);
    }

    public static zzhao<zzbch$zzai> zzv() {
        return zzc.zzbN();
    }

    private zzbch$zzai() {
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
                                zzhao<zzbch$zzai> zzgyqVar = zzd;
                                if (zzgyqVar == null) {
                                    synchronized (zzbch$zzai.class) {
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
                    return new zza();
                }
                return new zzbch$zzai();
            }
            return zzgyv.zzbQ(zzc, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001", new Object[]{"zze", "zzf", "zzg"});
        }
        return (byte) 1;
    }
}
