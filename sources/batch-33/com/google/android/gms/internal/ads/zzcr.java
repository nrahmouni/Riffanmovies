package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class zzcr extends zzco {
    @Override // com.google.android.gms.internal.ads.zzco
    public final zzcl zzi(zzcl zzclVar) throws zzcm {
        int i = zzclVar.zzd;
        if (i != 3) {
            if (i == 2) {
                return zzcl.zza;
            }
            if (i != 268435456 && i != 21 && i != 1342177280 && i != 22 && i != 1610612736 && i != 4) {
                throw new zzcm("Unhandled input format:", zzclVar);
            }
        }
        return new zzcl(zzclVar.zzb, zzclVar.zzc, 2);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0032 */
    @Override // com.google.android.gms.internal.ads.zzcn
    public final void zze(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i = iLimit - iPosition;
        int i2 = this.zzb.zzd;
        if (i2 != 3) {
            if (i2 != 4) {
                if (i2 != 21) {
                    if (i2 != 22) {
                        if (i2 != 268435456) {
                            if (i2 != 1342177280) {
                                if (i2 != 1610612736) {
                                    throw new IllegalStateException();
                                }
                                i /= 2;
                            }
                        }
                    } else {
                        i /= 2;
                    }
                }
                i /= 3;
                i += i;
            } else {
                i /= 2;
            }
        } else {
            i += i;
        }
        ByteBuffer byteBufferZzj = zzj(i);
        int i3 = this.zzb.zzd;
        if (i3 != 3) {
            if (i3 != 4) {
                if (i3 != 21) {
                    if (i3 != 22) {
                        if (i3 != 268435456) {
                            if (i3 != 1342177280) {
                                if (i3 == 1610612736) {
                                    while (iPosition < iLimit) {
                                        byteBufferZzj.put(byteBuffer.get(iPosition + 1));
                                        byteBufferZzj.put(byteBuffer.get(iPosition));
                                        iPosition += 4;
                                    }
                                } else {
                                    throw new IllegalStateException();
                                }
                            } else {
                                while (iPosition < iLimit) {
                                    byteBufferZzj.put(byteBuffer.get(iPosition + 1));
                                    byteBufferZzj.put(byteBuffer.get(iPosition));
                                    iPosition += 3;
                                }
                            }
                        } else {
                            while (iPosition < iLimit) {
                                byteBufferZzj.put(byteBuffer.get(iPosition + 1));
                                byteBufferZzj.put(byteBuffer.get(iPosition));
                                iPosition += 2;
                            }
                        }
                    } else {
                        while (iPosition < iLimit) {
                            byteBufferZzj.put(byteBuffer.get(iPosition + 2));
                            byteBufferZzj.put(byteBuffer.get(iPosition + 3));
                            iPosition += 4;
                        }
                    }
                } else {
                    while (iPosition < iLimit) {
                        byteBufferZzj.put(byteBuffer.get(iPosition + 1));
                        byteBufferZzj.put(byteBuffer.get(iPosition + 2));
                        iPosition += 3;
                    }
                }
            } else {
                while (iPosition < iLimit) {
                    float f = byteBuffer.getFloat(iPosition);
                    String str = zzex.zza;
                    short sMax = (short) (Math.max(-1.0f, Math.min(f, 1.0f)) * 32767.0f);
                    byteBufferZzj.put((byte) (sMax & 255));
                    byteBufferZzj.put((byte) ((sMax >> 8) & 255));
                    iPosition += 4;
                }
            }
        } else {
            while (iPosition < iLimit) {
                byteBufferZzj.put((byte) 0);
                byteBufferZzj.put((byte) ((byteBuffer.get(iPosition) & 255) - 128));
                iPosition++;
            }
        }
        byteBuffer.position(byteBuffer.limit());
        byteBufferZzj.flip();
    }
}
