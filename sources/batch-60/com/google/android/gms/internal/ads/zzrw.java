package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzrw extends zzco {
    private int zzd;
    private boolean zze;
    private int zzf;
    private long zzg;
    private byte[] zzi;
    private byte[] zzl;
    private int zzh = 0;
    private int zzj = 0;
    private int zzk = 0;

    private static int zzs(byte b, byte b2) {
        return (b << 8) | (b2 & 255);
    }

    public final void zzm() {
        this.zze = false;
        byte[] bArr = zzex.zzb;
        this.zzi = bArr;
        this.zzl = bArr;
    }

    public final long zzo() {
        return this.zzg;
    }

    public final void zzp(boolean z) {
        this.zze = z;
    }

    private final int zzr(long j) {
        return (int) ((j * ((long) ((zzco) this).zzb.zzb)) / 1000000);
    }

    private final void zzt(boolean z) {
        int i;
        int length;
        int i2 = this.zzk;
        int length2 = this.zzi.length;
        if (i2 != length2) {
            if (!z) {
                return;
            } else {
                z = true;
            }
        }
        if (this.zzh == 0) {
            if (z) {
                zzu(i2, 3);
                length = i2;
            } else {
                zzdd.zzf(i2 >= (length2 >> 1));
                length = this.zzi.length >> 1;
                zzu(length, 0);
            }
            i = length;
        } else {
            int i3 = length2 >> 1;
            int i4 = i2 - i3;
            if (z) {
                int iZzq = zzq(i4) + (this.zzi.length >> 1);
                zzu(iZzq, 2);
                int i5 = i3 + i4;
                i = iZzq;
                length = i5;
            } else {
                int iZzq2 = zzq(i4);
                zzu(iZzq2, 1);
                i = iZzq2;
                length = i4;
            }
        }
        zzdd.zzg(length % this.zzd == 0, "bytesConsumed is not aligned to frame size: %s" + length);
        zzdd.zzf(i2 >= i);
        this.zzk -= length;
        int i6 = this.zzj + length;
        this.zzj = i6;
        this.zzj = i6 % this.zzi.length;
        int i7 = this.zzh;
        int i8 = this.zzd;
        this.zzh = i7 + (i / i8);
        this.zzg += (long) ((length - i) / i8);
    }

    private final void zzu(int i, int i2) {
        if (i == 0) {
            return;
        }
        zzdd.zzd(this.zzk >= i);
        if (i2 == 2) {
            int i3 = this.zzj;
            int i4 = this.zzk;
            int i5 = i3 + i4;
            byte[] bArr = this.zzi;
            int length = bArr.length;
            if (i5 <= length) {
                System.arraycopy(bArr, i5 - i, this.zzl, 0, i);
            } else {
                int i6 = i4 - (length - i3);
                if (i6 >= i) {
                    System.arraycopy(bArr, i6 - i, this.zzl, 0, i);
                } else {
                    int i7 = i - i6;
                    System.arraycopy(bArr, length - i7, this.zzl, 0, i7);
                    System.arraycopy(this.zzi, 0, this.zzl, i7, i6);
                }
            }
        } else {
            int i8 = this.zzj;
            int i9 = i8 + i;
            byte[] bArr2 = this.zzi;
            int length2 = bArr2.length;
            if (i9 <= length2) {
                System.arraycopy(bArr2, i8, this.zzl, 0, i);
            } else {
                int i10 = length2 - i8;
                System.arraycopy(bArr2, i8, this.zzl, 0, i10);
                System.arraycopy(this.zzi, 0, this.zzl, i10, i - i10);
            }
        }
        zzdd.zze(i % this.zzd == 0, "sizeToOutput is not aligned to frame size: " + i);
        zzdd.zzf(this.zzj < this.zzi.length);
        byte[] bArr3 = this.zzl;
        zzdd.zze(i % this.zzd == 0, "byteOutput size is not aligned to frame size " + i);
        if (i2 != 3) {
            for (int i11 = 0; i11 < i; i11 += 2) {
                int i12 = i11 + 1;
                int iZzs = zzs(bArr3[i12], bArr3[i11]);
                int i13 = 10;
                if (i2 == 0) {
                    i13 = ((((i11 * 1000) / (i - 1)) * (-90)) / 1000) + 100;
                } else if (i2 == 2) {
                    i13 = 10 + (((90000 * i11) / (i - 1)) / 1000);
                }
                int i14 = (iZzs * i13) / 100;
                if (i14 >= 32767) {
                    bArr3[i11] = -1;
                    bArr3[i12] = 127;
                } else if (i14 <= -32768) {
                    bArr3[i11] = 0;
                    bArr3[i12] = -128;
                } else {
                    bArr3[i11] = (byte) (i14 & 255);
                    bArr3[i12] = (byte) (i14 >> 8);
                }
            }
        }
        zzj(i).put(bArr3, 0, i).flip();
    }

    public final zzcl zzi(zzcl zzclVar) throws zzcm {
        if (zzclVar.zzd == 2) {
            return zzclVar.zzb == -1 ? zzcl.zza : zzclVar;
        }
        throw new zzcm("Unhandled input format:", zzclVar);
    }

    public final void zzl() {
        if (this.zzk > 0) {
            zzt(true);
            this.zzh = 0;
        }
    }

    public zzrw() {
        byte[] bArr = zzex.zzb;
        this.zzi = bArr;
        this.zzl = bArr;
    }

    private final int zzq(int i) {
        boolean z = true;
        int iZzr = ((zzr(2000000L) - this.zzh) * this.zzd) - (this.zzi.length >> 1);
        if (iZzr < 0) {
            z = false;
        }
        zzdd.zzf(z);
        int iMin = (int) Math.min((i * 0.2f) + 0.5f, iZzr);
        int i2 = this.zzd;
        return (iMin / i2) * i2;
    }

    private static final boolean zzv(byte b, byte b2) {
        if (Math.abs(zzs(b, b2)) > 1024) {
            return true;
        }
        return false;
    }

    public final void zze(ByteBuffer byteBuffer) {
        boolean z;
        int iLimit;
        int i;
        boolean z2;
        int iPosition;
        while (byteBuffer.hasRemaining() && !zzn()) {
            boolean z3 = true;
            if (this.zzf != 0) {
                if (this.zzj < this.zzi.length) {
                    z = true;
                } else {
                    z = false;
                }
                zzdd.zzf(z);
                int iLimit2 = byteBuffer.limit();
                int iPosition2 = byteBuffer.position() + 1;
                while (true) {
                    if (iPosition2 < byteBuffer.limit()) {
                        if (zzv(byteBuffer.get(iPosition2), byteBuffer.get(iPosition2 - 1))) {
                            int i2 = this.zzd;
                            iLimit = i2 * (iPosition2 / i2);
                            break;
                        }
                        iPosition2 += 2;
                    } else {
                        iLimit = byteBuffer.limit();
                        break;
                    }
                }
                int iPosition3 = iLimit - byteBuffer.position();
                int i3 = this.zzj;
                int i4 = this.zzk;
                int i5 = i3 + i4;
                int length = this.zzi.length;
                if (i5 < length) {
                    i = length - i5;
                } else {
                    i5 = i4 - (length - i3);
                    i = i3 - i5;
                }
                int iMin = Math.min(iPosition3, i);
                byteBuffer.limit(byteBuffer.position() + iMin);
                byteBuffer.get(this.zzi, i5, iMin);
                int i6 = this.zzk + iMin;
                this.zzk = i6;
                if (i6 <= this.zzi.length) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                zzdd.zzf(z2);
                if (iLimit >= iLimit2 || iPosition3 >= i) {
                    z3 = false;
                }
                zzt(z3);
                if (z3) {
                    this.zzf = 0;
                    this.zzh = 0;
                }
                byteBuffer.limit(iLimit2);
            } else {
                int iLimit3 = byteBuffer.limit();
                byteBuffer.limit(Math.min(iLimit3, byteBuffer.position() + this.zzi.length));
                int iLimit4 = byteBuffer.limit() - 1;
                while (true) {
                    if (iLimit4 >= byteBuffer.position()) {
                        if (zzv(byteBuffer.get(iLimit4), byteBuffer.get(iLimit4 - 1))) {
                            int i7 = this.zzd;
                            iPosition = ((iLimit4 / i7) * i7) + i7;
                            break;
                        }
                        iLimit4 -= 2;
                    } else {
                        iPosition = byteBuffer.position();
                        break;
                    }
                }
                if (iPosition == byteBuffer.position()) {
                    this.zzf = 1;
                } else {
                    byteBuffer.limit(Math.min(iPosition, byteBuffer.capacity()));
                    zzj(byteBuffer.remaining()).put(byteBuffer).flip();
                }
                byteBuffer.limit(iLimit3);
            }
        }
    }

    public final boolean zzg() {
        if (super.zzg() && this.zze) {
            return true;
        }
        return false;
    }

    public final void zzk() {
        if (zzg()) {
            int i = ((zzco) this).zzb.zzc;
            this.zzd = i + i;
            int iZzr = zzr(100000L) / 2;
            int i2 = this.zzd;
            int i3 = (iZzr / i2) * i2;
            int i4 = i3 + i3;
            if (this.zzi.length != i4) {
                this.zzi = new byte[i4];
                this.zzl = new byte[i4];
            }
        }
        this.zzf = 0;
        this.zzg = 0L;
        this.zzh = 0;
        this.zzj = 0;
        this.zzk = 0;
    }
}
