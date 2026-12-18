package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class zzajw extends zzakf {

    @Nullable
    private zzaee zza;

    @Nullable
    private zzajv zzb;

    private static boolean zzd(byte[] bArr) {
        return bArr[0] == -1;
    }

    @Override // com.google.android.gms.internal.ads.zzakf
    public final long zza(zzen zzenVar) {
        if (zzd(zzenVar.zzN())) {
            int i = (zzenVar.zzN()[2] & 255) >> 4;
            if (i != 6) {
                if (i == 7) {
                    i = 7;
                    zzenVar.zzM(4);
                    zzenVar.zzx();
                }
            } else {
                zzenVar.zzM(4);
                zzenVar.zzx();
            }
            int iZza = zzaea.zza(zzenVar, i);
            zzenVar.zzL(0);
            return iZza;
        }
        return -1L;
    }

    @Override // com.google.android.gms.internal.ads.zzakf
    public final void zzb(boolean z) {
        super.zzb(z);
        if (z) {
            this.zza = null;
            this.zzb = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzakf
    public final boolean zzc(zzen zzenVar, long j, zzakc zzakcVar) {
        byte[] bArrZzN = zzenVar.zzN();
        zzaee zzaeeVar = this.zza;
        if (zzaeeVar == null) {
            zzaee zzaeeVar2 = new zzaee(bArrZzN, 17);
            this.zza = zzaeeVar2;
            zzx zzxVarZzb = zzaeeVar2.zzc(Arrays.copyOfRange(bArrZzN, 9, zzenVar.zzd()), null).zzb();
            zzxVarZzb.zzG("audio/ogg");
            zzakcVar.zza = zzxVarZzb.zzan();
            return true;
        }
        if ((bArrZzN[0] & 127) == 3) {
            zzaed zzaedVarZzb = zzaeb.zzb(zzenVar);
            zzaee zzaeeVarZzf = zzaeeVar.zzf(zzaedVarZzb);
            this.zza = zzaeeVarZzf;
            this.zzb = new zzajv(zzaeeVarZzf, zzaedVarZzb);
            return true;
        }
        if (!zzd(bArrZzN)) {
            return true;
        }
        zzajv zzajvVar = this.zzb;
        if (zzajvVar != null) {
            zzajvVar.zza(j);
            zzakcVar.zzb = this.zzb;
        }
        zzakcVar.zza.getClass();
        return false;
    }
}
