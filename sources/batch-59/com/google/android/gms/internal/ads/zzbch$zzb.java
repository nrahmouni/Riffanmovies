package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzbch$zzb extends zzgyv<zzbch$zzb, zzc> implements zzbch$zzc {
    public static final int zza = 1;
    private static final zzbch$zzb zzb;
    private static volatile zzhao<zzbch$zzb> zzc;
    private zzgzh<zza> zzd = zzgyv.zzbK();

    public static zzbch$zzb zzh() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzc
    public List<zza> zzl() {
        return this.zzd;
    }

    public List<? extends zzb> zzw() {
        return this.zzd;
    }

    static {
        zzbch$zzb zzbch_zzb = new zzbch$zzb();
        zzb = zzbch_zzb;
        zzgyv.zzbZ(zzbch$zzb.class, zzbch_zzb);
    }

    private void zzH() {
        zzgzh<zza> zzgzhVar = this.zzd;
        if (zzgzhVar.zzc()) {
            return;
        }
        this.zzd = zzgyv.zzbL(zzgzhVar);
    }

    public static zzc zzd() {
        return (zzc) zzb.zzaZ();
    }

    public static zzc zzf(zzbch$zzb zzbch_zzb) {
        return (zzc) zzb.zzba(zzbch_zzb);
    }

    public static zzbch$zzb zzi(InputStream inputStream) throws IOException {
        return (zzbch$zzb) zzgyv.zzbk(zzb, inputStream);
    }

    public static zzbch$zzb zzj(InputStream inputStream, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzb) zzgyv.zzbl(zzb, inputStream, zzgyfVar);
    }

    public static zzbch$zzb zzk(zzgxn zzgxnVar) throws zzgzk {
        return (zzbch$zzb) zzgyv.zzbm(zzb, zzgxnVar);
    }

    public static zzbch$zzb zzm(zzgxt zzgxtVar) throws IOException {
        return (zzbch$zzb) zzgyv.zzbn(zzb, zzgxtVar);
    }

    public static zzbch$zzb zzn(InputStream inputStream) throws IOException {
        return (zzbch$zzb) zzgyv.zzbo(zzb, inputStream);
    }

    public static zzbch$zzb zzo(ByteBuffer byteBuffer) throws zzgzk {
        return (zzbch$zzb) zzgyv.zzbp(zzb, byteBuffer);
    }

    public static zzbch$zzb zzp(byte[] bArr) throws zzgzk {
        return (zzbch$zzb) zzgyv.zzbq(zzb, bArr);
    }

    public static zzbch$zzb zzq(zzgxn zzgxnVar, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzb) zzgyv.zzbr(zzb, zzgxnVar, zzgyfVar);
    }

    public static zzbch$zzb zzr(zzgxt zzgxtVar, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzb) zzgyv.zzbs(zzb, zzgxtVar, zzgyfVar);
    }

    public static zzbch$zzb zzs(InputStream inputStream, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzb) zzgyv.zzbu(zzb, inputStream, zzgyfVar);
    }

    public static zzbch$zzb zzt(ByteBuffer byteBuffer, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzb) zzgyv.zzbv(zzb, byteBuffer, zzgyfVar);
    }

    public static zzbch$zzb zzu(byte[] bArr, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzb) zzgyv.zzbx(zzb, bArr, zzgyfVar);
    }

    public static zzhao<zzbch$zzb> zzv() {
        return zzb.zzbN();
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzc
    public int zza() {
        return this.zzd.size();
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzc
    public zza zzb(int i) {
        return (zza) this.zzd.get(i);
    }

    public zzb zzc(int i) {
        return (zzb) this.zzd.get(i);
    }

    private zzbch$zzb() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzD(Iterable<? extends zza> iterable) {
        zzH();
        zzgww.zzaQ(iterable, this.zzd);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzE(zza zzaVar) {
        zzaVar.getClass();
        zzH();
        this.zzd.add(zzaVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzF(int i, zza zzaVar) {
        zzaVar.getClass();
        zzH();
        this.zzd.add(i, zzaVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzG() {
        this.zzd = zzgyv.zzbK();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzI(int i) {
        zzH();
        this.zzd.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzJ(int i, zza zzaVar) {
        zzaVar.getClass();
        zzH();
        this.zzd.set(i, zzaVar);
    }

    public final Object zzdd(zzgyu zzgyuVar, Object obj, Object obj2) {
        int iOrdinal = zzgyuVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    if (iOrdinal != 4) {
                        if (iOrdinal != 5) {
                            if (iOrdinal == 6) {
                                zzhao<zzbch$zzb> zzgyqVar = zzc;
                                if (zzgyqVar == null) {
                                    synchronized (zzbch$zzb.class) {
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
                    return new zzc(null);
                }
                return new zzbch$zzb();
            }
            return zzgyv.zzbQ(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", zza.class});
        }
        return (byte) 1;
    }
}
