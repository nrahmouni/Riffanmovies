package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
abstract class zzgkv {
    public int[] zza;
    private final int zzb;

    public abstract int zza();

    public abstract int[] zzb(int[] iArr, int i);

    public zzgkv(byte[] bArr, int i) throws InvalidKeyException {
        if (bArr.length == 32) {
            this.zza = zzgkt.zze(bArr);
            this.zzb = i;
            return;
        }
        throw new InvalidKeyException("The key length in bytes must be 32.");
    }

    public final ByteBuffer zzc(byte[] bArr, int i) {
        int[] iArrZzb = zzb(zzgkt.zze(bArr), i);
        int[] iArr = (int[]) iArrZzb.clone();
        zzgkt.zzc(iArr);
        for (int i2 = 0; i2 < 16; i2++) {
            iArrZzb[i2] = iArrZzb[i2] + iArr[i2];
        }
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(64).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.asIntBuffer().put(iArrZzb, 0, 16);
        return byteBufferOrder;
    }

    public final byte[] zzd(byte[] bArr, ByteBuffer byteBuffer) throws GeneralSecurityException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.remaining());
        if (bArr.length == zza()) {
            int iRemaining = byteBuffer.remaining();
            int i = iRemaining / 64;
            int i2 = 0;
            while (true) {
                int i3 = i + 1;
                if (i2 < i3) {
                    ByteBuffer byteBufferZzc = zzc(bArr, this.zzb + i2);
                    if (i2 == i3 - 1) {
                        zzgvs.zza(byteBufferAllocate, byteBuffer, byteBufferZzc, iRemaining % 64);
                    } else {
                        zzgvs.zza(byteBufferAllocate, byteBuffer, byteBufferZzc, 64);
                    }
                    i2++;
                } else {
                    return byteBufferAllocate.array();
                }
            }
        } else {
            throw new GeneralSecurityException("The nonce length (in bytes) must be " + zza());
        }
    }
}
