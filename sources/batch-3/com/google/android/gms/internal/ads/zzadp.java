package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zzadp implements zzaez {
    private final byte[] zza = new byte[4096];

    public final /* synthetic */ int zzf(zzl zzlVar, int i, boolean z) {
        return zzaex.zza(this, zzlVar, i, z);
    }

    public final /* synthetic */ void zzl(long j) {
    }

    public final void zzm(zzz zzzVar) {
    }

    public final /* synthetic */ void zzr(zzen zzenVar, int i) {
        zzaex.zzb(this, zzenVar, i);
    }

    public final void zzt(long j, int i, int i2, int i3, @Nullable zzaey zzaeyVar) {
    }

    public final int zzg(zzl zzlVar, int i, boolean z, int i2) throws IOException {
        int iZza = zzlVar.zza(this.zza, 0, Math.min(4096, i));
        if (iZza != -1) {
            return iZza;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    public final void zzs(zzen zzenVar, int i, int i2) {
        zzenVar.zzM(i);
    }
}
