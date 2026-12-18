package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzgnn {
    public static final zzgws zza = zzgws.zzb(new byte[0]);

    public static final zzgws zza(int i) {
        return zzgws.zzb(ByteBuffer.allocate(5).put((byte) 0).putInt(i).array());
    }

    public static final zzgws zzb(int i) {
        return zzgws.zzb(ByteBuffer.allocate(5).put((byte) 1).putInt(i).array());
    }
}
