package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzccv {
    private long zza;

    public final long zza(ByteBuffer byteBuffer) {
        zzarr zzarrVar;
        zzarq zzarqVar;
        long j = this.zza;
        if (j > 0) {
            return j;
        }
        try {
            ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
            byteBufferDuplicate.flip();
            Iterator it = new zzarm(new zzccu(byteBufferDuplicate), zzccy.zzb).zzd().iterator();
            while (true) {
                zzarrVar = null;
                if (!it.hasNext()) {
                    zzarqVar = null;
                    break;
                }
                zzaro zzaroVar = (zzaro) it.next();
                if (zzaroVar instanceof zzarq) {
                    zzarqVar = (zzarq) zzaroVar;
                    break;
                }
            }
            for (zzaro zzaroVar2 : zzarqVar.zzd()) {
                if (zzaroVar2 instanceof zzarr) {
                    zzarrVar = (zzarr) zzaroVar2;
                    break;
                }
            }
            long jZzc = (zzarrVar.zzc() * 1000) / zzarrVar.zzd();
            this.zza = jZzc;
            return jZzc;
        } catch (IOException | RuntimeException unused) {
            return 0L;
        }
    }
}
