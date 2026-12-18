package com.google.android.gms.internal.ads;

import libcore.io.Memory;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
final class zzhbp extends zzhbr {
    @Override // com.google.android.gms.internal.ads.zzhbr
    public final byte zza(long j) {
        return Memory.peekByte((int) j);
    }

    @Override // com.google.android.gms.internal.ads.zzhbr
    public final void zzd(long j, byte[] bArr, long j2, long j3) {
        Memory.peekByteArray((int) j, bArr, (int) j2, (int) j3);
    }

    @Override // com.google.android.gms.internal.ads.zzhbr
    public final double zzb(Object obj, long j) {
        return Double.longBitsToDouble(this.zza.getLong(obj, j));
    }

    @Override // com.google.android.gms.internal.ads.zzhbr
    public final float zzc(Object obj, long j) {
        return Float.intBitsToFloat(this.zza.getInt(obj, j));
    }

    @Override // com.google.android.gms.internal.ads.zzhbr
    public final void zze(Object obj, long j, boolean z) {
        if (zzhbs.zzb) {
            zzhbs.zzG(obj, j, z ? (byte) 1 : (byte) 0);
        } else {
            zzhbs.zzH(obj, j, z ? (byte) 1 : (byte) 0);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhbr
    public final void zzf(Object obj, long j, byte b) {
        if (zzhbs.zzb) {
            zzhbs.zzG(obj, j, b);
        } else {
            zzhbs.zzH(obj, j, b);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhbr
    public final boolean zzi(Object obj, long j) {
        return zzhbs.zzb ? zzhbs.zzw(obj, j) : zzhbs.zzx(obj, j);
    }

    public zzhbp(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.gms.internal.ads.zzhbr
    public final void zzg(Object obj, long j, double d) {
        this.zza.putLong(obj, j, Double.doubleToLongBits(d));
    }

    @Override // com.google.android.gms.internal.ads.zzhbr
    public final void zzh(Object obj, long j, float f) {
        this.zza.putInt(obj, j, Float.floatToIntBits(f));
    }
}
