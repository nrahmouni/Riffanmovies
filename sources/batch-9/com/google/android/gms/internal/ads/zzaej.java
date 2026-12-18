package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class zzaej {
    private final zzen zza = new zzen(10);

    @Nullable
    public final zzav zza(zzadu zzaduVar, @Nullable zzaha zzahaVar) throws IOException {
        zzav zzavVarZza = null;
        int i = 0;
        while (true) {
            try {
                zzen zzenVar = this.zza;
                zzaduVar.zzh(zzenVar.zzN(), 0, 10);
                zzenVar.zzL(0);
                if (zzenVar.zzo() != 4801587) {
                    break;
                }
                zzenVar.zzM(3);
                int iZzl = zzenVar.zzl();
                int i2 = iZzl + 10;
                if (zzavVarZza == null) {
                    byte[] bArr = new byte[i2];
                    System.arraycopy(zzenVar.zzN(), 0, bArr, 0, 10);
                    zzaduVar.zzh(bArr, 10, iZzl);
                    zzavVarZza = zzahc.zza(bArr, i2, zzahaVar, new zzago());
                } else {
                    zzaduVar.zzg(iZzl);
                }
                i += i2;
            } catch (EOFException unused) {
            }
        }
        zzaduVar.zzj();
        zzaduVar.zzg(i);
        return zzavVarZza;
    }
}
