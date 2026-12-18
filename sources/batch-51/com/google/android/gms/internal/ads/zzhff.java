package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class zzhff implements zzaro {
    private static final zzhfq zzg = zzhfq.zzb(zzhff.class);
    public final String zza;
    public long zzd;
    public zzhfk zzf;
    private ByteBuffer zzh;
    public long zze = -1L;
    public boolean zzc = true;
    public boolean zzb = true;

    public zzhff(String str) {
        this.zza = str;
    }

    private final synchronized void zzc() {
        if (this.zzc) {
            return;
        }
        try {
            zzhfq zzhfqVar = zzg;
            String str = this.zza;
            zzhfqVar.zza(str.length() != 0 ? "mem mapping ".concat(str) : new String("mem mapping "));
            this.zzh = this.zzf.zzd(this.zzd, this.zze);
            this.zzc = true;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public final String zza() {
        return this.zza;
    }

    public abstract void zze(ByteBuffer byteBuffer);

    public final synchronized void zzf() {
        zzc();
        zzhfq zzhfqVar = zzg;
        String str = this.zza;
        zzhfqVar.zza(str.length() != 0 ? "parsing details of ".concat(str) : new String("parsing details of "));
        ByteBuffer byteBuffer = this.zzh;
        if (byteBuffer != null) {
            this.zzb = true;
            byteBuffer.rewind();
            zze(byteBuffer);
            if (byteBuffer.remaining() > 0) {
                byteBuffer.slice();
            }
            this.zzh = null;
        }
    }

    public final void zzb(zzhfk zzhfkVar, ByteBuffer byteBuffer, long j, zzarl zzarlVar) throws IOException {
        this.zzd = zzhfkVar.zzb();
        byteBuffer.remaining();
        this.zze = j;
        this.zzf = zzhfkVar;
        zzhfkVar.zze(zzhfkVar.zzb() + j);
        this.zzc = false;
        this.zzb = false;
        zzf();
    }
}
