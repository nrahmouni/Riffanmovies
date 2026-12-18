package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzqt extends zzco {

    @Nullable
    private int[] zzd;

    @Nullable
    private int[] zze;

    public final void zzk() {
        this.zze = this.zzd;
    }

    public final void zzm() {
        this.zze = null;
        this.zzd = null;
    }

    public final void zzo(@Nullable int[] iArr) {
        this.zzd = iArr;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0072 */
    /* JADX WARN: Code duplicated, block: B:28:0x007a */
    /* JADX WARN: Code duplicated, block: B:29:0x007c */
    /* JADX WARN: Code duplicated, block: B:32:0x008e */
    /* JADX WARN: Code duplicated, block: B:39:0x00b6 */
    /* JADX WARN: Code duplicated, block: B:43:0x00cf */
    /* JADX WARN: Code duplicated, block: B:46:0x00d9 */
    /* JADX WARN: Code duplicated, block: B:47:0x00de */
    /* JADX WARN: Code duplicated, block: B:51:0x00ec */
    /* JADX WARN: Code duplicated, block: B:55:0x010e */
    public final void zze(ByteBuffer byteBuffer) {
        ByteOrder byteOrderOrder;
        ByteOrder byteOrder;
        int i;
        int i2;
        boolean z;
        int i3;
        int[] iArr = this.zze;
        iArr.getClass();
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        ByteBuffer byteBufferZzj = zzj(((iLimit - iPosition) / ((zzco) this).zzb.zze) * ((zzco) this).zzc.zze);
        while (iPosition < iLimit) {
            for (int i4 : iArr) {
                int iZzk = (zzex.zzk(((zzco) this).zzb.zzd) * i4) + iPosition;
                int i5 = ((zzco) this).zzb.zzd;
                if (i5 == 2) {
                    byteBufferZzj.putShort(byteBuffer.getShort(iZzk));
                } else if (i5 == 3) {
                    byteBufferZzj.put(byteBuffer.get(iZzk));
                } else if (i5 == 4) {
                    byteBufferZzj.putFloat(byteBuffer.getFloat(iZzk));
                } else if (i5 == 21) {
                    byteOrderOrder = byteBuffer.order();
                    byteOrder = ByteOrder.BIG_ENDIAN;
                    if (byteOrderOrder == byteOrder) {
                        i = iZzk;
                    } else {
                        i = iZzk + 2;
                    }
                    byte b = byteBuffer.get(i);
                    byte b2 = byteBuffer.get(iZzk + 1);
                    if (byteBuffer.order() == byteOrder) {
                        iZzk += 2;
                    }
                    i2 = ((((b << 24) & (-16777216)) | ((b2 << 16) & 16711680)) | ((byteBuffer.get(iZzk) << 8) & 65280)) >> 8;
                    if ((i2 & (-16777216)) != 0 || (i2 & (-8388608)) == -8388608) {
                        z = true;
                    } else {
                        z = false;
                    }
                    zzdd.zze(z, "Value out of range of 24-bit integer: ".concat(String.valueOf(Integer.toHexString(i2))));
                    zzdd.zzd(byteBufferZzj.remaining() >= 3);
                    if (byteBufferZzj.order() == byteOrder) {
                        i3 = (i2 >> 16) & 255;
                    } else {
                        i3 = i2 & 255;
                    }
                    byte b3 = (byte) i3;
                    int i6 = (i2 >> 8) & 255;
                    if (byteBufferZzj.order() != byteOrder) {
                        i2 >>= 16;
                    }
                    byteBufferZzj.put(b3).put((byte) i6).put((byte) (i2 & 255));
                } else {
                    if (i5 != 22) {
                        if (i5 == 268435456) {
                            byteBufferZzj.putShort(byteBuffer.getShort(iZzk));
                        } else if (i5 == 1342177280) {
                            byteOrderOrder = byteBuffer.order();
                            byteOrder = ByteOrder.BIG_ENDIAN;
                            if (byteOrderOrder == byteOrder) {
                                i = iZzk;
                            } else {
                                i = iZzk + 2;
                            }
                            byte b4 = byteBuffer.get(i);
                            byte b5 = byteBuffer.get(iZzk + 1);
                            if (byteBuffer.order() == byteOrder) {
                                iZzk += 2;
                            }
                            i2 = ((((b4 << 24) & (-16777216)) | ((b5 << 16) & 16711680)) | ((byteBuffer.get(iZzk) << 8) & 65280)) >> 8;
                            if ((i2 & (-16777216)) != 0) {
                                z = true;
                            } else {
                                z = true;
                            }
                            zzdd.zze(z, "Value out of range of 24-bit integer: ".concat(String.valueOf(Integer.toHexString(i2))));
                            zzdd.zzd(byteBufferZzj.remaining() >= 3);
                            if (byteBufferZzj.order() == byteOrder) {
                                i3 = (i2 >> 16) & 255;
                            } else {
                                i3 = i2 & 255;
                            }
                            byte b6 = (byte) i3;
                            int i7 = (i2 >> 8) & 255;
                            if (byteBufferZzj.order() != byteOrder) {
                                i2 >>= 16;
                            }
                            byteBufferZzj.put(b6).put((byte) i7).put((byte) (i2 & 255));
                        } else if (i5 != 1610612736) {
                            throw new IllegalStateException("Unexpected encoding: " + i5);
                        }
                    }
                    byteBufferZzj.putInt(byteBuffer.getInt(iZzk));
                }
            }
            iPosition += ((zzco) this).zzb.zze;
        }
        byteBuffer.position(iLimit);
        byteBufferZzj.flip();
    }

    public final zzcl zzi(zzcl zzclVar) throws zzcm {
        int[] iArr = this.zzd;
        if (iArr == null) {
            return zzcl.zza;
        }
        int i = zzclVar.zzd;
        if (!zzex.zzK(i)) {
            throw new zzcm("Unhandled input format:", zzclVar);
        }
        int i2 = zzclVar.zzc;
        boolean z = i2 != iArr.length;
        int i3 = 0;
        while (true) {
            int length = iArr.length;
            if (i3 >= length) {
                return z ? new zzcl(zzclVar.zzb, length, i) : zzcl.zza;
            }
            int i4 = iArr[i3];
            if (i4 >= i2) {
                throw new zzcm("Channel map (" + Arrays.toString(iArr) + ") trying to access non-existent input channel.", zzclVar);
            }
            z |= i4 != i3;
            i3++;
        }
    }
}
