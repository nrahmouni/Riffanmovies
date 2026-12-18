package com.google.android.gms.internal.ads;

import android.util.Pair;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
final class zzaow {
    public static zzaou zzb(zzadu zzaduVar) throws IOException {
        byte[] bArr;
        zzen zzenVar = new zzen(16);
        long j = zzd(1718449184, zzaduVar, zzenVar).zzb;
        zzdd.zzf(j >= 16);
        zzaduVar.zzh(zzenVar.zzN(), 0, 16);
        zzenVar.zzL(0);
        int iZzk = zzenVar.zzk();
        int iZzk2 = zzenVar.zzk();
        int iZzj = zzenVar.zzj();
        int iZzj2 = zzenVar.zzj();
        int iZzk3 = zzenVar.zzk();
        int iZzk4 = zzenVar.zzk();
        int i = ((int) j) - 16;
        if (i > 0) {
            byte[] bArr2 = new byte[i];
            zzaduVar.zzh(bArr2, 0, i);
            bArr = bArr2;
        } else {
            bArr = zzex.zzb;
        }
        zzaduVar.zzk((int) (zzaduVar.zze() - zzaduVar.zzf()));
        return new zzaou(iZzk, iZzk2, iZzj, iZzj2, iZzk3, iZzk4, bArr);
    }

    public static boolean zzc(zzadu zzaduVar) throws IOException {
        zzen zzenVar = new zzen(8);
        int i = zzaov.zza(zzaduVar, zzenVar).zza;
        if (i != 1380533830 && i != 1380333108) {
            return false;
        }
        zzaduVar.zzh(zzenVar.zzN(), 0, 4);
        zzenVar.zzL(0);
        int iZzg = zzenVar.zzg();
        if (iZzg == 1463899717) {
            return true;
        }
        zzea.zzc("WavHeaderReader", "Unsupported form type: " + iZzg);
        return false;
    }

    public static Pair zza(zzadu zzaduVar) throws IOException {
        zzaduVar.zzj();
        zzaov zzaovVarZzd = zzd(1684108385, zzaduVar, new zzen(8));
        zzaduVar.zzk(8);
        return Pair.create(Long.valueOf(zzaduVar.zzf()), Long.valueOf(zzaovVarZzd.zzb));
    }

    private static zzaov zzd(int i, zzadu zzaduVar, zzen zzenVar) throws IOException {
        zzaov zzaovVarZza = zzaov.zza(zzaduVar, zzenVar);
        while (true) {
            int i2 = zzaovVarZza.zza;
            if (i2 != i) {
                zzea.zzf("WavHeaderReader", "Ignoring unknown WAV chunk: " + i2);
                long j = zzaovVarZza.zzb;
                long j2 = j & 1;
                long j3 = j + 8;
                if (j2 != 0) {
                    j3++;
                }
                if (j3 <= 2147483647L) {
                    zzaduVar.zzk((int) j3);
                    zzaovVarZza = zzaov.zza(zzaduVar, zzenVar);
                } else {
                    throw zzaz.zzc("Chunk is too large (~2GB+) to skip; id: " + i2);
                }
            } else {
                return zzaovVarZza;
            }
        }
    }
}
