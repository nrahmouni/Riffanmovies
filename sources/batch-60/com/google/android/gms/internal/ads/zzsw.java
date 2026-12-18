package com.google.android.gms.internal.ads;

import androidx.annotation.IntRange;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
final class zzsw extends zzhs {
    private long zzg;
    private int zzh;
    private int zzi;

    public zzsw() {
        super(2, 0);
        this.zzi = 32;
    }

    public final int zzm() {
        return this.zzh;
    }

    public final long zzn() {
        return this.zzg;
    }

    public final void zzo(@IntRange(from = 1) int i) {
        this.zzi = i;
    }

    public final boolean zzq() {
        return this.zzh > 0;
    }

    public final boolean zzp(zzhs zzhsVar) {
        ByteBuffer byteBuffer;
        zzdd.zzd(!zzhsVar.zzd(1073741824));
        zzdd.zzd(!zzhsVar.zzd(268435456));
        zzdd.zzd(!zzhsVar.zzd(4));
        if (zzq()) {
            if (this.zzh >= this.zzi) {
                return false;
            }
            ByteBuffer byteBuffer2 = zzhsVar.zzc;
            if (byteBuffer2 != null && (byteBuffer = ((zzhs) this).zzc) != null && byteBuffer.position() + byteBuffer2.remaining() > 3072000) {
                return false;
            }
        }
        int i = this.zzh;
        this.zzh = i + 1;
        if (i == 0) {
            ((zzhs) this).zze = zzhsVar.zze;
            if (zzhsVar.zzd(1)) {
                zzc(1);
            }
        }
        ByteBuffer byteBuffer3 = zzhsVar.zzc;
        if (byteBuffer3 != null) {
            zzj(byteBuffer3.remaining());
            ((zzhs) this).zzc.put(byteBuffer3);
        }
        this.zzg = zzhsVar.zze;
        return true;
    }

    public final void zzb() {
        super.zzb();
        this.zzh = 0;
    }
}
