package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzry extends zzco {
    private int zzd;
    private int zze;
    private boolean zzf;
    private int zzg;
    private byte[] zzh = zzex.zzb;
    private int zzi;
    private long zzj;

    public final boolean zzh() {
        return super.zzh() && this.zzi == 0;
    }

    public final long zzo() {
        return this.zzj;
    }

    public final void zzp() {
        this.zzj = 0L;
    }

    public final void zzq(int i, int i2) {
        this.zzd = i;
        this.zze = i2;
    }

    public final zzcl zzi(zzcl zzclVar) throws zzcm {
        if (!zzex.zzK(zzclVar.zzd)) {
            throw new zzcm("Unhandled input format:", zzclVar);
        }
        this.zzf = true;
        return (this.zzd == 0 && this.zze == 0) ? zzcl.zza : zzclVar;
    }

    public final void zzk() {
        if (this.zzf) {
            this.zzf = false;
            int i = this.zze;
            int i2 = ((zzco) this).zzb.zze;
            this.zzh = new byte[i * i2];
            this.zzg = this.zzd * i2;
        }
        this.zzi = 0;
    }

    public final void zzl() {
        if (this.zzf) {
            int i = this.zzi;
            if (i > 0) {
                this.zzj += (long) (i / ((zzco) this).zzb.zze);
            }
            this.zzi = 0;
        }
    }

    public final void zzm() {
        this.zzh = zzex.zzb;
    }

    public final ByteBuffer zzb() {
        int i;
        if (super.zzh() && (i = this.zzi) > 0) {
            zzj(i).put(this.zzh, 0, this.zzi).flip();
            this.zzi = 0;
        }
        return super.zzb();
    }

    public final void zze(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i = iLimit - iPosition;
        if (i != 0) {
            int iMin = Math.min(i, this.zzg);
            this.zzj += (long) (iMin / ((zzco) this).zzb.zze);
            this.zzg -= iMin;
            byteBuffer.position(iPosition + iMin);
            if (this.zzg <= 0) {
                int i2 = i - iMin;
                int length = (this.zzi + i2) - this.zzh.length;
                ByteBuffer byteBufferZzj = zzj(length);
                int i3 = this.zzi;
                String str = zzex.zza;
                int iMax = Math.max(0, Math.min(length, i3));
                byteBufferZzj.put(this.zzh, 0, iMax);
                int iMax2 = Math.max(0, Math.min(length - iMax, i2));
                byteBuffer.limit(byteBuffer.position() + iMax2);
                byteBufferZzj.put(byteBuffer);
                byteBuffer.limit(iLimit);
                int i4 = i2 - iMax2;
                int i5 = this.zzi - iMax;
                this.zzi = i5;
                byte[] bArr = this.zzh;
                System.arraycopy(bArr, iMax, bArr, 0, i5);
                byteBuffer.get(this.zzh, this.zzi, i4);
                this.zzi += i4;
                byteBufferZzj.flip();
            }
        }
    }
}
