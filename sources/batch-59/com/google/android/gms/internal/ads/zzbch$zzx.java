package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzbch$zzx extends zzgyv<zzbch$zzx, zza> implements zzbch$zzy {
    public static final int zza = 1;
    public static final int zzb = 2;
    private static final zzbch$zzx zzc;
    private static volatile zzhao<zzbch$zzx> zzd;
    private int zze;
    private int zzf;
    private zzgzd zzg = zzgyv.zzbG();

    /* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
    public final class zza extends zzgyp<zzbch$zzx, zza> implements zzbch$zzy {
        public /* synthetic */ zza(zzbci zzbciVar) {
            this();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzy
        public int zza(int i) {
            return ((zzbch$zzx) ((zzgyp) this).zza).zza(i);
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzy
        public int zzb() {
            return ((zzbch$zzx) ((zzgyp) this).zza).zzb();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzy
        public zzbch.zzq zzc() {
            return ((zzbch$zzx) ((zzgyp) this).zza).zzc();
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzy
        public List<Integer> zzj() {
            return Collections.unmodifiableList(((zzbch$zzx) ((zzgyp) this).zza).zzj());
        }

        @Override // com.google.android.gms.internal.ads.zzbch$zzy
        public boolean zzk() {
            return ((zzbch$zzx) ((zzgyp) this).zza).zzk();
        }

        private zza() {
            super(zzbch$zzx.zzc);
        }

        public zza zzd(Iterable<? extends Integer> iterable) {
            zzbu();
            ((zzbch$zzx) ((zzgyp) this).zza).zzD(iterable);
            return this;
        }

        public zza zze(int i) {
            zzbu();
            ((zzbch$zzx) ((zzgyp) this).zza).zzE(i);
            return this;
        }

        public zza zzf() {
            zzbu();
            ((zzbch$zzx) ((zzgyp) this).zza).zzF();
            return this;
        }

        public zza zzg() {
            zzbu();
            ((zzbch$zzx) ((zzgyp) this).zza).zzG();
            return this;
        }

        public zza zzh(int i, int i2) {
            zzbu();
            ((zzbch$zzx) ((zzgyp) this).zza).zzI(i, i2);
            return this;
        }

        public zza zzi(zzbch.zzq zzqVar) {
            zzbu();
            ((zzbch$zzx) ((zzgyp) this).zza).zzJ(zzqVar);
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzG() {
        this.zze &= -2;
        this.zzf = 0;
    }

    public static zzbch$zzx zzh() {
        return zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzy
    public List<Integer> zzj() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzy
    public boolean zzk() {
        return (this.zze & 1) != 0;
    }

    static {
        zzbch$zzx zzbch_zzx = new zzbch$zzx();
        zzc = zzbch_zzx;
        zzgyv.zzbZ(zzbch$zzx.class, zzbch_zzx);
    }

    private void zzH() {
        zzgzd zzgzdVar = this.zzg;
        if (zzgzdVar.zzc()) {
            return;
        }
        this.zzg = zzgyv.zzbH(zzgzdVar);
    }

    public static zza zzd() {
        return (zza) zzc.zzaZ();
    }

    public static zza zzf(zzbch$zzx zzbch_zzx) {
        return (zza) zzc.zzba(zzbch_zzx);
    }

    public static zzbch$zzx zzi(InputStream inputStream) throws IOException {
        return (zzbch$zzx) zzgyv.zzbk(zzc, inputStream);
    }

    public static zzbch$zzx zzl(InputStream inputStream, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzx) zzgyv.zzbl(zzc, inputStream, zzgyfVar);
    }

    public static zzbch$zzx zzm(zzgxn zzgxnVar) throws zzgzk {
        return (zzbch$zzx) zzgyv.zzbm(zzc, zzgxnVar);
    }

    public static zzbch$zzx zzn(zzgxt zzgxtVar) throws IOException {
        return (zzbch$zzx) zzgyv.zzbn(zzc, zzgxtVar);
    }

    public static zzbch$zzx zzo(InputStream inputStream) throws IOException {
        return (zzbch$zzx) zzgyv.zzbo(zzc, inputStream);
    }

    public static zzbch$zzx zzp(ByteBuffer byteBuffer) throws zzgzk {
        return (zzbch$zzx) zzgyv.zzbp(zzc, byteBuffer);
    }

    public static zzbch$zzx zzq(byte[] bArr) throws zzgzk {
        return (zzbch$zzx) zzgyv.zzbq(zzc, bArr);
    }

    public static zzbch$zzx zzr(zzgxn zzgxnVar, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzx) zzgyv.zzbr(zzc, zzgxnVar, zzgyfVar);
    }

    public static zzbch$zzx zzs(zzgxt zzgxtVar, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzx) zzgyv.zzbs(zzc, zzgxtVar, zzgyfVar);
    }

    public static zzbch$zzx zzt(InputStream inputStream, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzx) zzgyv.zzbu(zzc, inputStream, zzgyfVar);
    }

    public static zzbch$zzx zzu(ByteBuffer byteBuffer, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzx) zzgyv.zzbv(zzc, byteBuffer, zzgyfVar);
    }

    public static zzbch$zzx zzv(byte[] bArr, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzx) zzgyv.zzbx(zzc, bArr, zzgyfVar);
    }

    public static zzhao<zzbch$zzx> zzw() {
        return zzc.zzbN();
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzy
    public int zza(int i) {
        return this.zzg.zzd(i);
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzy
    public int zzb() {
        return this.zzg.size();
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzy
    public zzbch.zzq zzc() {
        zzbch.zzq zzqVarZzb = zzbch.zzq.zzb(this.zzf);
        return zzqVarZzb == null ? zzbch.zzq.zza : zzqVarZzb;
    }

    private zzbch$zzx() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzD(Iterable<? extends Integer> iterable) {
        zzH();
        zzgww.zzaQ(iterable, this.zzg);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzE(int i) {
        zzH();
        this.zzg.zzi(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzF() {
        this.zzg = zzgyv.zzbG();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzI(int i, int i2) {
        zzH();
        this.zzg.zze(i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzJ(zzbch.zzq zzqVar) {
        this.zzf = zzqVar.zza();
        this.zze |= 1;
    }

    public final Object zzdd(zzgyu zzgyuVar, Object obj, Object obj2) {
        int iOrdinal = zzgyuVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    zzbci zzbciVar = null;
                    if (iOrdinal != 4) {
                        if (iOrdinal != 5) {
                            if (iOrdinal == 6) {
                                zzhao<zzbch$zzx> zzgyqVar = zzd;
                                if (zzgyqVar == null) {
                                    synchronized (zzbch$zzx.class) {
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
                    return new zza(zzbciVar);
                }
                return new zzbch$zzx();
            }
            return zzgyv.zzbQ(zzc, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001᠌\u0000\u0002\u0016", new Object[]{"zze", "zzf", zzbch.zzq.zze(), "zzg"});
        }
        return (byte) 1;
    }
}
