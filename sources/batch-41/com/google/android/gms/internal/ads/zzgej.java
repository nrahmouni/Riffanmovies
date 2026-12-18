package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class zzgej {
    private final OutputStream zza;

    private zzgej(OutputStream outputStream) {
        this.zza = outputStream;
    }

    public static zzgej zzb(OutputStream outputStream) {
        return new zzgej(outputStream);
    }

    public final void zza(zzgub zzgubVar) throws IOException {
        try {
            zzgubVar.zzaU(this.zza);
        } finally {
            this.zza.close();
        }
    }
}
