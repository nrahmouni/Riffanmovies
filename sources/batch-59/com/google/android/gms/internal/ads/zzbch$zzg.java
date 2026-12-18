package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzbch$zzg extends zzgyv<zzbch$zzg, zza> implements zzbch$zzh {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    private static final zzbch$zzg zzd;
    private static volatile zzhao<zzbch$zzg> zze;
    private int zzf;
    private String zzg = "";
    private zzgzh<zzbch$zzd> zzh = zzgyv.zzbK();
    private int zzi;

    /* JADX INFO: Access modifiers changed from: private */
    public void zzR() {
        this.zzf &= -3;
        this.zzi = 0;
    }

    public static zzbch$zzg zzh() {
        return zzd;
    }

    public List<? extends zzbch$zze> zzB() {
        return this.zzh;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzh
    public String zzs() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzh
    public List<zzbch$zzd> zzt() {
        return this.zzh;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzh
    public boolean zzu() {
        return (this.zzf & 1) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzh
    public boolean zzv() {
        return (this.zzf & 2) != 0;
    }

    static {
        zzbch$zzg zzbch_zzg = new zzbch$zzg();
        zzd = zzbch_zzg;
        zzgyv.zzbZ(zzbch$zzg.class, zzbch_zzg);
    }

    public static zzhao<zzbch$zzg> zzA() {
        return zzd.zzbN();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzQ() {
        this.zzf &= -2;
        this.zzg = zzh().zzs();
    }

    private void zzT() {
        zzgzh<zzbch$zzd> zzgzhVar = this.zzh;
        if (zzgzhVar.zzc()) {
            return;
        }
        this.zzh = zzgyv.zzbL(zzgzhVar);
    }

    public static zza zzd() {
        return (zza) zzd.zzaZ();
    }

    public static zza zzf(zzbch$zzg zzbch_zzg) {
        return (zza) zzd.zzba(zzbch_zzg);
    }

    public static zzbch$zzg zzi(InputStream inputStream) throws IOException {
        return (zzbch$zzg) zzgyv.zzbk(zzd, inputStream);
    }

    public static zzbch$zzg zzj(InputStream inputStream, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzg) zzgyv.zzbl(zzd, inputStream, zzgyfVar);
    }

    public static zzbch$zzg zzk(zzgxn zzgxnVar) throws zzgzk {
        return (zzbch$zzg) zzgyv.zzbm(zzd, zzgxnVar);
    }

    public static zzbch$zzg zzl(zzgxt zzgxtVar) throws IOException {
        return (zzbch$zzg) zzgyv.zzbn(zzd, zzgxtVar);
    }

    public static zzbch$zzg zzm(InputStream inputStream) throws IOException {
        return (zzbch$zzg) zzgyv.zzbo(zzd, inputStream);
    }

    public static zzbch$zzg zzn(ByteBuffer byteBuffer) throws zzgzk {
        return (zzbch$zzg) zzgyv.zzbp(zzd, byteBuffer);
    }

    public static zzbch$zzg zzo(byte[] bArr) throws zzgzk {
        return (zzbch$zzg) zzgyv.zzbq(zzd, bArr);
    }

    public static zzbch$zzg zzp(zzgxn zzgxnVar, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzg) zzgyv.zzbr(zzd, zzgxnVar, zzgyfVar);
    }

    public static zzbch$zzg zzw(zzgxt zzgxtVar, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzg) zzgyv.zzbs(zzd, zzgxtVar, zzgyfVar);
    }

    public static zzbch$zzg zzx(InputStream inputStream, zzgyf zzgyfVar) throws IOException {
        return (zzbch$zzg) zzgyv.zzbu(zzd, inputStream, zzgyfVar);
    }

    public static zzbch$zzg zzy(ByteBuffer byteBuffer, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzg) zzgyv.zzbv(zzd, byteBuffer, zzgyfVar);
    }

    public static zzbch$zzg zzz(byte[] bArr, zzgyf zzgyfVar) throws zzgzk {
        return (zzbch$zzg) zzgyv.zzbx(zzd, bArr, zzgyfVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzh
    public int zza() {
        return this.zzh.size();
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzh
    public zzbch$zzd zzb(int i) {
        return (zzbch$zzd) this.zzh.get(i);
    }

    public zzbch$zze zzc(int i) {
        return (zzbch$zze) this.zzh.get(i);
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzh
    public zzbch.zzq zzq() {
        zzbch.zzq zzqVarZzb = zzbch.zzq.zzb(this.zzi);
        return zzqVarZzb == null ? zzbch.zzq.zza : zzqVarZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbch$zzh
    public zzgxn zzr() {
        return zzgxn.zzw(this.zzg);
    }

    private zzbch$zzg() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzN(Iterable<? extends zzbch$zzd> iterable) {
        zzT();
        zzgww.zzaQ(iterable, this.zzh);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzO(zzbch$zzd zzbch_zzd) {
        zzbch_zzd.getClass();
        zzT();
        this.zzh.add(zzbch_zzd);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzP(int i, zzbch$zzd zzbch_zzd) {
        zzbch_zzd.getClass();
        zzT();
        this.zzh.add(i, zzbch_zzd);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzS() {
        this.zzh = zzgyv.zzbK();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzU(int i) {
        zzT();
        this.zzh.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzV(String str) {
        str.getClass();
        this.zzf |= 1;
        this.zzg = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzW(zzgxn zzgxnVar) {
        this.zzg = zzgxnVar.zzx();
        this.zzf |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzX(zzbch.zzq zzqVar) {
        this.zzi = zzqVar.zza();
        this.zzf |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzY(int i, zzbch$zzd zzbch_zzd) {
        zzbch_zzd.getClass();
        zzT();
        this.zzh.set(i, zzbch_zzd);
    }

    public final Object zzdd(zzgyu zzgyuVar, Object obj, Object obj2) {
        int iOrdinal = zzgyuVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    if (iOrdinal != 4) {
                        if (iOrdinal != 5) {
                            if (iOrdinal == 6) {
                                zzhao<zzbch$zzg> zzgyqVar = zze;
                                if (zzgyqVar == null) {
                                    synchronized (zzbch$zzg.class) {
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
                return new zzbch$zzg();
            }
            return zzgyv.zzbQ(zzd, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b\u0003᠌\u0001", new Object[]{"zzf", "zzg", "zzh", zzbch$zzd.class, "zzi", zzbch.zzq.zze()});
        }
        return (byte) 1;
    }
}
